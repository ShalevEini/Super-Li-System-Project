package DataAccessLayer;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DocumentItemController {
    private static final String TABLE_NAME = "DocumentItemDAO";
    private final String connectionString;

    public DocumentItemController() {
        this.connectionString = "jdbc:sqlite:DataBase.db";
    }

    public void addDocumentItem(DocumentItemDAO docItemDAO) throws Exception {
        String sql = "INSERT INTO " + TABLE_NAME + " (" +
                DocumentItemDAO.CN_DOCUMENT_ID + ", " +
                DocumentItemDAO.CN_ITEM_ID + ", " +
                DocumentItemDAO.CN_QUANTITY + ", " +
                DocumentItemDAO.CN_ITEM_WEIGHT_AT_TIME +
                ") VALUES (?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, docItemDAO.getDocumentId());
            pstmt.setInt(2, docItemDAO.getItemId());
            pstmt.setInt(3, docItemDAO.getQuantity());
            pstmt.setDouble(4, docItemDAO.getItemWeightAtTimeOfShipment());
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new Exception("The document item was not added.");
            }
        } catch (SQLException e) {
            if (e.getErrorCode() == 19) {
                throw new Exception("Item ID " + docItemDAO.getItemId() + " already exists for document ID " + docItemDAO.getDocumentId() + ". This combination should be unique.", e);
            }
            throw new Exception("Database error adding document item: " + e.getMessage(), e);
        }
    }

    public List<DocumentItemDAO> getItemsByDocumentId(int documentId) {
        List<DocumentItemDAO> items = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLE_NAME + " WHERE " + DocumentItemDAO.CN_DOCUMENT_ID + " = ?";
        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, documentId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                DocumentItemDAO itemDAO = new DocumentItemDAO(
                        rs.getInt(DocumentItemDAO.CN_DOCUMENT_ID),
                        rs.getInt(DocumentItemDAO.CN_ITEM_ID),
                        rs.getInt(DocumentItemDAO.CN_QUANTITY),
                        rs.getDouble(DocumentItemDAO.CN_ITEM_WEIGHT_AT_TIME)
                );
                itemDAO.persistAfterLoad();
                items.add(itemDAO);
            }
        } catch (SQLException e) {
            System.err.println("Database error fetching items for document ID '" + documentId + "': " + e.getMessage());
        }
        return items;
    }

    public void deleteItemsByDocumentId(int documentId) throws SQLException {
        String sql = "DELETE FROM " + TABLE_NAME + " WHERE " + DocumentItemDAO.CN_DOCUMENT_ID + " = ?";
        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, documentId);
            pstmt.executeUpdate();
        }
    }

    public void deleteAllData() {
        String sql = "DELETE FROM " + TABLE_NAME;
        try (Connection con = DriverManager.getConnection(this.connectionString);
             PreparedStatement stmt = con.prepareStatement(sql)) {
            int rowsAffected = stmt.executeUpdate();
            System.out.println("Deleted " + rowsAffected + " rows from table " + TABLE_NAME);
        } catch (SQLException e) {
            System.err.println("Database error while deleting all rows from table '" + TABLE_NAME + "': " + e.getMessage());
        }
    }
}