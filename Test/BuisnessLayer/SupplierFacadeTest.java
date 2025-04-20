package BuisnessLayer;

import Utils.DeliveryMethod;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SupplierFacadeTest {

    private SupplierFacade facade;

    @BeforeEach
    void setUp() {
        facade = SupplierFacade.getInstance();
        // Reset suppliers map if needed
    }

    @Test
    void testAddDuplicateSupplier() {
        facade.addSupplier(2, "Original", "111", DeliveryMethod.DIRECT_TO_BRANCH);
        SupplierBL duplicate = facade.addSupplier(2, "Duplicate", "999", DeliveryMethod.VIA_COMPANY_LOGISTICS);

        // Should not overwrite original
        assertEquals("Original", facade.getSupplier(2).getName());
    }

    @Test
    void testRemoveNonExistentSupplier() {
        SupplierBL removed = facade.removeSupplier(999);
        assertNull(removed);
    }

    @Test
    void testAddAndGetSupplier() {
        SupplierBL supplier = facade.addSupplier(1, "Test Supplier", "123456", DeliveryMethod.DIRECT_TO_BRANCH);
        assertEquals("Test Supplier", facade.getSupplier(1).getName());
    }

    @Test
    void testRemoveSupplier() {
        facade.addSupplier(2, "To Remove", "654321", DeliveryMethod.VIA_COMPANY_LOGISTICS);
        SupplierBL removed = facade.removeSupplier(2);
        assertNotNull(removed);
        assertNull(facade.getSupplier(2));
    }
}