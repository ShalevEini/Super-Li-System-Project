package BuisnessLayer;

import Utils.DeliveryMethod;
import Utils.PaymentTerm;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class SupplierFacade {

    private static SupplierFacade instance = null;
    private final Map<Integer, SupplierBL> suppliers;

    public static SupplierFacade getInstance() {
        if (instance == null)
            instance = new SupplierFacade();
        return instance;
    }

    private SupplierFacade(){
        suppliers = new HashMap<>();
    }

    public SupplierBL addSupplier(int id, String name, String bankAccount, DeliveryMethod deliveryMethod){
        if (suppliers.containsKey(id))
            throw new RuntimeException("Supplier already exists");
        SupplierBL supplierBL = new SupplierBL(id, name, bankAccount, deliveryMethod);
        suppliers.putIfAbsent(supplierBL.getId(), supplierBL);
        return supplierBL;
    }

    public SupplierBL removeSupplier(int id){
        if (!suppliers.containsKey(id))
            throw new RuntimeException("Supplier does not exists");
        return suppliers.remove(id);
    }

    public SupplierBL getSupplier(int id){
        if (!suppliers.containsKey(id))
            throw new RuntimeException("Supplier does not exists");
        return suppliers.get(id);
    }

    public void addAgreement(Agreement agreement) {
        int agreementId = agreement.getAgreementId();
        int supplierId = agreement.getSupplierId();

        for (SupplierBL supplier : suppliers.values()) {
            for (Agreement existingAgreement : supplier.getAgreements()) {
                if (existingAgreement.getAgreementId() == agreementId) {
                    throw new RuntimeException("Agreement ID already exists for another supplier.");
                }
            }
        }

        SupplierBL supplier = getSupplier(supplierId);

        supplier.addAgreement(agreement);
    }

    public void addItemToAgreement(int supplierId, int agreementId, int catalogNumber) {
        SupplierBL supplier = getSupplier(supplierId);
        Agreement agreement = supplier.getAgrreement(agreementId);
        if (agreement == null) {
            throw new RuntimeException("Agreement with ID " + agreementId + " not found.");
        }

        ItemBL item = ItemFacade.getInstance().getItem(supplierId, catalogNumber);
        if (item == null) {
            throw new RuntimeException("Item with catalog number " + catalogNumber + " not found for supplier " + supplierId);
        }

        agreement.getItems().add(item);
    }

    //ONLY FOR TESTS
    public Map<Integer, SupplierBL> getSuppliers() {
        return suppliers;
    }
}

