package Suppliers.BuisnessLayer;

import BuisnessLayer.Suppliers.*;
import DataAccessLayer.Suppliers.Database;
import Utils.Suppliers.Day;
import Utils.Suppliers.DeliveryMethod;
import Utils.Suppliers.PaymentTerm;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SupplierFacadeTest {

    private static SupplierFacade facade;
    private static ItemFacade itemFacade;

    @BeforeAll
    static void setup() {
        try {
            Database.clearData();
            SupplierFacade.getInstance().clearAllData();
            ItemFacade.getInstance().clearAllData();
            OrderFacade.getInstance().clearAllData();        }catch (Exception e){
        }
        facade = SupplierFacade.getInstance();
        itemFacade = ItemFacade.getInstance();

    }
    @AfterAll
    static void Afterup(){
        try {
            Database.clearData();
            SupplierFacade.getInstance().clearAllData();
            ItemFacade.getInstance().clearAllData();
            OrderFacade.getInstance().clearAllData();
            SupplierFacade.getInstance().CreateDate();

        }
        catch (Exception e){
        }
    }
    @Test
    void testAddSupplierSuccess() {
        SupplierBL supplier = facade.addSupplier(1, "Tara", "123456", DeliveryMethod.DIRECT_TO_BRANCH,"1","1");
        assertEquals("Tara", supplier.getName());
    }

    @Test
    void testAddDuplicateSupplierThrows() {
        facade.addSupplier(2, "Telma", "888", DeliveryMethod.DIRECT_TO_BRANCH,"2","2");
        assertThrows(RuntimeException.class, () -> facade.addSupplier(2, "Telma", "888", DeliveryMethod.DIRECT_TO_BRANCH,"2","2"));
    }

    @Test
    void testAddAgreementToSupplierSuccess() {
        SupplierBL supplier = facade.addSupplier(3, "Nestle", "555", DeliveryMethod.DIRECT_TO_BRANCH,"3","3");
        Agreement a = new Agreement(1, 3, PaymentTerm.NET_30, List.of());
        facade.addAgreement(a);
        assertEquals(1, supplier.getAgreements().size());
    }

    @Test
    void testGetSupplierSuccess() {
        facade.addSupplier(4, "Sugat", "333", DeliveryMethod.DIRECT_TO_BRANCH,"4","4");
        SupplierBL s = facade.getSupplier(4);
        assertEquals("Sugat", s.getName());
    }

    @Test
    void testAddItemToAgreementSuccess_noDatabase() {
        SupplierFacade facade = SupplierFacade.getInstance();
//        facade.getSuppliers().clear();
//        ItemFacade.getInstance().getItems().clear();

        SupplierBL supplier = facade.addSupplier(5, "Nestle", "999", DeliveryMethod.DIRECT_TO_BRANCH,"1","1");
        Agreement agreement = new Agreement(5, 5, PaymentTerm.NET_30, List.of());
        facade.addAgreement(agreement);
        ItemBL item = ItemFacade.getInstance().addItem("Chocolate", 5005, 5, 3.5);
        facade.addItemToAgreement(5,5,5005);
        SupplierBL supplierBL=facade.getSupplier(5);

        assertTrue(supplierBL.getAgreements().size()==1);
    }



    @Test
    void testAddItemToNonExistingAgreementThrows() {
        facade.addSupplier(6, "Prigat", "101", DeliveryMethod.DIRECT_TO_BRANCH,"6","6");
        itemFacade.addItem("Juice", 2002, 6, 6.0);

        Exception ex = assertThrows(RuntimeException.class, () -> {
            facade.addItemToAgreement(6, 99, 2002);
        });

        assertEquals("Agreement not found", ex.getMessage());
    }

    @Test
    void testAddItemToAgreementWhenItemMissingThrows() {
        facade.addSupplier(7, "Osem", "456", DeliveryMethod.DIRECT_TO_BRANCH,"7","7");
        Agreement a = new Agreement(20, 7, PaymentTerm.NET_30, List.of(Day.MONDAY));
        facade.addAgreement(a);

        Exception ex = assertThrows(RuntimeException.class, () -> {
            facade.addItemToAgreement(7, 20, 8888); // item 8888 does not exist
        });

        assertEquals("Item not found", ex.getMessage());
    }

    @Test
    void testAddItemToAgreementWithMissingSupplierThrows() {
        Exception ex = assertThrows(RuntimeException.class, () -> {
            facade.addItemToAgreement(999, 1, 100);
        });

        assertEquals("Supplier does not exist", ex.getMessage());
    }
}
