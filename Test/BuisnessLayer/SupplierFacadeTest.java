package BuisnessLayer;

import Utils.DeliveryMethod;
import Utils.PaymentTerm;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SupplierFacadeTest {

    private SupplierFacade facade;

    @BeforeEach
    void setup() {
        facade = SupplierFacade.getInstance();
        facade.getSuppliers().clear();
    }

    @Test
    void testAddSupplierSuccess() {
        SupplierBL supplier = facade.addSupplier(1, "Tara", "123456", DeliveryMethod.DIRECT_TO_BRANCH);
        assertEquals("Tara", supplier.getName());
    }

    @Test
    void testAddDuplicateSupplierThrows() {
        facade.addSupplier(2, "Telma", "888", DeliveryMethod.DIRECT_TO_BRANCH);
        assertThrows(RuntimeException.class, () -> facade.addSupplier(2, "Telma", "888", DeliveryMethod.DIRECT_TO_BRANCH));
    }

    @Test
    void testAddAgreementToSupplierSuccess() {
        SupplierBL supplier = facade.addSupplier(3, "Nestle", "555", DeliveryMethod.DIRECT_TO_BRANCH);
        Agreement a = new Agreement(1, 3, PaymentTerm.NET_30, List.of());
        facade.addAgreement(a);
        assertEquals(1, supplier.getAgreements().size());
    }

    @Test
    void testGetSupplierSuccess() {
        facade.addSupplier(4, "Sugat", "333", DeliveryMethod.DIRECT_TO_BRANCH);
        SupplierBL s = facade.getSupplier(4);
        assertEquals("Sugat", s.getName());
    }
}
