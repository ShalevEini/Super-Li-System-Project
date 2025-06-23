package Suppliers.BuisnessLayer;

import BuisnessLayer.Suppliers.ItemFacade;
import BuisnessLayer.Suppliers.OrderBL;
import BuisnessLayer.Suppliers.OrderFacade;
import BuisnessLayer.Suppliers.SupplierFacade;
import DataAccessLayer.Suppliers.Database;
import Utils.Suppliers.DeliveryMethod;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class OrderFacadeTest {

    private static BuisnessLayer.Suppliers.OrderFacade orderFacade;

    @BeforeAll
    static void setUp() {
        try {
            Database.clearData();
            SupplierFacade.getInstance().clearAllData();
            ItemFacade.getInstance().clearAllData();
            OrderFacade.getInstance().clearAllData();
        }catch (Exception e){
        }
        orderFacade = OrderFacade.getInstance();
        ItemFacade.getInstance();
        SupplierFacade.getInstance().CreateDate();
    }
    @AfterAll
    static  void AfterAll(){
        try {
            Database.clearData();
            SupplierFacade.getInstance().clearAllData();
            ItemFacade.getInstance().clearAllData();
            OrderFacade.getInstance().clearAllData();
            SupplierFacade.getInstance().CreateDate();

        }catch (Exception e){
        }
    }

    @Test
    void testCreateOrderSuccess() {
        BuisnessLayer.Suppliers.OrderBL order = orderFacade.createOrder(1, 1,  LocalDate.now(), DeliveryMethod.DIRECT_TO_BRANCH);
        assertEquals(1, order.getOrderId());
    }

    @Test
    void testCreateDuplicateOrderThrows() {
        LocalDate date = LocalDate.of(2026, 6, 20);

        orderFacade.createOrder(2, 1,  date, DeliveryMethod.DIRECT_TO_BRANCH);
        assertThrows(RuntimeException.class, () ->
                orderFacade.createOrder(2, 1,  date, DeliveryMethod.DIRECT_TO_BRANCH));
    }

    @Test
    void testAddItemToOrderAndTotalCost() {
        LocalDate date = LocalDate.of(2026, 6, 20);

        BuisnessLayer.Suppliers.ItemFacade.getInstance().addItem("Water", 500, 1, 3.0);
        orderFacade.createOrder(3, 1,   date, DeliveryMethod.DIRECT_TO_BRANCH);
        orderFacade.addItemToOrder(3, 1, 500 ,2,date);
        BuisnessLayer.Suppliers.OrderBL order = orderFacade.getOrder(3,1,date);
        assertEquals(6.0, order.getTotalCost());
    }

    @Test
    void testMarkOrderAsDelivered() {
        LocalDate date = LocalDate.of(2026, 6, 20);

        orderFacade.createOrder(4, 2,  date, DeliveryMethod.DIRECT_TO_BRANCH);
        OrderBL updated = orderFacade.markOrderAsDelivered(4,date,2);
        assertEquals("DELIVERED", updated.getStatus().name());
    }

    @Test
    void testGetOrderNotFoundThrows() {

        assertThrows(RuntimeException.class, () -> orderFacade.getOrder(999,1,LocalDate.now()));
    }

    @Test
    void testRefreshOrdersDoesNotThrow() {
        LocalDate date = LocalDate.of(2026, 6, 20);

        ItemFacade.getInstance().addItem("Cola", 600, 1, 4.0);
        orderFacade.createOrder(10, 1, date, DeliveryMethod.DIRECT_TO_BRANCH);
        orderFacade.addItemToOrder(10, 1, 600, 1,date);

    }



}
