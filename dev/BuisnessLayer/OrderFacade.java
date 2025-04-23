package BuisnessLayer;

import Utils.DeliveryMethod;

import java.util.*;

public class OrderFacade {
    private static OrderFacade instance;
    private final Map<Integer, OrderBL> orders; //orderId, orderBL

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

    public void addItemToOrder(int orderId, int supplierId, int catalogNumber, int quantity) {
        OrderBL order = getOrder(orderId);
        Map<ItemBL, Integer> itemsOfOrder = order.getItems();

        ItemBL itemToAdd = ItemFacade.getInstance().getItem(supplierId, catalogNumber);

        for (ItemBL item : itemsOfOrder.keySet()) {
            if (item.equals(itemToAdd)) {
                int oldQuantity = itemsOfOrder.get(item);
                itemsOfOrder.put(item, oldQuantity + quantity);
                updateTotalCost(orderId);
                return;
            }
        }

        itemsOfOrder.put(itemToAdd, quantity);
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

    }

    public void refreshOrders(int supplierId, int catalogNumber){
        for (OrderBL order : orders.values()) {
            for (ItemBL item : order.getItems().keySet()) {
                if (item.getSupplierId() == supplierId && item.getSupplierCatalogNumber() == catalogNumber) {
                    updateTotalCost(order.getOrderId());
                    break;
                }
            }
        }
    }


    //ONLY FOR TESTS
    public void reset() {
        orders.clear();
    }





}
