package presentationLayer;

import ServiceLayer.ServiceFactory;
import ServiceLayer.SupplierSL;
import Utils.DeliveryMethod;

public class BackendController {
    private final ServiceFactory serviceFactory;

    public BackendController() {
        this.serviceFactory = ServiceFactory.getInstance();
    }

    public SupplierPL addSupplier(int id, String name, String bankAccount, DeliveryMethod deliveryMethod){
        SupplierSL supplierSL = serviceFactory.getSupplierService().addSupplier(id, name, bankAccount, deliveryMethod);
        return new SupplierPL(supplierSL);
    }


}
