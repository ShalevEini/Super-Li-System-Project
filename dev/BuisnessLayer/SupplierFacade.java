package BuisnessLayer;

import Utils.DeliveryMethod;

import java.util.HashMap;
import java.util.Map;

public class SupplierFacade {

    private static SupplierFacade instance = null;
    private Map<Integer, SupplierBL> suppliers = new HashMap<Integer, SupplierBL>();

    public static SupplierFacade getInstance() {
        if (instance == null)
            instance = new SupplierFacade();
        return instance;
    }

    private SupplierFacade(){
        suppliers = new HashMap<>();
    }

    public SupplierBL addSupplier(int id, String name, String bankAccount, DeliveryMethod deliveryMethod){
        SupplierBL supplierBL = new SupplierBL(id, name, bankAccount, deliveryMethod);
        suppliers.putIfAbsent(supplierBL.getId(), supplierBL);
        return supplierBL;
    }

    public SupplierBL removeSupplier(int id){
        return suppliers.remove(id);
    }

    public SupplierBL getSupplier(int id){
        return suppliers.get(id);
    }

}

