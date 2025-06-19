package DataAccessLayer.Inventory.DAO;

import DTO.Inventory.CategoryDTO;
import DTO.Inventory.ItemCategoryDTO;
import DTO.Inventory.ItemDTO;
import DataAccessLayer.Inventory.API.ItemDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ItemDAOImpl implements ItemDAO {
    private final Connection conn;

    public ItemDAOImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public ItemDTO save(ItemDTO item) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO inventory_item(name, location, warehouse_count, shelf_count, discount, min_amount, initial_price, manufacturer) VALUES(?,?,?,?,?,?,?,?) " +
                        "ON CONFLICT(name) DO UPDATE SET location=excluded.location, warehouse_count=excluded.warehouse_count, shelf_count=excluded.shelf_count, discount=excluded.discount, min_amount=excluded.min_amount, initial_price=excluded.initial_price, manufacturer=excluded.manufacturer")) {
            ps.setString(1, item.name);
            ps.setString(2, item.location);
            ps.setInt(3, item.warehouseCount);
            ps.setInt(4, item.shelfCount);
            ps.setFloat(5, item.discount);
            ps.setInt(6, item.minAmount);
            ps.setFloat(7, item.initialPrice);
            ps.setString(8, item.manufacturer);
            ps.executeUpdate();
            return item;
        }
    }


    @Override
    public ItemDTO find(String name) throws SQLException {
        String sql = "SELECT * FROM inventory_item WHERE name = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null; // null-if-absent
            }
        }
    }

    @Override
    public List<ItemDTO> findAll() throws SQLException {
        String sql = "SELECT * FROM inventory_item";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            List<ItemDTO> items = new ArrayList<>();
            while (rs.next()) {
                items.add(map(rs));
            }
            return items; // empty list if none
        }
    }

    @Override
    public void delete(String name) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM inventory_item WHERE name = ?")) {
            ps.setString(1, name);
            ps.executeUpdate();
        }
    }

    @Override
    public void deleteAll() throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM inventory_item")) {
            ps.executeUpdate();
        }
        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM item_discounts")) {
            ps.executeUpdate();
        }
        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM defect_items")) {
            ps.executeUpdate();
        }
        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM category_items")) {
            ps.executeUpdate();
        }
    }

    @Override
    public void setDiscount(String name, float discount) throws SQLException {
        String sql = "UPDATE inventory_item SET discount = ? WHERE name = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setFloat(1, discount);
            ps.setString(2, name);
            ps.executeUpdate();
        }
    }

    @Override
    public void addToWarehouse(String name, int amount) throws SQLException {
        String sql = "UPDATE inventory_item SET warehouse_count = warehouse_count + ? WHERE name = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, amount);
            ps.setString(2, name);
            ps.executeUpdate();
        }
    }

    @Override
    public void moveToShelf(String name, int amount) throws SQLException {
        String sql = "UPDATE inventory_item SET shelf_count = shelf_count + ? WHERE name = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, amount);
            ps.setString(2, name);
            ps.executeUpdate();
        }
    }

    @Override
    public void removeFromShelf(String name, int amount) throws SQLException {
        String sql = "UPDATE inventory_item SET shelf_count = shelf_count - ? WHERE name = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, amount);
            ps.setString(2, name);
            ps.executeUpdate();
        }
    }

    @Override
    public void addCategory(String itemName, String categoryName) throws SQLException {
        String sql = "INSERT INTO category_items(item_name, category_name) VALUES(?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, itemName);
            ps.setString(2, categoryName);
            ps.executeUpdate();
        }
        catch (Exception e){
            throw  new RuntimeException(e.getMessage());
        }
    }

    @Override
    public void removeCategory(String itemName, String categoryName) throws SQLException {
        String sql = "DELETE FROM category_items WHERE item_name = ? AND category_name = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, itemName);
            ps.setString(2, categoryName);
            ps.executeUpdate();
        }
    }

    @Override
    public List<ItemCategoryDTO> findCategories(String itemName) throws SQLException {
        String sql = "SELECT category_name FROM category_items WHERE item_name = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, itemName);
            try (ResultSet rs = ps.executeQuery()) {
                List<ItemCategoryDTO> categories = new ArrayList<>();
                while (rs.next()) {
                    ItemCategoryDTO category = new ItemCategoryDTO();
                    category.categoryName = rs.getString("category_name");
                    categories.add(category);
                }
                return categories; // empty list if none
            }
        }
    }

    private ItemDTO map(ResultSet rs) throws SQLException {
        ItemDTO item = new ItemDTO();
        item.name = rs.getString("name");
        item.initialPrice = rs.getFloat("initial_price");
        item.discount = rs.getFloat("discount");
        item.warehouseCount = rs.getInt("warehouse_count");
        item.shelfCount = rs.getInt("shelf_count");
        item.manufacturer = rs.getString("manufacturer");
        item.location = rs.getString("location");
        item.minAmount = rs.getInt("min_amount");

        return item;
    }
}
