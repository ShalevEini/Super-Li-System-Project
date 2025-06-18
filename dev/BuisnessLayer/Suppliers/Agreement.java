package BuisnessLayer.Suppliers;

import DTO.Suppliers.AgreementDTO;
import PresentationLayer.Suppliers.ItemPL;
import Utils.Suppliers.Day;
import Utils.Suppliers.PaymentTerm;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Agreement {
    private int agreementId;
    private int supplierId;
    private PaymentTerm paymentTerm;
    private List<Day> deliveryDays;
    private List<ItemBL> items;

    public Agreement(int agreementId, int supplierId, PaymentTerm paymentTerm, List<Day> deliveryDays) {
        this.agreementId = agreementId;
        this.supplierId = supplierId;
        this.paymentTerm = paymentTerm;
        this.deliveryDays = deliveryDays;
        this.items = new ArrayList<>();
    }

    public void addDiscountToItem(int catalogNumber, int quantity, double discountPercentage) {
        for (ItemBL item : items) {
            if (item.getSupplierCatalogNumber() == catalogNumber) {
                item.addDiscount(quantity, discountPercentage);
                return;
            }
        }
        throw new RuntimeException("Item with catalog number " + catalogNumber + " not found in this agreement.");
    }
    public List<Day> getDeliveryDays() {
        return deliveryDays;
    }

    public void addDeliveryDays(Day day) {
        deliveryDays.add(day);
    }

    public PaymentTerm getPaymentTerm() {
        return paymentTerm;
    }

    public void setPaymentTerm(PaymentTerm paymentTerm) {
        this.paymentTerm = paymentTerm;
    }

    public int getAgreementId(){
        return agreementId;
    }

    public int getSupplierId() {
        return supplierId;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Agreement ID: ").append(agreementId).append("\n")
                .append("Supplier ID: ").append(supplierId).append("\n")
                .append("Payment Term: ").append(paymentTerm).append("\n");

        sb.append("Delivery Days: ");
        if (deliveryDays == null || deliveryDays.isEmpty()) {
            sb.append("None\n");
        } else {
            for (Day day : deliveryDays) {
                sb.append(day.name()).append(" ");
            }
            sb.append("\n");
        }
        System.out.println(items.size());
        sb.append("Items:\n");
        if (items == null || items.isEmpty()) {
            sb.append("  None\n");
        } else {
            for (ItemBL item : items) {
                sb.append("  ").append(item.toString()).append("\n");
            }
        }

        return sb.toString();
    }


    // Helper function for capitalizing day names nicely
    private String capitalize(String s) {
        return s.charAt(0) + s.substring(1).toLowerCase();
    }


    public AgreementDTO toDTO() {
        return new AgreementDTO(agreementId, supplierId, paymentTerm, deliveryDays);
    }

    public Collection<ItemBL> getItems() {
        return items;
    }
    public Agreement(AgreementDTO d) {
        this.agreementId  = d.id();
        this.supplierId   = d.supplierId();
        this.paymentTerm  = d.paymentTerm();
        if (d.deliveryDays() != null)
            this.deliveryDays = d.deliveryDays();
        else
            this.deliveryDays = new ArrayList<>();
        this.items = new ArrayList<>();
    }

}