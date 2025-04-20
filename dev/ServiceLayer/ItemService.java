package ServiceLayer;

import BuisnessLayer.*;
import BuisnessLayer.ItemFacade;

public class ItemService {
    private final ItemFacade itemFacade;

    public ItemService(ItemFacade itemFacade) {
        this.itemFacade = itemFacade;
    }

    public ItemSL addItem(int itemId, int supplierCatalogNumber, int supplierId, double price){
        ItemBL itemBL = itemFacade.addItem(itemId, supplierCatalogNumber, supplierId, price);
        return new ItemSL(itemBL);
    }

    public ItemSL getItem(int supplierId, int catalogNumber){
        ItemBL itemBL = itemFacade.getItem(supplierId,catalogNumber);
        return new ItemSL(itemBL);
    }

    public ItemSL removeItem(int supplierId, int catalogNumber){
        ItemBL itemBL = itemFacade.removeItem(supplierId,catalogNumber);
        return new ItemSL(itemBL);
    }


}
