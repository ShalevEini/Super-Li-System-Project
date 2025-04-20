package BuisnessLayer;

import Utils.DeliveryMethod;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collection;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class OrderFacadeTest {

    private OrderFacade facade;
    private Date orderDate;

    @BeforeEach
    void setUp() {
        facade = OrderFacade.getInstance();
        orderDate = new Date();
        // Reset orders map if needed
        // Reflection or package-private method might be required to clear state if needed for repeatable tests
    }

    @Test
    void testCreateAndGetOrder() {
        OrderBL order = facade.createOrder(1, 101, "BestSupplier", "John", "123456", "john@mail.com", orderDate, DeliveryMethod.DIRECT_TO_BRANCH);
        assertNotNull(order);
        assertEquals(1, order.getOrderId());
        assertEquals("BestSupplier", order.getSupplierName());

        OrderBL retrieved = facade.getOrder(1);
        assertEquals(order, retrieved);
    }

    @Test
    void testGetAllOrders() {
        facade.createOrder(5, 105, "Alpha", "Zoe", "999888", "zoe@mail.com", orderDate, DeliveryMethod.DIRECT_TO_BRANCH);
        facade.createOrder(6, 106, "Beta", "Alex", "777666", "alex@mail.com", orderDate, DeliveryMethod.VIA_COMPANY_LOGISTICS);

        Collection<OrderBL> orders = facade.getAllOrders();
        assertTrue(orders.size() >= 2); // Depends on test isolation
    }

    @Test
    void testCreateOrder() {
        OrderBL order = facade.createOrder(
                1, 101, "Supplier A", "Alice", "1234", "alice@example.com", new Date(), DeliveryMethod.DIRECT_TO_BRANCH);
        assertNotNull(order);
        assertEquals(1, order.getOrderId());
    }

    @Test
    void testAddItemToOrder() {
        OrderBL order = facade.createOrder(
                2, 102, "Supplier B", "Bob", "5678", "bob@example.com", new Date(), DeliveryMethod.VIA_COMPANY_LOGISTICS);
        ItemBL item = new ItemBL(1, 1002, 102, 8.0);
        facade.addItemToOrder(2, item, 5);
        assertEquals(5, order.getItems().get(item));
    }

    @Test
    void testUpdateTotalCost() {
        OrderBL order = facade.createOrder(
                4, 104, "Supplier D", "Dan", "8888", "dan@example.com", new Date(), DeliveryMethod.DIRECT_TO_BRANCH);
        ItemBL item = new ItemBL(2, 1003, 104, 10.0);
        item.addDiscount(10, 0.8); // 20% discount
        facade.addItemToOrder(4, item, 10);
        facade.updateTotalCost(4);
        assertEquals(80.0, order.getTotalCost());
    }
}