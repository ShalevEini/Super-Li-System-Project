//package Suppliers.BuisnessLayer;
//
//import BuisnessLayer.Suppliers.*;
//import DataAccessLayer.Suppliers.Database;
//import Utils.Suppliers.Day;
//import Utils.Suppliers.DeliveryMethod;
//import org.junit.jupiter.api.AfterAll;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import java.time.LocalDate;
//import java.util.*;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//class PeriodicOrderManagerTest {
//
//    private PeriodicOrderManager manager;
//    private SupplierFacade supplierFacade;
//    private OrderFacade orderFacade;
//
//    @BeforeEach
//    void setUp() {
//        try {
//            Database.clearData();
//        }catch (Exception e){
//        }
//        supplierFacade = SupplierFacade.getInstance();
//        orderFacade = OrderFacade.getInstance();
//        supplierFacade.getSuppliers().clear();
//    }
//    @AfterAll
//    static void Afterup(){
//        try {
//            Database.clearData();
//        }catch (Exception e){
//        }
//    }
//
//    @Test
//    void testOrderCreatedWhenTomorrowMatchesDeliveryDay() {
//        // Arrange
//        supplierFacade.getSuppliers().clear();
//        ItemFacade.getInstance().getItems().clear();
//
//        LocalDate today = LocalDate.now();
//        Day tomorrowDay = Day.valueOf(today.plusDays(1).getDayOfWeek().name());
//
//        SupplierBL supplier = new SupplierBL(1, "Tnuva", "123", DeliveryMethod.DIRECT_TO_BRANCH,"1","1");
//        supplier.addContact(new SupplierContact("Test Contact", "email@test.com", "000"));
//
//        Agreement agreement = new Agreement(1, supplier.getId(), null, List.of(tomorrowDay));
//
//        ItemBL item = ItemFacade.getInstance().addItem("Milk", 1001, 1, 10.0);
//        agreement.getItems().add(item);
//        supplier.addAgreement(agreement);
//
//        supplierFacade.getSuppliers().put(supplier.getId(), supplier);
//
//        int created = new PeriodicOrderManager().createOrdersForTomorrow();
//
//        assertEquals(1, created, "Expected one order to be created for matching day.");
//    }
//
//    @Test
//    void testNoOrderCreatedIfNoMatchingDay() {
//        Day nonMatching = Day.FRIDAY; // intentionally wrong day
//        SupplierBL supplier = new SupplierBL(2, "Osem", "456", DeliveryMethod.DIRECT_TO_BRANCH,"2","2");
//        Agreement ag = new Agreement(2, supplier.getId(), null, List.of(nonMatching));
//        ItemBL item = new ItemBL("Pasta", 2, 1002, 5.0);
//        ag.getItems().add(item);
//        supplier.addAgreement(ag);
//        supplierFacade.getSuppliers().put(supplier.getId(), supplier);
//
//        LocalDate tomorrow = LocalDate.now().plusDays(1);
//        assertNotEquals(nonMatching.name(), tomorrow.getDayOfWeek().name());
//
//        int created = new PeriodicOrderManager().createOrdersForTomorrow();
//
//        assertEquals(0, created, "Expected no orders to be created.");
//    }
//
//    @Test
//    void testNoOrderCreatedIfAgreementHasNoItems() {
//        Day tomorrowDay = Day.valueOf(LocalDate.now().plusDays(1).getDayOfWeek().name());
//        SupplierBL supplier = new SupplierBL(3, "Strauss", "789", DeliveryMethod.DIRECT_TO_BRANCH,"3","3");
//        Agreement ag = new Agreement(3, supplier.getId(), null, List.of(tomorrowDay));  // matching day
//        supplier.addAgreement(ag);
//        supplierFacade.getSuppliers().put(supplier.getId(), supplier);
//
//        int created = new PeriodicOrderManager().createOrdersForTomorrow();
//
//        assertEquals(0, created, "Expected no orders because agreement has no items.");
//    }
//
//    @Test
//    void testNoOrderCreatedIfNoAgreements() {
//        SupplierBL supplier = new SupplierBL(4, "NoDeal", "999", DeliveryMethod.DIRECT_TO_BRANCH,"4","4");
//        supplierFacade.getSuppliers().put(supplier.getId(), supplier);
//
//        int created = new PeriodicOrderManager().createOrdersForTomorrow();
//
//        assertEquals(0, created, "Expected no orders because no agreements exist.");
//    }
//}
