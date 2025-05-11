package DataAccessLayer;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ItemController {
    private static final String TABLE_NAME = "ItemDAO";
    private final String connectionString;

    public ItemController() {
        this.connectionString = "jdbc:sqlite:DataBase.db";
    }

    public void createTableIfNotExists() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS " + TABLE_NAME + " (\n"
                + ItemDAO.CN_ITEM_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,\n"
                + ItemDAO.CN_NAME + " TEXT NOT NULL UNIQUE,\n"
                + ItemDAO.CN_BASE_WEIGHT + " REAL NOT NULL\n"
                + ");";
        try (Connection conn = DriverManager.getConnection(this.connectionString);
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        }
    }

    public void addItem(ItemDAO itemDAO) throws Exception {
        String sql = "INSERT INTO " + TABLE_NAME + " (" +
                ItemDAO.CN_NAME + ", " +
                ItemDAO.CN_BASE_WEIGHT + ") VALUES (?, ?)";

        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, itemDAO.getName());
            pstmt.setDouble(2, itemDAO.getBaseWeight());
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new Exception("The item was not added to the database.");
            }
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    itemDAO.setItemId(generatedKeys.getInt(1));
                } else {
                    throw new SQLException("Creating item failed, no ID obtained.");
                }
            }
        } catch (SQLException e) {
            if (e.getErrorCode() == 19) {
                throw new Exception("Item with name '" + itemDAO.getName() + "' already exists.", e);
            }
            throw new Exception("Database error adding item: " + e.getMessage(), e);
        }
    }

    public ItemDAO getItemById(int itemId) {
        String sql = "SELECT * FROM " + TABLE_NAME + " WHERE " + ItemDAO.CN_ITEM_ID + " = ?";
        ItemDAO itemDAO = null;
        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, itemId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                itemDAO = new ItemDAO(
                        rs.getInt(ItemDAO.CN_ITEM_ID),
                        rs.getString(ItemDAO.CN_NAME),
                        rs.getDouble(ItemDAO.CN_BASE_WEIGHT)
                );
                itemDAO.persistAfterLoad();
            }
        } catch (SQLException e) {
            System.err.println("Database error fetching item ID '" + itemId + "': " + e.getMessage());
        }
        return itemDAO;
    }

    public ItemDAO getItemByName(String name) {
        String sql = "SELECT * FROM " + TABLE_NAME + " WHERE " + ItemDAO.CN_NAME + " = ?";
        ItemDAO itemDAO = null;
        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                itemDAO = new ItemDAO(
                        rs.getInt(ItemDAO.CN_ITEM_ID),
                        rs.getString(ItemDAO.CN_NAME),
                        rs.getDouble(ItemDAO.CN_BASE_WEIGHT)
                );
                itemDAO.persistAfterLoad();
            }
        } catch (SQLException e) {
            System.err.println("Database error fetching item name '" + name + "': " + e.getMessage());
        }
        return itemDAO;
    }

    public List<ItemDAO> getAllItems() {
        List<ItemDAO> itemsList = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLE_NAME;
        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                ItemDAO itemDAO = new ItemDAO(
                        rs.getInt(ItemDAO.CN_ITEM_ID),
                        rs.getString(ItemDAO.CN_NAME),
                        rs.getDouble(ItemDAO.CN_BASE_WEIGHT)
                );
                itemDAO.persistAfterLoad();
                itemsList.add(itemDAO);
            }
        } catch (SQLException e) {
            System.err.println("Database error fetching all items: " + e.getMessage());
        }
        return itemsList;
    }

    public void updateItem(ItemDAO itemDAO) throws Exception {
        String sql = "UPDATE " + TABLE_NAME + " SET " +
                ItemDAO.CN_NAME + " = ?, " +
                ItemDAO.CN_BASE_WEIGHT + " = ? " +
                "WHERE " + ItemDAO.CN_ITEM_ID + " = ?";
        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, itemDAO.getName());
            pstmt.setDouble(2, itemDAO.getBaseWeight());
            pstmt.setInt(3, itemDAO.getItemId());
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new Exception("Item with ID '" + itemDAO.getItemId() + "' not found for update.");
            }
        } catch (SQLException e) {
            if (e.getErrorCode() == 19) {
                throw new Exception("Cannot update item: Name '" + itemDAO.getName() + "' may already exist for another item.", e);
            }
            throw new Exception("Database error updating item: " + e.getMessage(), e);
        }
    }

    public void deleteItem(int itemId) throws Exception {
        String sql = "DELETE FROM " + TABLE_NAME + " WHERE " + ItemDAO.CN_ITEM_ID + " = ?";
        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, itemId);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new Exception("Item with ID '" + itemId + "' not found for deletion.");
            }
        } catch (SQLException e) {
            throw new Exception("Database error deleting item: " + e.getMessage(), e);
        }
    }
    public void deleteAllData() {
        String sql = "DELETE FROM " + TABLE_NAME;
        try (Connection con = DriverManager.getConnection(this.connectionString);
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Database error while deleting all rows from table '" + TABLE_NAME + "': " + e.getMessage());
        }
    }
}