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

    public Response<SupplierSL> addSupplier(int id, String name, String bankAccount, DeliveryMethod deliveryMethod){
        try {
            SupplierBL supplierBL = supplierFacade.addSupplier(id, name, bankAccount, deliveryMethod);
            return new Response<>(new SupplierSL(supplierBL));
        }
        catch (Exception e) {
            return new Response<>("Failed to add supplier: " + e.getMessage());
        }
    }

    public Response<SupplierSL> removeSupplier(int id){
        try {
            SupplierBL supplierBL = supplierFacade.removeSupplier(id);
            return new Response<>(new SupplierSL(supplierBL));
        }
        catch (Exception e) {
            return new Response<>("Failed to remove supplier: " + e.getMessage());
        }
    }

    public Response<SupplierSL> getSupplier(int id){
        try {
            SupplierBL supplierBL = supplierFacade.getSupplier(id);
            return new Response<>(new SupplierSL(supplierBL));
        }
        catch (Exception e) {
            return new Response<>("Supplier not found: " + e.getMessage());
        }
    }

    public Response<Void> addContactToSupplier(int supplierId, SupplierContact contact) {
        try {
            SupplierBL supplier = supplierFacade.getSupplier(supplierId);
            if (supplier != null) {
                supplier.addContact(contact);
            }
            return new Response<>((Void) null);
        }
        catch (Exception e) {
            return new Response<>("Failed to add contact: " + e.getMessage());
        }
    }

    public Response<Void> setAgreementToSupplier(int supplierId, Agreement agreement) {
        try {
            SupplierBL supplier = supplierFacade.getSupplier(supplierId);
            if (supplier != null)
                supplier.setAgreement(agreement);
            return new Response<>((Void) null);
        }
        catch (Exception e) {
            return new Response<>("Failed to set agreement: " + e.getMessage());
        }
    }
}
