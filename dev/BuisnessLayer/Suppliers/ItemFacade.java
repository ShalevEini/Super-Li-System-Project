package BuisnessLayer.Suppliers;

import DTO.Suppliers.ItemDTO;
import DTO.Suppliers.SupplierDTO;
import DataAccessLayer.Suppliers.Repository;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ItemFacade {
    private final Repository repo;
    private static ItemFacade instance = null;
    private final Map<Integer, List<ItemBL>> items = new HashMap<Integer, List<ItemBL>>();  //suplierId, item

    public static ItemFacade getInstance(){
        if (instance == null)
            instance = new ItemFacade();
        return instance;
    }

    private ItemFacade() {
        try {
            repo = Repository.getInstance();
            loadData();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to obtain Repository", e);
        }
    }

    public void loadData() {
        for (SupplierDTO s : repo.getAllSuppliers()) {
            List<ItemDTO> dtoList = repo.getItemsBySupplier(s.id());
            if (dtoList.isEmpty()) continue;
            List<ItemBL> blList = new ArrayList<>();
            for (ItemDTO d : dtoList) {
                ItemBL bl = new ItemBL(d);
                /* Discounts */
                repo.getItemDiscounts(d.supplierId(), d.supplierCatalogNumber())
                        .forEach(bl::addDiscount);                  // addDiscount(minQty,disc)
                blList.add(bl);
            }
            items.put(s.id(), blList);
        }
    }


    public ItemBL addItem(String name, int catalog, int supplierId, double price) {
        if (items.containsKey(supplierId))
            for (ItemBL i : items.get(supplierId))
                if (i.getSupplierCatalogNumber() == catalog)
                    throw new RuntimeException("Item already exists");

        ItemBL bl = new ItemBL(name, supplierId, catalog, price);
        items.computeIfAbsent(supplierId, k -> new ArrayList<>()).add(bl);
        repo.saveItem(bl.toDTO());                     // ← DB
        return bl;
    }


    public ItemBL getItem(int supplierId, int catalog) {
        List<ItemBL> list = items.get(supplierId);
        if (list == null) throw new RuntimeException("Item not found");
        return list.stream()
                .filter(i -> i.getSupplierCatalogNumber() == catalog)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Item not found"));
    }


    public Map<Integer, List<ItemBL>> getItems() {
        return items;
    }
    
    public List<ItemBL> getItemsOfSupplier(int supplierId){
        if (!items.containsKey(supplierId) || items.get(supplierId).isEmpty())
            throw new RuntimeException("No items found for supplier");
        return items.get(supplierId);
    }

    public ItemBL removeItem(int supplierId, int catalog) {
        ItemBL bl = getItem(supplierId, catalog);          // throws if absent
        items.get(supplierId).remove(bl);
        repo.deleteItem(supplierId, catalog);              // ← DB
        return bl;
    }


    public void addDiscount(int supplierId, int catalog, int qty, double disc) {
        ItemBL bl = getItem(supplierId, catalog);
        bl.addDiscount(qty, disc);
        repo.addItemDiscount(supplierId, catalog, qty, disc);    // ← DB
    }


    public void clearAllData() {
        items.clear();
    }

}
