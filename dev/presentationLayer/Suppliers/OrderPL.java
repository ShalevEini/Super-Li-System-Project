package presentationLayer.Suppliers;

import BuisnessLayer.Suppliers.SupplierContact;
import ServiceLayer.Suppliers.ItemSL;
import ServiceLayer.Suppliers.OrderSL;
import Utils.Suppliers.DeliveryMethod;
import Utils.Suppliers.OrderStatus;

import java.time.LocalDate;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class OrderPL {
    private final int orderId;
    private final int supplierId;
    private final String supplierName;
    private SupplierContact supplierContact;
    private final LocalDate orderDate;
    private LocalDate expectedDeliveryDate;
    private final DeliveryMethod deliveryMethod;
    private OrderStatus status;

    private final Map<ItemPL, Integer> items;
    private double totalCost;

    public OrderPL(int orderId, int supplierId, String supplierName, String contactName, String contactPhone, String contactEmail, LocalDate orderDate, DeliveryMethod deliveryMethod) {
        this.orderId = orderId;
        this.supplierId = supplierId;
        this.supplierName = supplierName;
        this.supplierContact = new SupplierContact(contactName, contactEmail, contactPhone);
        this.orderDate = orderDate;
        this.deliveryMethod = deliveryMethod;
        this.status = OrderStatus.CREATED;
        this.items = new HashMap<>();
        this.totalCost = 0.0;
    }

    public OrderPL(OrderSL order) {
        this.orderId = order.getOrderId();
        this.supplierId = order.getSupplierId();
        this.supplierName = order.getSupplierName();
        this.supplierContact = order.getSupplierContact();
        this.orderDate = order.getOrderDate();
        this.deliveryMethod = order.getDeliveryMethod();
        this.status = order.getStatus();
        this.totalCost = order.getTotalCost();

        this.items = new HashMap<>();
        for (Map.Entry<ItemSL, Integer> entry : order.getItems().entrySet()) {
            ItemPL itemPL = new ItemPL(entry.getKey());
            this.items.put(itemPL, entry.getValue());
        }
    }

    public Map<ItemPL, Integer> getItems() {
        return items;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(double totalCost) {
        this.totalCost = totalCost;
    }

    public void markAsDelivered(LocalDate deliveryDate) {
        this.status = OrderStatus.DELIVERED;
        this.expectedDeliveryDate = deliveryDate;
    }

    public int getQuantity(ItemPL item) {
        return items.getOrDefault(item, 0);
    }

    public int getOrderId() {
        return orderId;
    }

    public int getSupplierId() {
        return supplierId;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public DeliveryMethod getDeliveryMethod() {
        return deliveryMethod;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public SupplierContact getSupplierContact() {
        return supplierContact;
    }

    public String getSupplierName() {
        return supplierName;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("================= ORDER SUMMARY =================\n");
        sb.append("Order ID: ").append(orderId).append("\n");
        sb.append("Supplier: ").append(supplierName).append(" (ID: ").append(supplierId).append(")\n");
        sb.append("Order Date: ").append(orderDate).append("\n");
        sb.append("Delivery Method: ").append(deliveryMethod).append("\n");
        sb.append("Contact: ").append(supplierContact.getFullName())
                .append(" | ").append(supplierContact.getEmail())
                .append(" | ").append(supplierContact.getPhoneNumber()).append("\n");
        sb.append("-------------------------------------------------\n");
        sb.append("Items:\n");

        for (Map.Entry<ItemPL, Integer> entry : items.entrySet()) {
            var item = entry.getKey();
            int quantity = entry.getValue();
            double unitPrice = item.getPrice();
            double discount = item.getQuantityDiscounts().getOrDefault(quantity, 0.0);
            double effectivePrice = unitPrice * (1 - discount);
            double subtotal = effectivePrice * quantity;

            sb.append("  - ").append(item.getItemName()).append(" (Catalog: ").append(item.getSupplierCatalogNumber()).append(")\n");
            sb.append("    Quantity: ").append(quantity).append("\n");
            sb.append("    Unit Price: ").append(unitPrice).append("\n");
            sb.append("    Discount: ").append((int) (discount * 100)).append("%\n");
            sb.append("    Subtotal: ").append(subtotal).append("\n");
        }

        sb.append("-------------------------------------------------\n");
        sb.append("Total Cost: ").append(totalCost).append("\n");
        sb.append("Status: ").append(status).append("\n");
        sb.append("===============================================\n");

        return sb.toString();
    }

}