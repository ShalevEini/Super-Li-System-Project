package BuisnessLayer;

import Utils.DeliveryMethod;

import java.util.*;

public class OrderFacade {
    private static OrderFacade instance;
    private final Map<Integer, OrderBL> orders;

    private OrderFacade() {
        this.orders = new HashMap<>();
    }

    public static OrderFacade getInstance() {
        if (instance == null) {
            instance = new OrderFacade();
        }
        return instance;
    }

    public OrderBL createOrder(int orderId, int supplierId, String supplierName, String contactName, String contactPhone, String contactEmail, Date orderDate, DeliveryMethod deliveryMethod) {
        OrderBL order = new OrderBL(orderId, supplierId, supplierName, contactName, contactPhone, contactEmail, orderDate, deliveryMethod);
        orders.put(orderId, order);
        return order;
    }

    public void addItemToOrder(int orderId, ItemBL item, int quantity) {
        OrderBL order = orders.get(orderId);
        if (order != null) {
            order.getItems().put(item, quantity);
        }
        updateTotalCost(orderId);
    }

    public OrderBL markOrderAsDelivered(int orderId, Date deliveryDate) {
        OrderBL order = orders.get(orderId);
        if (order != null) {
            order.markAsDelivered(deliveryDate);
        }
        return order;
    }

    public OrderBL getOrder(int orderId) {
        return orders.get(orderId);
    }

    public Collection<OrderBL> getAllOrders() {
        return orders.values();
    }

    public OrderBL updateTotalCost(int orderId){
        OrderBL order = getOrder(orderId);
        double newCost = order.getTotalCost();
        double discount = 0;
        Map<ItemBL, Integer> map = order.getItems();

        for (Map.Entry<ItemBL, Integer> entry : map.entrySet()) {
            double pricePerUnit = entry.getKey().getPrice();
            int quantity = entry.getValue();
            discount = entry.getKey().getDiscount(entry.getValue());
            newCost += pricePerUnit * quantity;
            if (discount != 0){
                newCost=newCost*discount;
            }
        }
        order.setTotalCost(newCost);
        return order;
    }



}
