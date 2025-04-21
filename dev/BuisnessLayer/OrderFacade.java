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
        if (orders.containsKey(orderId))
            throw new RuntimeException("Order already exists");
        OrderBL order = new OrderBL(orderId, supplierId, supplierName, contactName, contactPhone, contactEmail, orderDate, deliveryMethod);
        orders.put(orderId, order);
        return order;
    }

    public void addItemToOrder(int orderId, ItemBL itemToAdd, int quantity) {
        OrderBL order = getOrder(orderId);
        Map<ItemBL, Integer> itemsOfOrder = order.getItems();
        for (ItemBL item : itemsOfOrder.keySet()){
            if (item.getItemId() == itemToAdd.getItemId()){
                int oldQuantity = itemsOfOrder.get(item);
                itemsOfOrder.put(item, oldQuantity + quantity);
            }
        }
        updateTotalCost(orderId);
    }

    public OrderBL markOrderAsDelivered(int orderId, Date deliveryDate) {
        OrderBL order = getOrder(orderId);
        order.markAsDelivered(deliveryDate);
        return order;
    }

    public OrderBL getOrder(int orderId) {
        if (!orders.containsKey(orderId))
            throw new RuntimeException("Order does not exists");
        return orders.get(orderId);
    }

    public Collection<OrderBL> getAllOrders() {
        if (orders.isEmpty())
            throw new RuntimeException("No available orders");
        return orders.values();
    }

    public OrderBL updateTotalCost(int orderId){
        OrderBL order = getOrder(orderId);
        double newCost = 0;
        Map<ItemBL, Integer> map = order.getItems();

        for (Map.Entry<ItemBL, Integer> entry : map.entrySet()) {
            ItemBL item = entry.getKey();
            int quantity = entry.getValue();
            newCost += item.calculateCost(quantity);
        }

        order.setTotalCost(newCost);
        return order;

        /*OrderBL order = getOrder(orderId);
        double newCost = 0;
        double discount = 0;
        Map<ItemBL, Integer> map = order.getItems();

        for (Map.Entry<ItemBL, Integer> entry : map.entrySet()) {
            double pricePerUnit = entry.getKey().getPrice();
            int quantity = entry.getValue();
            newCost += pricePerUnit * quantity;
            //if (discount != 0){
            //discount = entry.getKey().getDiscount(entry.getValue());
              //  newCost=newCost*discount;
            //}
        }
        order.setTotalCost(newCost);
        return order;*/
    }



}
