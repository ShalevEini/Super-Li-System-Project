package BuisnessLayer.Suppliers;

import java.time.LocalDate;
import java.util.Map;
import java.util.Random;
import BuisnessLayer.Inventory.ItemBL;

public class PeriodicOrderManager {
    private final SupplierFacade supplierFacade = SupplierFacade.getInstance();
    private final OrderFacade  orderFacade = OrderFacade.getInstance();
    private Random nextId;

    public PeriodicOrderManager() {
        this.nextId = new Random();
    }

    /** נקראת פעם ביום (או בעת עלייה) */
    public int createOrdersForTomorrow() {
        LocalDate today = LocalDate.now();
        LocalDate tomorrow = today.plusDays(1);
        Utils.Suppliers.Day tomorrowEnum = Utils.Suppliers.Day.valueOf(tomorrow.getDayOfWeek().name());

        Map<Integer, SupplierBL> suppliers = supplierFacade.getSuppliers();
        int created = 0;

        for (SupplierBL supplier : suppliers.values()) {
            for (Agreement ag : supplier.getAgreements()) {
                // הסכם בלי ימי אספקה או לא מתאים למחר -- ממשיכים.
                if (ag.getDeliveryDays().isEmpty() ||
                        !ag.getDeliveryDays().contains(tomorrowEnum))
                    continue;

                if (createOrder(today, supplier, ag))
                    created++;
            }
        }
        return created;
    }


    private boolean createOrder(LocalDate today, SupplierBL supplier, Agreement ag) {
        SupplierContact contact = supplier.getContacts().isEmpty()
                ? new SupplierContact("Auto-Contact", "auto@" + supplier.getName().toLowerCase() + ".com", "000-0000")
                : supplier.getContacts().get(0);

        try {
            int orderId = nextId.nextInt();

            OrderBL order = orderFacade.createOrder(
                    orderId,
                    supplier.getId(),
                    supplier.getName(),
                    contact.getFullName(),
                    contact.getPhoneNumber(),
                    contact.getEmail(),
                    today,
                    supplier.getDeliveryMethod());

            for (BuisnessLayer.Suppliers.ItemBL item : ag.getItems()) {
                ItemBL itemInv = BuisnessLayer.Inventory.ItemFacade.getInstance().getItem(item.getItemName());
                if (itemInv != null){
                    if (itemInv.getShelfCount()>=itemInv.getMinAmount()){
                        System.out.println("There are enough items in shelf, no need for a periodic order");
                    }

                    else{
                        orderFacade.addItemToOrder(
                                orderId,
                                item.getSupplierId(),
                                item.getSupplierCatalogNumber(),
                                itemInv.getMinAmount()-itemInv.getShelfCount()
                        );
                    }
                }

            }
            orderFacade.updateTotalCost(orderId);
            System.out.printf("Periodic order #%d created for supplier %s (agreement %d)%n",
                    orderId, supplier.getName(), ag.getAgreementId());
            return true;

        } catch (Exception e) {
            System.err.printf("Failed to create periodic order for supplier %s: %s%n",
                    supplier.getName(), e.getMessage());
            return false;
        }
    }
}
