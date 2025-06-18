package Suppliers.BuisnessLayer;

import BuisnessLayer.Suppliers.ItemFacade;
import BuisnessLayer.Suppliers.OrderBL;
import BuisnessLayer.Suppliers.OrderFacade;
import Utils.Suppliers.DeliveryMethod;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class OrderFacadeTest {

    private BuisnessLayer.Suppliers.OrderFacade orderFacade;

    @BeforeEach
    void setUp() {
        orderFacade = OrderFacade.getInstance();
        try {
            for (BuisnessLayer.Suppliers.OrderBL order : orderFacade.getAllOrders()) {

            }
        } catch (RuntimeException e) {
        }
        orderFacade.reset();
        BuisnessLayer.Suppliers.ItemFacade.getInstance().getItems().clear();
    }

    @Test
    void testCreateOrderSuccess() {
        BuisnessLayer.Suppliers.OrderBL order = orderFacade.createOrder(1, 1,  LocalDate.now(), DeliveryMethod.DIRECT_TO_BRANCH);
        assertEquals(1, order.getOrderId());
    }

    @Test
    void testCreateDuplicateOrderThrows() {
        orderFacade.createOrder(2, 1,  LocalDate.now(), DeliveryMethod.DIRECT_TO_BRANCH);
        assertThrows(RuntimeException.class, () ->
                orderFacade.createOrder(2, 1,  LocalDate.now(), DeliveryMethod.DIRECT_TO_BRANCH));
    }

    @Test
    void testAddItemToOrderAndTotalCost() {
        BuisnessLayer.Suppliers.ItemFacade.getInstance().addItem("Water", 500, 1, 3.0);
        orderFacade.createOrder(3, 1,   LocalDate.now(), DeliveryMethod.DIRECT_TO_BRANCH);
        orderFacade.addItemToOrder(3, 1, 500 ,2);
        BuisnessLayer.Suppliers.OrderBL order = orderFacade.getOrder(3,1);
        assertEquals(6.0, order.getTotalCost());
    }

    @Test
    void testMarkOrderAsDelivered() {
        orderFacade.createOrder(4, 2,  LocalDate.now(), DeliveryMethod.DIRECT_TO_BRANCH);
        OrderBL updated = orderFacade.markOrderAsDelivered(4,LocalDate.now(),2);
        assertEquals("DELIVERED", updated.getStatus().name());
    }

    @Test
    void testGetOrderNotFoundThrows() {
        assertThrows(RuntimeException.class, () -> orderFacade.getOrder(999,1));
    }

    @Test
    void testRefreshOrdersDoesNotThrow() {
        ItemFacade.getInstance().addItem("Cola", 600, 6, 4.0);
        orderFacade.createOrder(10, 6,  LocalDate.now(), DeliveryMethod.DIRECT_TO_BRANCH);
        orderFacade.addItemToOrder(10, 6, 600, 1);
        assertDoesNotThrow(() -> orderFacade.refreshOrders(6, 600));
    }



}
