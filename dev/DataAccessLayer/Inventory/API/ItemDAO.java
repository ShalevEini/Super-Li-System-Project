package DataAccessLayer.Inventory.API;

import DTO.Inventory.ItemCategoryDTO;
import DTO.Inventory.ItemDTO;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public interface ItemDAO {
    ItemDTO save(ItemDTO item) throws SQLException;
    ItemDTO find(String name) throws SQLException;
    List<ItemDTO> findAll() throws SQLException; // empty list if noneq
    void delete(String name) throws SQLException;
    void deleteAll() throws SQLException; // delete all items
    void setDiscount(String name, float discount) throws SQLException; // 0 for no discount
    void addToWarehouse(String name, int amount) throws SQLException; // add to warehouse count
    void moveToShelf(String name, int amount) throws SQLException; // add to shelf count
    void removeFromShelf(String name, int amount) throws SQLException; // remove from shelf count
    void addCategory(String itemName, String categoryName) throws SQLException; // add item to category
    void removeCategory(String itemName, String categoryName) throws SQLException; // remove item from category
    List<ItemCategoryDTO> findCategories(String itemName) throws SQLException; // find categories of an item, empty list if none
}