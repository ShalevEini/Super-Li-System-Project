package DataAccessLayer.Item;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ItemController {
    private static final String TABLE_NAME = "ItemDAO";
    private final String connectionString;

    public ItemController() {
        this.connectionString = "jdbc:sqlite:DataBase.db";
    }



    public void addItem(ItemDAO dao) throws Exception {
        String sql = "INSERT INTO " + TABLE_NAME + " (" +
                ItemDAO.CN_NAME + ", " +
                ItemDAO.CN_BASE_WEIGHT + ") VALUES (?, ?)";

        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, dao.getName());
            pstmt.setDouble(2, dao.getBaseWeight());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new Exception("The item was not added to the database.");
            }

        } catch (SQLException e) {
            if (e.getErrorCode() == 19) {
                throw new Exception("Item with name '" + dao.getName() + "' already exists.", e);
            }
            throw new Exception("Database error adding item: " + e.getMessage(), e);
        }
    }





    public List<ItemDAO> getAllItems() {
        List<ItemDAO> itemsList = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLE_NAME;
        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                ItemDAO itemDAO = new ItemDAO(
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


    public void deleteItemByName(String name) throws Exception {
        String sql = "DELETE FROM " + TABLE_NAME + " WHERE " + ItemDAO.CN_NAME + " = ?";

        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected == 0) {
                throw new Exception("Item with name '" + name + "' not found for deletion.");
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