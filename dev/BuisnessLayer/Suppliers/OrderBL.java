package BuisnessLayer.Suppliers;

import DTO.Suppliers.OrderDTO;
import DTO.Suppliers.SupplierContactDTO;
import Utils.Suppliers.DeliveryMethod;
import Utils.Suppliers.OrderStatus;

import java.time.LocalDate;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class OrderBL {
    private final int orderId;
    private final int supplierId;
    private final String supplierName;
    private final SupplierContact supplierContact;
    private final LocalDate orderDate;
    private LocalDate expectedDeliveryDate;
    private final DeliveryMethod deliveryMethod;
    private OrderStatus status;

    private final Map<ItemBL, Integer> items; // <Item, Quantity>
    private double totalCost;

    public OrderBL(int orderId, int supplierId, String supplierName, String contactName, String contactPhone, String contactEmail, LocalDate orderDate, DeliveryMethod deliveryMethod) {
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

    public Map<ItemBL, Integer> getItems() {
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

    public int getQuantity(ItemBL item) {
        return items.getOrDefault(item, 0);
    }

    public int getSupplierId() {
        return supplierId;
    }

    public int getOrderId() {
        return orderId;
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

    public String getSupplierName() {
        return supplierName;
    }

    public SupplierContact getSupplierContact() {
        return supplierContact;
    }

    public void setExpectedDeliveryDate(LocalDate expectedDeliveryDate) {
        this.expectedDeliveryDate = expectedDeliveryDate;
    }

    public OrderDTO toDTO() {
        return new OrderDTO(orderId, supplierId, supplierName,
                new SupplierContactDTO(supplierId, supplierContact.getFullName(), supplierContact.getEmail(), supplierContact.getPhoneNumber()),
                orderDate, expectedDeliveryDate,
                deliveryMethod, status, totalCost);
    }

    public OrderBL(OrderDTO d) {
        this.orderId                     = d.id();
        this.supplierId             = d.supplierId();
        this.supplierName           = d.supplierName();
        this.supplierContact        = new SupplierContact(d.contact());
        this.orderDate              = d.orderDate();
        this.expectedDeliveryDate   = d.expectedDeliveryDate();
        this.deliveryMethod         = d.deliveryMethod();
        this.status                 = d.status();
        this.totalCost              = d.totalCost();
        this.items                  = new HashMap<>();
    }

}
