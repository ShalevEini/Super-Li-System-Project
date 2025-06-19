package ServiceLayer.Suppliers;

import BuisnessLayer.Suppliers.OrderBL;
import BuisnessLayer.Suppliers.OrderFacade;
import BuisnessLayer.Suppliers.PeriodicOrderManager;
import BuisnessLayer.Suppliers.SupplierBL;
import Utils.Suppliers.DeliveryMethod;

import java.time.LocalDate;
import java.util.*;

public class OrderService {
    private final OrderFacade orderFacade;
    private final PeriodicOrderManager manager;


    public OrderService(OrderFacade orderFacade) {
        this.orderFacade = orderFacade;
        this.manager = new PeriodicOrderManager();
    }

    public Response<OrderSL> createOrder(int orderId, int supplierId, LocalDate orderDate, DeliveryMethod deliveryMethod) {
        try {
            return new Response<>(new OrderSL(orderFacade.createOrder(orderId, supplierId,orderDate,deliveryMethod)));
        }
        catch (Exception e) {
            return new Response<>(e.getMessage());
        }
    }

    public Response<Boolean> addItemToOrder(int orderId, int supplierId, int catalogNumber, int quantity,LocalDate date) {
        try {
            orderFacade.addItemToOrder(orderId, supplierId, catalogNumber, quantity,date);
            return new Response<>(true);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return new Response<>(e.getMessage());
        }
    }


    public Response<OrderSL> markOrderAsDelivered(int orderId, LocalDate deliveryDate,int s) {
        try {
            OrderBL orderBL = orderFacade.markOrderAsDelivered(orderId, deliveryDate,s);
            return new Response<>(new OrderSL(orderBL));
        }
        catch (Exception e) {
            return new Response<>(e.getMessage());
        }
    }

    public Response<OrderSL> getOrder(int orderId,int suplier,LocalDate date) {
        try {
            OrderBL orderBL = orderFacade.getOrder(orderId,suplier,date);
            return new Response<>(new OrderSL(orderBL));
        }
        catch (Exception e) {
            return new Response<>(e.getMessage());
        }
    }

    public Response<Collection<OrderSL>> getAllOrders() {
        try {
            Collection<OrderSL> result = new ArrayList<>();
            for (OrderBL orderBL : orderFacade.getAllOrders()) {
                result.add(new OrderSL(orderBL));
            }
            return new Response<>(result);
        }
        catch (Exception e) {
            return new Response<>(e.getMessage());
        }
    }

    public Response<OrderSL> updateTotalCost(int orderId,int supplier,LocalDate date){
        try {
            OrderBL orderBL = orderFacade.updateTotalCost(orderId,supplier,date);
            return new Response<>(new OrderSL(orderBL));
        }
        catch (Exception e) {
            return new Response<>(e.getMessage());
        }
    }

    public Response<Void> refreshOrders(int supplierId, int catalogNumber,LocalDate date) {
        try {
            orderFacade.refreshOrders(supplierId, catalogNumber,date);
            return new Response<>((Void) null);
        } catch (Exception e) {
            return new Response<>("Failed to refresh orders: " + e.getMessage());
        }
    }


    public Response<Integer> createPeriodicOrdersIfNeeded() {
        try {
            int count = manager.createOrdersForTomorrow();
            return new Response<>(count);
        } catch (Exception e) {
            return new Response<>(e.getMessage());
        }
    }


    public Response<Void> clearAllData() {
        try {
            orderFacade.clearAllData();
            return new Response<>((Void) null);
        }
        catch (Exception e) {
            return new Response<>(e.getMessage());
        }
    }
    public Response<Collection<OrderBL>> getAllTheOrder(){
        try {
            return new Response<>(orderFacade.getAllOrders());
        }catch (Exception e){
            return new Response<>(e.getMessage());
        }
    }
}
