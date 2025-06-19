package ServiceLayer.Suppliers;

import BuisnessLayer.Suppliers.ItemBL;
import BuisnessLayer.Suppliers.ItemFacade;
import BuisnessLayer.Suppliers.OrderBL;

import java.util.Collection;
import java.util.List;
import java.util.Map;

public class ItemService {
    private final ItemFacade itemFacade;

    public ItemService(ItemFacade itemFacade) {
        this.itemFacade = itemFacade;
    }

    public Response<ItemSL> addItem(String name, int supplierCatalogNumber, int supplierId, double price){
        try {
            BuisnessLayer.Suppliers.ItemBL itemBL = itemFacade.addItem(name, supplierId, supplierCatalogNumber, price);
            return new Response<>(new ItemSL(itemBL));
        }
        catch (Exception e) {
            return new Response<>(e.getMessage());
        }
    }

    public Response<ItemSL> getItem(int supplierId, int catalogNumber){
        try {
            BuisnessLayer.Suppliers.ItemBL itemBL = itemFacade.getItem(supplierId, catalogNumber);
            return new Response<>(new ItemSL(itemBL));
        }
        catch (Exception e) {
            return new Response<>(e.getMessage());
        }
    }

    public Response<ItemSL> removeItem(int supplierId, int catalogNumber){
        try {
            ItemBL itemBL = itemFacade.removeItem(supplierId, catalogNumber);
            return new Response<>(new ItemSL(itemBL));
        }
        catch (Exception e) {
            return new Response<>(e.getMessage());
        }
    }

    public Response<Void> addDiscountToItem(int supplierId, int catalogNumber, int quantity, double discount) {
        try {
            itemFacade.addDiscount(supplierId, catalogNumber, quantity, discount);
            return new Response<>((Void) null);
        } catch (Exception e) {
            return new Response<>("Failed to add discount: " + e.getMessage());
        }
    }


    public Response<Void> clearAllData() {
        try {
            itemFacade.clearAllData();
            return new Response<>((Void) null);
        }
        catch (Exception e) {
            return new Response<>(e.getMessage());
        }
    }
    public Response<Map<Integer, List<ItemBL>>> getAllTheItem(){
        try {
            return new Response<>(itemFacade.getItems());
        }catch (Exception e){
            return new Response<>(e.getMessage());
        }
    }
}
