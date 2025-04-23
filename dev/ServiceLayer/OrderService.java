package ServiceLayer;

import BuisnessLayer.ItemBL;
import BuisnessLayer.OrderBL;
import BuisnessLayer.OrderFacade;
import BuisnessLayer.SupplierBL;
import Utils.DeliveryMethod;

import java.util.*;

public class OrderService {
    private final OrderFacade orderFacade;

    public OrderService(OrderFacade orderFacade) {
        this.orderFacade = orderFacade;
    }

    public Response<OrderSL> createOrder(int orderId, int supplierId, String supplierName, String contactName, String contactPhone, String contactEmail, Date orderDate, DeliveryMethod deliveryMethod) {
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


    public Response<OrderSL> markOrderAsDelivered(int orderId, Date deliveryDate) {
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


}
