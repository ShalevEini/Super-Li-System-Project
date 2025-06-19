package Ui.ViewModel;

import BuisnessLayer.Suppliers.ItemBL;
import BuisnessLayer.Suppliers.OrderBL;
import BuisnessLayer.Suppliers.SupplierBL;
import PresentationLayer.Suppliers.BackendController;

import java.util.Collection;
import java.util.List;
import java.util.Map;

public class supplierShowDATA {
    BackendController backendController=new BackendController();
    public supplierShowDATA(){

    }
    public Collection<OrderBL> getAllOrders(){
        return backendController.getAllTheOrder();
    }
    public Map<Integer, List<ItemBL>> getAllTheItem(){
        return backendController.getAllTheItem();
    }
    public Map<Integer, SupplierBL> getAllTheSupplier(){
        return backendController.getAllTheSupplier();
    }
}
