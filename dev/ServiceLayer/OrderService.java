package ServiceLayer;

import BuisnessLayer.ItemBL;
import BuisnessLayer.OrderBL;
import BuisnessLayer.OrderFacade;
import Utils.DeliveryMethod;

import java.util.*;

public class OrderService {
    private final OrderFacade orderFacade;

    public OrderService(OrderFacade orderFacade) {
        this.orderFacade = orderFacade;
    }

    public OrderSL createOrder(int orderId, int supplierId, String supplierName, String contactName, String contactPhone, String contactEmail, Date orderDate, DeliveryMethod deliveryMethod) {
        return new OrderSL(orderFacade.createOrder(orderId, supplierId, supplierName, contactName, contactPhone, contactEmail, orderDate, deliveryMethod));
    }

    public void addItemToOrder(int orderId, ItemSL item, int quantity) {
        ItemBL itemBL = new ItemBL(item.getItemId(), item.getSupplierCatalogNumber(), orderFacade.getOrder(orderId).getSupplierId(), item.getPrice());
        orderFacade.addItemToOrder(orderId, itemBL, quantity);
    }


    public OrderSL markOrderAsDelivered(int orderId, Date deliveryDate) {
        OrderBL orderBL = orderFacade.markOrderAsDelivered(orderId, deliveryDate);
        return new OrderSL(orderBL);

    }

    public OrderSL getOrder(int orderId) {
        OrderBL orderBL = orderFacade.getOrder(orderId);
        return new OrderSL(orderBL);
    }

    public Collection<OrderSL> getAllOrders() {
        Collection<OrderSL> result = new ArrayList<>();
        for (OrderBL orderBL : orderFacade.getAllOrders()) {
            result.add(new OrderSL(orderBL));
        }
        return result;
    }

    public OrderSL updateTotalCost(int orderId){
        OrderBL orderBL = orderFacade.updateTotalCost(orderId);
        return new OrderSL(orderBL);
    }
}
