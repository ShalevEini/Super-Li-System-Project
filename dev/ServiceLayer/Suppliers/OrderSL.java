package ServiceLayer.Suppliers;

import BuisnessLayer.Suppliers.ItemBL;
import BuisnessLayer.Suppliers.OrderBL;
import BuisnessLayer.Suppliers.SupplierContact;
import Utils.Suppliers.DeliveryMethod;
import Utils.Suppliers.OrderStatus;

import java.time.LocalDate;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class OrderSL {
    private final int orderId;
    private final int supplierId;
    private final String supplierName;
    private SupplierContact supplierContact;
    private final LocalDate orderDate;
    private LocalDate expectedDeliveryDate;
    private final DeliveryMethod deliveryMethod;
    private OrderStatus status;

    private final Map<ItemSL, Integer> items; // <Item, Quantity>
    private double totalCost;

    public OrderSL(int orderId, int supplierId, String supplierName, String contactName, String contactPhone, String contactEmail, LocalDate orderDate, DeliveryMethod deliveryMethod) {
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

    public OrderSL(OrderBL order) {
        this.orderId = order.getOrderId();
        this.supplierId = order.getSupplierId();
        this.supplierName = order.getSupplierName();
        this.supplierContact = order.getSupplierContact();
        this.orderDate = order.getOrderDate();
        this.deliveryMethod = order.getDeliveryMethod();
        this.status = order.getStatus();
        this.totalCost = order.getTotalCost();

        this.items = new HashMap<>();
        for (Map.Entry<ItemBL, Integer> entry : order.getItems().entrySet()) {
            ItemSL itemSL = new ItemSL(entry.getKey());
            this.items.put(itemSL, entry.getValue());
        }
    }

    // Getters
    public int getOrderId() {
        return orderId;
    }

    public int getSupplierId() {
        return supplierId;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public SupplierContact getSupplierContact() {
        return supplierContact;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public LocalDate getExpectedDeliveryDate() {
        return expectedDeliveryDate;
    }

    public DeliveryMethod getDeliveryMethod() {
        return deliveryMethod;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public Map<ItemSL, Integer> getItems() {
        return items;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public int getQuantity(ItemSL item) {
        return items.getOrDefault(item, 0);
    }

    // Setters
    public void setSupplierContact(SupplierContact supplierContact) {
        this.supplierContact = supplierContact;
    }

    public void setExpectedDeliveryDate(LocalDate expectedDeliveryDate) {
        this.expectedDeliveryDate = expectedDeliveryDate;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public void setTotalCost(double totalCost) {
        this.totalCost = totalCost;
    }

    // Actions
    public void markAsDelivered(LocalDate deliveryDate) {
        this.status = OrderStatus.DELIVERED;
        this.expectedDeliveryDate = deliveryDate;
    }
}
