package BuisnessLayer;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ItemFacade {
    private static ItemFacade instance = null;
    private Map<Integer, List<ItemBL>> items = new HashMap<Integer, List<ItemBL>>();

    public static ItemFacade getInstance(){
        if (instance == null)
            instance = new ItemFacade();
        return instance;
    }

    private ItemFacade(){
        items = new HashMap<>();
    }

    public ItemBL addItem(int itemId, int supplierCatalogNumber, int supplierId, double price){
        ItemBL item = new ItemBL(itemId, supplierCatalogNumber, supplierId, price);
        items.get(item.getSupplierId()).add(item);
        return item;
    }

    public ItemBL getItem(int supplierId, int catalogNumber){
        List<ItemBL> itemList = items.get(supplierId);
        for (ItemBL item : itemList){
            if (item.getSupplierCatalogNumber()==catalogNumber){
                return item;
            }
        }
        return null;
    }

    public Map<Integer, List<ItemBL>> getItems() {
        return items;
    }
    
    public List<ItemBL> getItemsOfSupplier(int supplierId){
        return items.get(supplierId);
    }

    public ItemBL removeItem(int supplierId, int catalogNumber){
        return items.get(supplierId).remove(catalogNumber);
    }
}
