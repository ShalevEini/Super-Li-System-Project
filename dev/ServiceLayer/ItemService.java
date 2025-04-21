package ServiceLayer;

import BuisnessLayer.*;
import BuisnessLayer.ItemFacade;

public class ItemService {
    private final ItemFacade itemFacade;

    public ItemService(ItemFacade itemFacade) {
        this.itemFacade = itemFacade;
    }

    public Response<ItemSL> addItem(int itemId, int supplierCatalogNumber, int supplierId, double price){
        try {
            ItemBL itemBL = itemFacade.addItem(itemId, supplierCatalogNumber, supplierId, price);
            return new Response<>(new ItemSL(itemBL));
        }
        catch (Exception e) {
            return new Response<>(e.getMessage());
        }
    }

    public Response<ItemSL> getItem(int supplierId, int catalogNumber){
        try {
            ItemBL itemBL = itemFacade.getItem(supplierId, catalogNumber);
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


}
