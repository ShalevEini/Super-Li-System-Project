package DataAccessLayer.Inventory;

import DTO.Inventory.*;
import DataAccessLayer.Inventory.API.*;
import DataAccessLayer.Inventory.DAO.*;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Date;
import java.util.List;
import java.util.Map;

public class Repository implements AutoCloseable {

    private static Repository instance;
    private final Connection conn;
    public final CategoryDAO categories;
    public final ItemDAO items;
    public final DefectItemDAO defectItems;

    private Repository() throws SQLException {
        conn = Database.getConnection();
        conn.setAutoCommit(false);
        categories = new CategoryDAOImpl(conn);
        items = new ItemDAOImpl(conn);
        defectItems = new DefectItemDAOImpl(conn);
    }

    public static Repository getInstance() throws SQLException {
        if (instance == null)
            instance = new Repository();
        return instance;
    }

    public void commit() throws SQLException { conn.commit(); }
    public void rollback() { try { conn.rollback(); } catch (SQLException ignore) {} }
    @Override public void close() { try { conn.close(); } catch (SQLException ignore) {} }

    /// ---------- Category ------------------------------------------------ 

    public CategoryDTO saveCategory(CategoryDTO dto) {
        try { CategoryDTO out = categories.save(dto); commit(); return out; }
        catch (Exception e) { rollback(); throw new RuntimeException(e); }
    }

    public CategoryDTO getCategory(String name) {
        try { return categories.find(name); }
        catch (Exception e) { throw new RuntimeException(e); }
    }

    public List<CategoryDTO> getCategoriesMap() {
        try { return categories.findAll(); }
        catch (Exception e) { throw new RuntimeException(e); }
    }

    public List<CategoryDTO> getAllCategories() {
        try { return categories.findAll(); }
        catch (Exception e) { throw new RuntimeException(e); }
    }

    public void deleteCategory(String name) {
        try { categories.delete(name); commit(); }
        catch (Exception e) { rollback(); throw new RuntimeException(e); }
    }

    public void setCategoryDiscount(String name, float discount) {
        try { categories.setDiscount(name, discount); commit(); }
        catch (Exception e) { rollback(); throw new RuntimeException(e); }
    }

    public SubcategoriesDTO addSubcategory(SubcategoriesDTO subcategory) {
        try { SubcategoriesDTO out = categories.addSubcategory(subcategory); commit(); return out; }
        catch (Exception e) { rollback(); throw new RuntimeException(e); }
    }

    public List<SubcategoriesDTO> getSubcategories(String categoryName) {
        try { return categories.findSubcategories(categoryName); }
        catch (Exception e) { throw new RuntimeException(e); }
    }

    public void deleteSubcategory(String categoryName, String subcategoryName) {
        try { categories.deleteSubcategory(categoryName, subcategoryName); commit(); }
        catch (Exception e) { rollback(); throw new RuntimeException(e); }
    }

    public void deleteSubcategories(String categoryName) {
        try { categories.deleteSubcategories(categoryName); commit(); }
        catch (Exception e) { rollback(); throw new RuntimeException(e); }
    }

    public void deleteAllCategories() {
        try { categories.deleteAll(); commit(); }
        catch (Exception e) { rollback(); throw new RuntimeException(e); }
    }

    public List<ItemCategoryDTO> getCategoryItems(String categoryName) {
        try { return categories.findAllItemCategories(categoryName); }
        catch(Exception e) { throw new RuntimeException(e); }
    }

    /// ---------- Defect Item ---------------------------------------------

    public DefectItemDTO saveDefectItem(DefectItemDTO dto) {
        try { DefectItemDTO out = defectItems.save(dto); commit(); return out; }
        catch (Exception e) { rollback(); throw new RuntimeException(e); }
    }

    public DefectItemDTO getDefectItem(String name, Date date, String type) {
        try { return defectItems.find(name, date, type); }
        catch (Exception e) { throw new RuntimeException(e); }
    }

    public List<DefectItemDTO> getAllDefectItems() {
        try { return defectItems.findAll(); }
        catch (Exception e) { throw new RuntimeException(e); }
    }

    public void deleteDefectItem(String name, Date date, String type) {
        try { defectItems.delete(name, date, type); commit(); }
        catch (Exception e) { rollback(); throw new RuntimeException(e); }
    }

