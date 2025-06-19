package BuisnessLayer.Suppliers;

import DTO.Suppliers.OrderDTO;
import DTO.Suppliers.OrderItemDTO;
import DTO.Suppliers.SupplierDTO;
import DataAccessLayer.Suppliers.Repository;
import Utils.Suppliers.DeliveryMethod;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.*;
import java.util.function.Supplier;

public class OrderFacade {
    private final Repository repo;
    private static OrderFacade instance;
    private final List<OrderBL> orders = new ArrayList<>(); //orderId, orderBL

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
    public boolean inTheList(int orderId, int supplierId,
                             LocalDate orderDate){
        for(OrderBL orderBL: orders){
            if(orderBL.getOrderId()==orderId && supplierId==orderBL.getSupplierId()&& orderDate.equals(orderBL.getOrderDate())){
                return true;
            }
        }
        return  false;
    }
    public OrderBL getOrderFromList(int orderId, int supplierId,
                             LocalDate orderDate){
        for(OrderBL orderBL: orders){
            if(orderBL.getOrderId()==orderId && supplierId==orderBL.getSupplierId()&& orderDate.equals(orderBL.getOrderDate())){
                return orderBL;
            }
        }
        return  null;
    }
    public OrderBL createOrder(int orderId, int supplierId,
                               LocalDate orderDate, DeliveryMethod deliveryMethod) {
        if (inTheList(orderId,supplierId,orderDate))
            throw new RuntimeException("Order already exists");
        SupplierBL supplier = SupplierFacade.getInstance().getSupplier(supplierId);

        OrderBL order = new OrderBL(orderId, supplierId, supplier.getName(),
                supplier.getName(), supplier.getPhone(), supplier.getEmail(), orderDate, deliveryMethod);

        orders.add(order);
        repo.saveOrder(order.toDTO());          // ← DB
        return order;
    }

    public void addItemToOrder(int orderId, int supplierId, int catalogNumber, int quantity,LocalDate date) {
        OrderBL order = getOrder(orderId,supplierId,date);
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
                    item.getPrice(),order.getOrderDate()));
        }

        else {
            System.out.println("We found a cheaper item and added it to the order");
            order.getItems().merge(cheapestItem, quantity, Integer::sum);
            repo.addOrderItem(new OrderItemDTO(
                    orderId,
                    supplierId,
                    catalogNumber,
                    quantity,
                    cheapestItem.getPrice(),order.getOrderDate()));
        }
        updateTotalCost(orderId,supplierId,date);   // persist total_cost
    }


    public OrderBL markOrderAsDelivered(int orderId, LocalDate deliveryDate,int supplier) {
        OrderBL order = getOrder(orderId,supplier,deliveryDate);
        order.markAsDelivered(deliveryDate);
        repo.Update(order.toDTO());          // save status + expected date
        return order;
    }


    public OrderBL getOrder(int orderId,int supplier,LocalDate date) {
        if (!inTheList(orderId,supplier,date))
            throw new RuntimeException("Order does not exists");
        OrderBL orderBL=getOrderFromList(orderId,supplier,date);
        if(orderBL==null){
            throw new RuntimeException("order do not exist");
        }else {
            return orderBL;

        }
    }



    public Collection<OrderBL> getAllOrders() {
        if (orders.isEmpty())
            throw new RuntimeException("No available orders");

        return orders;
    }

    public OrderBL updateTotalCost(int orderId,int supplier,LocalDate date) {
        OrderBL order = getOrderFromList(orderId,supplier,date);
        double cost = order.getItems().entrySet().stream()
                .mapToDouble(e -> e.getKey().calculateCost(e.getValue()))
                .sum();
        order.setTotalCost(cost);
        repo.Update(order.toDTO());          // persist total_cost
        return order;
    }

    public void refreshOrders(int supplierId,int orderid,LocalDate date){
        updateTotalCost(orderid,supplierId,date);


        }



    public void loadData() {
        System.out.println("dreg");
        for (SupplierDTO s : repo.getAllSuppliers()) {
            for (OrderDTO oDto : repo.getOrdersBySupplier(s.id())) {
                OrderBL bl = new OrderBL(oDto);
                System.out.println("after");

                for (OrderItemDTO it : repo.getOrderItems(oDto.id())) {
                    ItemBL item = ItemFacade.getInstance()
                            .getItem(oDto.supplierId(), it.catalogNumber());
                    bl.getItems().put(item, it.quantity());
                }

                orders.add(bl);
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
