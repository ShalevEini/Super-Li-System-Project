package presentationLayer;

import BuisnessLayer.ItemBL;
import BuisnessLayer.OrderBL;
import BuisnessLayer.SupplierContact;
import ServiceLayer.ItemSL;
import ServiceLayer.OrderSL;
import Utils.DeliveryMethod;
import Utils.OrderStatus;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class OrderPL {
    private final int orderId;
    private final int supplierId;
    private final String supplierName;
    private SupplierContact supplierContact;
    private final Date orderDate;
    private Date expectedDeliveryDate;
    private final DeliveryMethod deliveryMethod;
    private OrderStatus status;

    private final Map<ItemPL, Integer> items;
    private double totalCost;

    public OrderPL(int orderId, int supplierId, String supplierName, String contactName, String contactPhone, String contactEmail, Date orderDate, DeliveryMethod deliveryMethod) {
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
        for (Map.Entry<BuisnessLayer.ItemBL, Integer> entry : order.getItems().entrySet()) {
            ItemPL itemPL = new ItemPL(new ItemSL(entry.getKey()));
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

    public void markAsDelivered(Date deliveryDate) {
        this.status = OrderStatus.DELIVERED;
        this.expectedDeliveryDate = deliveryDate;
    }

    public int getQuantity(ItemPL item) {
        return items.getOrDefault(item, 0);
    }

    public int getOrderId() {
        return orderId;
    }

}
