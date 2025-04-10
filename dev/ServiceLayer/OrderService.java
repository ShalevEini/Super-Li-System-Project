package ServiceLayer;

import BuisnessLayer.ItemBL;
import BuisnessLayer.OrderBL;
import BuisnessLayer.OrderFacade;
import Utils.DeliveryMethod;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Map;

public class OrderService {
    private final OrderFacade orderFacade;

    public OrderService(OrderFacade orderFacade) {
        this.orderFacade = orderFacade;
    }

    public OrderSL createOrder(int orderId, int supplierId, String supplierName, String contactName, String contactPhone, String contactEmail, Date orderDate, DeliveryMethod deliveryMethod) {
        OrderSL order = new OrderSL(orderFacade.createOrder(orderId, supplierId, supplierName, contactName, contactPhone, contactEmail, orderDate, deliveryMethod));
        return order;
    }

 /*   public void addItemToOrder(int orderId, ItemSL item, int quantity) {
        orderFacade.addItemToOrder(orderId, , quantity);
    }
*/

    public OrderSL markOrderAsDelivered(int orderId, Date deliveryDate) {
        OrderBL orderBL = orderFacade.markOrderAsDelivered(orderId, deliveryDate);
        OrderSL orderSL = new OrderSL(orderBL);
        return orderSL;

    }

    public OrderSL getOrder(int orderId) {
        OrderBL orderBL = orderFacade.getOrder(orderId);
        OrderSL orderSL = new OrderSL(orderBL);
        return orderSL;
    }

    /*public Collection<OrderSL> getAllOrders() {
        Collection<OrderBL> ordersBL = orderFacade.getAllOrders();
        Collection<OrderSL> ordersSL = new ArrayList<>();
        for (OrderBL o: ordersBL){
            Order
        }
    }*/

    public OrderSL updateTotalCost(int orderId){
        OrderBL orderBL = orderFacade.updateTotalCost(orderId);
        OrderSL orderSL = new OrderSL(orderBL);
        return orderSL;
    }
}
