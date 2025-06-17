package ServiceLayer.Suppliers;

import BuisnessLayer.Suppliers.SupplierBL;
import Utils.Suppliers.DeliveryMethod;

public class SupplierService {
    private final BuisnessLayer.Suppliers.SupplierFacade supplierFacade;

    public SupplierService(BuisnessLayer.Suppliers.SupplierFacade supplierFacade) {
        this.supplierFacade = supplierFacade;
    }

    public Response<SupplierSL> addSupplier(int id, String name, String bankAccount, DeliveryMethod deliveryMethod){
        try {
            BuisnessLayer.Suppliers.SupplierBL supplierBL = supplierFacade.addSupplier(id, name, bankAccount, deliveryMethod);
            return new Response<>(new SupplierSL(supplierBL));
        }
        catch (Exception e) {
            return new Response<>("Failed to add supplier: " + e.getMessage());
        }
    }

    public Response<SupplierSL> removeSupplier(int id){
        try {
            BuisnessLayer.Suppliers.SupplierBL supplierBL = supplierFacade.removeSupplier(id);
            return new Response<>(new SupplierSL(supplierBL));
        }
        catch (Exception e) {
            return new Response<>("Failed to remove supplier: " + e.getMessage());
        }
    }

    public Response<SupplierSL> getSupplier(int id){
        try {
            BuisnessLayer.Suppliers.SupplierBL supplierBL = supplierFacade.getSupplier(id);
            return new Response<>(new SupplierSL(supplierBL));
        }
        catch (Exception e) {
            return new Response<>("Supplier not found: " + e.getMessage());
        }
    }

    public Response<Void> addContactToSupplier(int supplierId, BuisnessLayer.Suppliers.SupplierContact contact) {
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

    public Response<Void> addAgreement(BuisnessLayer.Suppliers.Agreement agreement){
        try {
            supplierFacade.addAgreement(agreement);
            return new Response<>((Void) null);
        }
        catch (Exception e) {
            return new Response<>("Failed to add agreement: " + e.getMessage());
        }
    }

    public Response<Void> addItemToAgreement(int supplierId, int agreementId, int catalogNumber) {
        try {
            supplierFacade.addItemToAgreement(supplierId, agreementId, catalogNumber);
            return new Response<>((Void) null);
        } catch (Exception e) {
            return new Response<>("Failed to add item to agreement: " + e.getMessage());
        }
    }

    public Response<Void> clearAllData() {
        try {
            supplierFacade.clearAllData();
            return new Response<>((Void) null);
        }
        catch (Exception e) {
            return new Response<>(e.getMessage());
        }
    }

}
