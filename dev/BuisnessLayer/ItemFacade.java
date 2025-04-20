package BuisnessLayer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ItemFacade {
    private static ItemFacade instance = null;
    private final Map<Integer, List<ItemBL>> items;

    public static ItemFacade getInstance(){
        if (instance == null)
            instance = new ItemFacade();
        return instance;
    }

    private ItemFacade(){
        items = new HashMap<Integer, List<ItemBL>>();
    }

    public ItemBL addItem(int itemId, int supplierCatalogNumber, int supplierId, double price) {
        ItemBL item = new ItemBL(itemId, supplierCatalogNumber, supplierId, price);
        // Initialize the list for this supplier if it doesn't exist
        items.computeIfAbsent(supplierId, k -> new ArrayList<>()).add(item);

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
        List<ItemBL> list = items.get(supplierId);
        if (list == null) return null;
        ItemBL toRemove = null;
        for (ItemBL item : list){
            if (item.getSupplierCatalogNumber() == catalogNumber){
                toRemove = item;
                break;
            }
        }
        if (toRemove != null) {
            list.remove(toRemove);
        }
        return toRemove;
    }
}
