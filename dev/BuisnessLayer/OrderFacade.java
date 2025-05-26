package BuisnessLayer;

import DTO.OrderDTO;
import DTO.OrderItemDTO;
import DTO.SupplierDTO;
import DataAccessLayer.Repository;
import Utils.DeliveryMethod;

import java.sql.SQLException;
import java.util.*;

public class OrderFacade {
    private final Repository repo;
    private static OrderFacade instance;
    private final Map<Integer, OrderBL> orders = new HashMap<>(); //orderId, orderBL

    private OrderFacade() {
        try {
            repo = Repository.getInstance();
            loadData();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to obtain Repository", e);
        }
    }

    public static OrderFacade getInstance() {
        if (instance == null) {
            instance = new OrderFacade();
        }
        return instance;
    }

    public OrderBL createOrder(int orderId, int supplierId, String supplierName,
                               String contactName, String contactPhone, String contactEmail,
                               Date orderDate, DeliveryMethod deliveryMethod) {
        if (orders.containsKey(orderId))
            throw new RuntimeException("Order already exists");
        OrderBL order = new OrderBL(orderId, supplierId, supplierName,
                contactName, contactPhone, contactEmail, orderDate, deliveryMethod);
        orders.put(orderId, order);
        repo.saveOrder(order.toDTO());          // ← DB
        return order;
    }

    public void addItemToOrder(int orderId, int supplierId, int catalogNumber, int quantity) {
        OrderBL order = getOrder(orderId);

        ItemBL item = ItemFacade.getInstance().getItem(supplierId, catalogNumber);
        order.getItems().merge(item, quantity, Integer::sum);

        repo.addOrderItem(new OrderItemDTO(
                orderId,
                supplierId,
                catalogNumber,
                quantity,
                item.getPrice()));

        updateTotalCost(orderId);   // persist total_cost
    }


    public OrderBL markOrderAsDelivered(int orderId, Date deliveryDate) {
        OrderBL order = getOrder(orderId);
        order.markAsDelivered(deliveryDate);
        repo.saveOrder(order.toDTO());          // save status + expected date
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

    public OrderBL updateTotalCost(int orderId) {
        OrderBL order = getOrder(orderId);
        double cost = order.getItems().entrySet().stream()
                .mapToDouble(e -> e.getKey().calculateCost(e.getValue()))
                .sum();
        order.setTotalCost(cost);
        repo.saveOrder(order.toDTO());          // persist total_cost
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


    public void loadData() {
        for (SupplierDTO s : repo.getAllSuppliers()) {
            for (OrderDTO oDto : repo.getOrdersBySupplier(s.id())) {
                OrderBL bl = new OrderBL(oDto);
                for (OrderItemDTO it : repo.getOrderItems(oDto.id())) {
                    ItemBL item = ItemFacade.getInstance()
                            .getItem(oDto.supplierId(), it.catalogNumber());
                    bl.getItems().put(item, it.quantity());
                }
                orders.put(bl.getOrderId(), bl);
            }
        }
    }

    //ONLY FOR TESTS
    public void reset() {
        orders.clear();
    }





}
