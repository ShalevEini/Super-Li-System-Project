package ServiceLayer;

import BuisnessLayer.Agreement;
import BuisnessLayer.SupplierBL;
import BuisnessLayer.SupplierContact;
import BuisnessLayer.SupplierFacade;
import Utils.DeliveryMethod;

public class SupplierService {
    private final SupplierFacade supplierFacade;

    public SupplierService(SupplierFacade supplierFacade) {
        this.supplierFacade = supplierFacade;
    }

    public SupplierSL addSupplier(int id, String name, String bankAccount, DeliveryMethod deliveryMethod){
        SupplierBL supplierBL = supplierFacade.addSupplier(id, name, bankAccount, deliveryMethod);
        return new SupplierSL(supplierBL);
    }

    public SupplierSL removeSupplier(int id){
        SupplierBL supplierBL = supplierFacade.removeSupplier(id);
        return new SupplierSL(supplierBL);
    }

    public SupplierSL getSupplier(int id){
        SupplierBL supplierBL = supplierFacade.getSupplier(id);
        return new SupplierSL(supplierBL);
    }

    public void addContactToSupplier(int supplierId, SupplierContact contact) {
        SupplierBL supplier = supplierFacade.getSupplier(supplierId);
        if (supplier != null) {
            supplier.addContact(contact);
        }
    }

    public void setAgreementToSupplier(int supplierId, Agreement agreement) {
        SupplierBL supplier = supplierFacade.getSupplier(supplierId);
        if (supplier != null) {
            supplier.setAgreement(agreement);
        }
    }
}
