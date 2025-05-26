package BuisnessLayer;

import Utils.DeliveryMethod;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class OrderFacadeTest {

    private OrderFacade orderFacade;

    @BeforeEach
    void setUp() {
        orderFacade = OrderFacade.getInstance();
        try {
            for (OrderBL order : orderFacade.getAllOrders()) {

            }
        } catch (RuntimeException e) {
        }
        orderFacade.reset();
        ItemFacade.getInstance().getItems().clear();
    }

    @Test
    void testCreateOrderSuccess() {
        OrderBL order = orderFacade.createOrder(1, 1, "Tnuva", "Avi", "050", "avi@tnuva.com", new Date(), DeliveryMethod.DIRECT_TO_BRANCH);
        assertEquals(1, order.getOrderId());
    }

    @Test
    void testCreateDuplicateOrderThrows() {
        orderFacade.createOrder(2, 1, "Osem", "Daniel", "123", "daniel@osem.com", new Date(), DeliveryMethod.DIRECT_TO_BRANCH);
        assertThrows(RuntimeException.class, () ->
                orderFacade.createOrder(2, 1, "Osem", "Daniel", "123", "daniel@osem.com", new Date(), DeliveryMethod.DIRECT_TO_BRANCH));
    }

    @Test
    void testAddItemToOrderAndTotalCost() {
        ItemFacade.getInstance().addItem("Water", 500, 1, 3.0);
        orderFacade.createOrder(3, 1, "Neviot", "Gal", "050", "gal@neviot.com", new Date(), DeliveryMethod.DIRECT_TO_BRANCH);
        orderFacade.addItemToOrder(3, 1, 500, 2);
        OrderBL order = orderFacade.getOrder(3);
        assertEquals(6.0, order.getTotalCost());
    }

    @Test
    void testMarkOrderAsDelivered() {
        orderFacade.createOrder(4, 2, "Strauss", "Ron", "050", "ron@strauss.com", new Date(), DeliveryMethod.DIRECT_TO_BRANCH);
        OrderBL updated = orderFacade.markOrderAsDelivered(4, new Date());
        assertEquals("DELIVERED", updated.getStatus().name());
    }

    @Test
    void testGetOrderNotFoundThrows() {
        assertThrows(RuntimeException.class, () -> orderFacade.getOrder(999));
    }

    @Test
    void testRefreshOrdersDoesNotThrow() {
        ItemFacade.getInstance().addItem("Cola", 600, 6, 4.0);
        orderFacade.createOrder(10, 6, "CocaCola", "Tom", "123", "tom@coca.com", new Date(), DeliveryMethod.DIRECT_TO_BRANCH);
        orderFacade.addItemToOrder(10, 6, 600, 1);
        assertDoesNotThrow(() -> orderFacade.refreshOrders(6, 600));
    }
}
