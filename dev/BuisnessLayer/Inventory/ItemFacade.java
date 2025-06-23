package BuisnessLayer.Inventory;

import java.sql.SQLException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import DTO.Inventory.CategoryDTO;
import DTO.Inventory.DefectItemDTO;
import DTO.Inventory.ItemCategoryDTO;
import DTO.Inventory.ItemDTO;
import DataAccessLayer.Inventory.Repository;

public class ItemFacade {
    private final Repository repo;
    private Map<String, ItemBL> items;
    private List<DefectItem> DefectItems;

    // singleton instance
    private static ItemFacade instance = null;

    private ItemFacade() {
        this.items = new java.util.HashMap<>();
        this.DefectItems = new java.util.ArrayList<>();
        try {
            repo = Repository.getInstance();
            loadData();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to obtain Repository", e);
        }
    }

    public void loadData() {

        List<ItemDTO> itms = repo.getAllItems();
        for (ItemDTO dto : itms) {
            List<ItemCategoryDTO> categories = repo.getItemCategories(dto.name);
            ItemBL item = new ItemBL(dto, categories);
            items.put(item.getName(), item);
        }
        List<DefectItemDTO> defects = repo.getAllDefectItems();
        for (DefectItemDTO dto : defects) {
            DefectItem defectItem = new DefectItem(dto);
            DefectItems.add(defectItem);
        }
    }

    public static ItemFacade getInstance() {
        if (instance == null) {
            instance = new ItemFacade();
        }
        return instance;
    }

    public Map<String, ItemBL> getItems() {
        return java.util.Collections.unmodifiableMap(items);
    }

    public List<DefectItem> getDefectItems() {
        return DefectItems;
    }

    public ItemBL getItem(String itemName) {
        ItemBL item = items.get(itemName);
        if (item == null) {
            throw new RuntimeException("Item not found: " + itemName);
//            return null;
        }
        return item;
    }

    public DefectItem getDefectItem(String itemName, Date date) {
        for (DefectItem defectItem : DefectItems) {
            if (defectItem.getName().equals(itemName) && defectItem.getDate()
                    .getTime() == (date.getTime() / (1000 * 60 * 60 * 24) * (1000 * 60 * 60 * 24))) {
                return defectItem;
            }
        }
        return null;
    }

    /**
     * Get a defect item based on name, date, and defect type
     */
    public DefectItem getDefectItem(String itemName, Date date, DefectItem.DefectType defectType) {
        for (DefectItem defectItem : DefectItems) {
            if (defectItem.getName().equals(itemName) &&
                    defectItem.getDate().getTime() == (date.getTime() / (1000 * 60 * 60 * 24) * (1000 * 60 * 60 * 24))
                    &&
                    defectItem.getDefectType() == defectType) {
                return defectItem;
            }
        }
        return null;
    }

    public void addItem(ItemBL item) {
        if (item == null) {
            throw new RuntimeException("Item cannot be null");
        }
        if (items.containsKey(item.getName())) {
            throw new RuntimeException("Item already exists: " + item.getName());
        }
        repo.saveItem(item.toDTO());
        for(String cat:item.getCategories()){
            repo.addItemCategory(item.getName(),cat);
        }
        items.put(item.getName(), item);

    }

    public void addDefectItem(DefectItem defectItem) {
        if (defectItem == null) {
            System.out.println("Defect item cannot be null");
            return;
        }
        ItemBL itemBL=items.get(defectItem.getName());
        if(itemBL.getShelfCount()<defectItem.getAmount()){
            throw new RuntimeException("there is too much defected item");
        }else{
            itemBL.setShelfCount(itemBL.getShelfCount()-defectItem.getAmount());
            repo.moveItemToShelf(defectItem.getName(),-defectItem.getAmount());
        }

        for (DefectItem existingItem : DefectItems) {
            if (existingItem.getName().equals(defectItem.getName()) &&
                    existingItem.getDefectType().equals( defectItem.getDefectType())) {
                existingItem.increaseAmount(defectItem.getAmount());
                java.sql.Date sqlDate = new java.sql.Date(existingItem.getDate().getTime());
                repo.addDefectItemAmount(defectItem.getName(),sqlDate,existingItem.getDefectType().name(),defectItem.getAmount());

                return;
            }
        }
        DefectItems.add(defectItem);

        repo.saveDefectItem(defectItem.toDTO());
    }

    public void setDiscount(String itemName, float discount) {
        if (discount < 0 || discount > 1) {
            throw new RuntimeException("Invalid discount value: " + discount);
        }
        ItemBL item = items.get(itemName);
        if (item == null) {
            throw new RuntimeException("Item not found: " + itemName);
        }
        item.setDiscount(discount);

        repo.setItemDiscount(itemName, discount);
    }

    public void addToWearehouseCount(String itemName, int count) {
        if (count <= 0) {
            throw new RuntimeException("Invalid amount to add: " + count);
        }
        ItemBL item = items.get(itemName);
        if (item == null) {
            throw new RuntimeException("Item not found: " + itemName);
        }
        item.setWarehouseCount(item.getWarehouseCount() + count);

        repo.addItemToWarehouse(itemName, count);
    }

    public void moveToShelf(String itemName, int count) {
        if (count <= 0) {
            throw new RuntimeException("Invalid amount to move: " + count);
        }
        ItemBL item = items.get(itemName);
        if (item == null) {
            throw new RuntimeException("Item not found: " + itemName);
        }
        if (count > item.getWarehouseCount()) {
            throw new RuntimeException("Not enough items in warehouse: " + itemName);
        }
        item.setShelfCount(item.getShelfCount() + count);
        item.setWarehouseCount(item.getWarehouseCount() - count);

        repo.moveItemToShelf(itemName, count);
        repo.addItemToWarehouse(itemName,-count);
    }

    public void removeFromShelf(String itemName, int count) {
        if (count <= 0) {
            System.out.println("Invalid amount to remove: " + count);
            return;
        }
        ItemBL item = items.get(itemName);
        if (item == null) {
            throw new RuntimeException("Item not found: " + itemName);
        }
        if (count > item.getShelfCount()) {
            throw new RuntimeException("Not enough items on shelf: " + itemName);
        }
        item.setShelfCount(item.getShelfCount() - count);

        repo.removeItemFromShelf(itemName, count);
    }
    public void CreateData(){
        ItemBL itemBL1=new ItemBL("1","1","1",100f,new String[0],0);
        ItemBL itemBL2=new ItemBL("2","1","1",100f,new String[0],0);
        ItemBL itemBL3=new ItemBL("3","1","1",100f,new String[0],0);
        ItemBL itemBL4=new ItemBL("4","1","1",100f,new String[0],0);
        ItemBL itemBL5=new ItemBL("5","1","1",100f,new String[0],0);

        addItem(itemBL1);
        addItem(itemBL2);
        addItem(itemBL3);
        addItem(itemBL4);
        addItem(itemBL5);

    }
    public void DeleteAll(){
        repo.deleteAll();
        items=new HashMap<>();
    }

}