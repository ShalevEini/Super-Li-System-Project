package Ui.ViewModel.ItemManager;

import DataAccessLayer.Suppliers.Repository;
import PresentationLayer.Suppliers.BackendController;
import PresentationLayer.Suppliers.ItemPL;
import ServiceLayer.Suppliers.Response;

public class ItemManagerViewModel {
    private final BackendController controller = new BackendController();
    public ItemManagerViewModel() {

    }
    public ItemPL AddItem(String name, int supplierCatalogNumber, int supplierId, double price) {
        Response<ItemPL> response=controller.addItem(name, supplierCatalogNumber, supplierId, price);
        if(response.getErrorMessage()==null){
            return response.getData();
        }
        return null;
    }
    public ItemPL GetItem(int supplierId, int catalogNumber) {
        Response<ItemPL> response=controller.getItem(supplierId, catalogNumber);
        if(response.getErrorMessage()==null){
            return response.getData();
        }
        return null;
    }
    public ItemPL RemoveItem(int supplierId, int catalogNumber) {
        Response<ItemPL> response=controller.removeItem(supplierId, catalogNumber);
        if(response.getErrorMessage()==null){
            return response.getData();
        }
        return null;
    }
    public boolean addDiscountToItem(int supplierId, int catalogNumber, int quantity, double discount) {
        Response<Void> response=controller.addDiscountToItem(supplierId, catalogNumber, quantity, discount);
        if(response.getErrorMessage()==null){
            return true;
        }
        return false;
    }
}