    public void deleteAllDefectItems() {
        try { defectItems.deleteAll(); commit(); }
        catch (Exception e) { rollback(); throw new RuntimeException(e); }
    }

    public void addDefectItemAmount(String name, Date date, String type, int amount) {
        try { defectItems.addAmount(name, date, type, amount); commit(); }
        catch (Exception e) { rollback(); throw new RuntimeException(e); }
    }

    /// ---------- Item ----------------------------------------------------

    public ItemDTO saveItem(ItemDTO dto) {
        try { ItemDTO out = items.save(dto); commit(); return out; }
        catch (Exception e) { rollback(); throw new RuntimeException(e); }
    }

    public ItemDTO getItem(String name) {
        try { return items.find(name); }
        catch (Exception e) { throw new RuntimeException(e); }
    }

    public List<ItemDTO> getAllItems() {
        try { return items.findAll(); }
        catch (Exception e) { throw new RuntimeException(e); }
    }

    public void deleteItem(String name) {
        try { items.delete(name); commit(); }
        catch (Exception e) { rollback(); throw new RuntimeException(e); }
    }
    public void deleteAll(){
        try { items.deleteAll(); commit(); }
        catch (Exception e) { rollback(); throw new RuntimeException(e); }
    }

    public void setItemDiscount(String name, float discount) {
        try { items.setDiscount(name, discount); commit(); }
        catch (Exception e) { rollback(); throw new RuntimeException(e); }
    }

    public void addItemToWarehouse(String name, int amount) {
        try { items.addToWarehouse(name, amount); commit(); }
        catch (Exception e) { rollback(); throw new RuntimeException(e); }
    }

    public void moveItemToShelf(String name, int amount) {
        try { items.moveToShelf(name, amount); commit(); }
        catch (Exception e) { rollback(); throw new RuntimeException(e); }
    }

    public void removeItemFromShelf(String name, int amount) {
        try { items.removeFromShelf(name, amount); commit(); }
        catch (Exception e) { rollback(); throw new RuntimeException(e); }
    }

    public void addItemCategory(String name, String categoryName) {
        try { items.addCategory(name, categoryName); commit(); }
        catch (Exception e) { rollback(); throw new RuntimeException(e); }
    }

    public void removeItemCategory(String name, String categoryName) {
        try { items.removeCategory(name, categoryName); commit(); }
        catch (Exception e) { rollback(); throw new RuntimeException(e); }
    }

    public List<ItemCategoryDTO> getItemCategories(String name) {
        try { return items.findCategories(name); }
        catch (Exception e) { throw new RuntimeException(e); }
    }

    /// ---------- Convenience for BL ------------------------------------- 

    public ItemDTO newItem(String name, int initialPrice, int discount, int minAmount,
                           String location, int warehouseCount, int shelfCount, String manufacturer) {
        ItemDTO item = new ItemDTO();
        item.name = name;
        item.initialPrice = initialPrice;
        item.discount = discount;
        item.minAmount = minAmount;
        item.location = location;
        item.warehouseCount = warehouseCount;
        item.shelfCount = shelfCount;
        item.manufacturer = manufacturer;

        return saveItem(item);
    }

    public CategoryDTO newCategory(String name, int discount) {
        CategoryDTO category = new CategoryDTO();
        category.name = name;
        category.discount = discount;

        return saveCategory(category);
    }

    public DefectItemDTO newDefectItem(String name, Date date, String type, int amount) {
        DefectItemDTO item = new DefectItemDTO();
        item.name = name;
        item.date = date;
        item.type = type;
        item.amount = amount;

        return saveDefectItem(item);
    }

    public ItemCategoryDTO newItemCategory(String itemName, String categoryName) {
        ItemCategoryDTO itemCategory = new ItemCategoryDTO();
        itemCategory.itemName = itemName;
        itemCategory.categoryName = categoryName;

        return itemCategory;
    }

    public SubcategoriesDTO newSubcategory(String categoryName, String subcategoryName) {
        SubcategoriesDTO subcategory = new SubcategoriesDTO();
        subcategory.category = categoryName;
        subcategory.subcategory = subcategoryName;

        return addSubcategory(subcategory);
    }
}