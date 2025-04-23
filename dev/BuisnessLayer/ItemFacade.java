package BuisnessLayer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ItemFacade {
    private static ItemFacade instance = null;
    private final Map<Integer, List<ItemBL>> items;  //suplierId, item

    public static ItemFacade getInstance(){
        if (instance == null)
            instance = new ItemFacade();
        return instance;
    }

    private ItemFacade(){
        items = new HashMap<Integer, List<ItemBL>>();
    }

    public ItemBL addItem(String name, int supplierCatalogNumber, int supplierId, double price) {
        if (items.containsKey(supplierId)){
            for (ItemBL item : items.get(supplierId)){
                if (item.getSupplierCatalogNumber() == supplierCatalogNumber)
                    throw new RuntimeException("Item already exists");
            }
        }
        ItemBL item = new ItemBL(name, supplierId, supplierCatalogNumber, price);
        items.computeIfAbsent(supplierId, k -> new ArrayList<>()).add(item);
        return item;
    }

    public ItemBL getItem(int supplierId, int catalogNumber){
        List<ItemBL> itemList = items.get(supplierId);
        boolean found = false;
        for (ItemBL item : itemList){
            if (item.getSupplierCatalogNumber() == catalogNumber){
                return item;
            }
        }
        throw new RuntimeException("Item not found");
    }

    public Map<Integer, List<ItemBL>> getItems() {
        return items;
    }
    
    public List<ItemBL> getItemsOfSupplier(int supplierId){
        if (!items.containsKey(supplierId) || items.get(supplierId).isEmpty())
            throw new RuntimeException("No items found for supplier");
        return items.get(supplierId);
    }

    public ItemBL removeItem(int supplierId, int catalogNumber){
        List<ItemBL> list = getItemsOfSupplier(supplierId);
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
        else
            throw new RuntimeException("Item was not found");
        return toRemove;
    }

    public void addDiscount(int supplierId, int catalogNumber, int quantity, double discount) {
        ItemBL item = getItem(supplierId, catalogNumber);
        item.addDiscount(quantity, discount);
    }

}
