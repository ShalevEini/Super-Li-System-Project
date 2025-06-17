package DataAccessLayer.Item;

import DTO.ItemDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ItemDAL implements JdbcItem{
    private static final String TABLE_NAME = "ItemDAO";
    private final String connectionString;

    public ItemDAL() {
        this.connectionString = "jdbc:sqlite:DataBase.db";
    }



    public void addItem(ItemDTO dto) throws Exception {
        String sql = "INSERT INTO " + TABLE_NAME + " (" +
                ItemTableName.CN_NAME + ", " +
                ItemTableName.CN_BASE_WEIGHT + ") VALUES (?, ?)";

        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, dto.name());
            pstmt.setDouble(2, dto.weight());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new Exception("The item was not added to the database.");
            }

        } catch (SQLException e) {
            if (e.getErrorCode() == 19) {
                throw new Exception("Item with name '" + dto.name() + "' already exists.", e);
            }
            throw new Exception("Database error adding item: " + e.getMessage(), e);
        }
    }





    public List<ItemDTO> getAllItems() {
        List<ItemDTO> itemsList = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLE_NAME;
        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                ItemDTO itemDAO = new ItemDTO(
                        rs.getString(ItemTableName.CN_NAME),
                        rs.getDouble(ItemTableName.CN_BASE_WEIGHT)
                );
                itemsList.add(itemDAO);
            }
        } catch (SQLException e) {
            System.err.println("Database error fetching all items: " + e.getMessage());
        }
        return itemsList;
    }


    public void deleteItemByName(String name) throws Exception {
        String sql = "DELETE FROM " + TABLE_NAME + " WHERE " + ItemTableName.CN_NAME + " = ?";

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