package ServiceLayer.Suppliers;

import BuisnessLayer.Suppliers.OrderBL;
import BuisnessLayer.Suppliers.OrderFacade;
import BuisnessLayer.Suppliers.PeriodicOrderManager;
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

    public Response<OrderSL> createOrder(int orderId, int supplierId, String supplierName, String contactName, String contactPhone, String contactEmail, LocalDate orderDate, DeliveryMethod deliveryMethod) {
        try {
            return new Response<>(new OrderSL(orderFacade.createOrder(orderId, supplierId, supplierName, contactName, contactPhone, contactEmail, orderDate, deliveryMethod)));
        }
        catch (Exception e) {
            return new Response<>(e.getMessage());
        }
    }

    public Response<Void> addItemToOrder(int orderId, int supplierId, int catalogNumber, int quantity) {
        try {
            orderFacade.addItemToOrder(orderId, supplierId, catalogNumber, quantity);
            return new Response<>((Void) null);
        } catch (Exception e) {
            return new Response<>(e.getMessage());
        }
    }


    public Response<OrderSL> markOrderAsDelivered(int orderId, LocalDate deliveryDate) {
        try {
            OrderBL orderBL = orderFacade.markOrderAsDelivered(orderId, deliveryDate);
            return new Response<>(new OrderSL(orderBL));
        }
        catch (Exception e) {
            return new Response<>(e.getMessage());
        }
    }

    public Response<OrderSL> getOrder(int orderId) {
        try {
            OrderBL orderBL = orderFacade.getOrder(orderId);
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

    public Response<OrderSL> updateTotalCost(int orderId){
        try {
            OrderBL orderBL = orderFacade.updateTotalCost(orderId);
            return new Response<>(new OrderSL(orderBL));
        }
        catch (Exception e) {
            return new Response<>(e.getMessage());
        }
    }

    public Response<Void> refreshOrders(int supplierId, int catalogNumber) {
        try {
            orderFacade.refreshOrders(supplierId, catalogNumber);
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
}
