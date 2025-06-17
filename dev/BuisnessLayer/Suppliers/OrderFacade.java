package BuisnessLayer.Suppliers;

import DTO.Suppliers.OrderDTO;
import DTO.Suppliers.OrderItemDTO;
import DTO.Suppliers.SupplierDTO;
import DataAccessLayer.Suppliers.Repository;
import Utils.Suppliers.DeliveryMethod;

import java.sql.SQLException;
import java.time.LocalDate;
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
                               LocalDate orderDate, DeliveryMethod deliveryMethod) {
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
        Map<Integer, List<ItemBL>> allItems = ItemFacade.getInstance().getItems();
        ItemBL cheapestItem = item;
        for (List<ItemBL> list : allItems.values()) {
            for (ItemBL itemToCompare : list) {
                if (item.getItemName().equals(itemToCompare.getItemName())){
                    double bestPrice = cheapestItem.calculateCost(quantity);
                    double priceToCompare = itemToCompare.calculateCost(quantity);
                    if (bestPrice > priceToCompare) {
                        cheapestItem = itemToCompare;
                    }
                }
            }
        }

        if (cheapestItem.calculateCost(quantity) == item.calculateCost(quantity)){
            order.getItems().merge(item, quantity, Integer::sum);
            repo.addOrderItem(new OrderItemDTO(
                    orderId,
                    supplierId,
                    catalogNumber,
                    quantity,
                    item.getPrice()));
        }

        else {
            System.out.println("We found a cheaper item and added it to the order");
            order.getItems().merge(cheapestItem, quantity, Integer::sum);
            repo.addOrderItem(new OrderItemDTO(
                    orderId,
                    supplierId,
                    catalogNumber,
                    quantity,
                    cheapestItem.getPrice()));
        }
        updateTotalCost(orderId);   // persist total_cost
    }


    public OrderBL markOrderAsDelivered(int orderId, LocalDate deliveryDate) {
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

    public Map<Integer, OrderBL> getOrders() {
        return orders;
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

    public void clearAllData() {
        orders.clear();
    }




}
