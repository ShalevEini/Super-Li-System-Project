package DataAccessLayer.Transport;

import DTO.DocumentItemDTO;
import DomainLayer.Shift.ShiftBL;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;



public class DocumentItemDAL implements JdbcDocumentItem {
    private final String _connection; // Database connection string
    public static final String TABLE_NAME = "TransportDocumentDAO";
    private int rowsEffected = 0;
    public DocumentItemDAL() {
        String currentDirectory = System.getProperty("user.dir");

        Path dbPath = Paths.get(currentDirectory, "DataAccessLayer", "DataBase.db")
                .normalize()
                .toAbsolutePath();


        this._connection = "jdbc:sqlite:DataBase.db";
    }

    public void addDocumentItem(DocumentItemDTO dto) throws Exception {
        String sql = "INSERT INTO " + TABLE_NAME + " (" +
                DocumentItemTableName.CN_DRIVER + ", " +
                DocumentItemTableName.CN_TRUCK + ", " +
                DocumentItemTableName.CN_DATE + ", " +
                DocumentItemTableName.CN_WHICH_SHIFT + ", " +
                DocumentItemTableName.CN_ITEM + ", " +
                DocumentItemTableName.CN_QUANTITY + ", " +
                DocumentItemTableName.CN_BRANCH +
                ") VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(_connection);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, dto.driverName());
            pstmt.setString(2, dto.truck());
            pstmt.setString(3, dto.dateTime().toString());
            pstmt.setString(4, dto.whichShift().name());
            pstmt.setString(5, dto.item());
            pstmt.setInt(6, dto.quantity());
            pstmt.setString(7, dto.branch());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new Exception("The document item was not added.");
            }

        } catch (SQLException e) {
            throw new Exception("Database error while inserting document item: " + e.getMessage(), e);
        }
    }
    public void updateDocumentItemQuantity(DocumentItemDTO dto) throws Exception {
        String sql = "UPDATE " + TABLE_NAME + " SET " +
                DocumentItemTableName.CN_QUANTITY + " = ? WHERE " +
                DocumentItemTableName.CN_DATE + " = ? AND " +
                DocumentItemTableName.CN_WHICH_SHIFT + " = ? AND " +
                DocumentItemTableName.CN_DRIVER + " = ? AND " +
                DocumentItemTableName.CN_TRUCK + " = ? AND " +
                DocumentItemTableName.CN_BRANCH + " = ? AND " +
                DocumentItemTableName.CN_ITEM + " = ?";

        try (Connection conn = DriverManager.getConnection(_connection);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, dto.quantity());
            pstmt.setString(2, dto.dateTime().toString());
            pstmt.setString(3, dto.whichShift().name());
            pstmt.setString(4, dto.driverName());
            pstmt.setString(5, dto.truck());
            pstmt.setString(6, dto.branch());
            pstmt.setString(7, dto.item());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new Exception("No matching document item found to update.");
            }

        } catch (SQLException e) {
            throw new Exception("Database error while updating document item quantity: " + e.getMessage(), e);
        }
    }
    public void deleteDocumentItem(DocumentItemDTO dto) throws Exception {
        String sql = "DELETE FROM " + TABLE_NAME + " WHERE " +
                DocumentItemTableName.CN_DATE + " = ? AND " +
                DocumentItemTableName.CN_WHICH_SHIFT + " = ? AND " +
                DocumentItemTableName.CN_DRIVER + " = ? AND " +
                DocumentItemTableName.CN_TRUCK + " = ? AND " +
                DocumentItemTableName.CN_BRANCH + " = ? AND " +
                DocumentItemTableName.CN_ITEM + " = ?";

        try (Connection conn = DriverManager.getConnection(_connection);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, dto.dateTime().toString());
            pstmt.setString(2, dto.whichShift().name());
            pstmt.setString(3, dto.driverName());
            pstmt.setString(4, dto.truck());
            pstmt.setString(5, dto.branch());
            pstmt.setString(6, dto.item());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new Exception("No matching document item found to delete.");
            }

        } catch (SQLException e) {
            throw new Exception("Database error while deleting document item: " + e.getMessage(), e);
        }
    }
    public List<DocumentItemDTO> getDocumentsByTransport(LocalDateTime dateTime, ShiftBL.shiftType whichShift,
                                                         String driverName, String truck) throws Exception {
        List<DocumentItemDTO> results = new ArrayList<>();
//        System.out.println(dateTime+","+whichShift.name()+","+driverName+","+truck);

        String sql = "SELECT * FROM " + TABLE_NAME + " WHERE " +
                DocumentItemTableName.CN_DATE + " = ? AND " +
                DocumentItemTableName.CN_WHICH_SHIFT + " = ? AND " +
                DocumentItemTableName.CN_DRIVER + " = ? AND " +
                DocumentItemTableName.CN_TRUCK + " = ?";

        try (Connection conn = DriverManager.getConnection(_connection);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, dateTime.toString());
            pstmt.setString(2, whichShift.name());
            pstmt.setString(3, driverName);
            pstmt.setString(4, truck);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    String item = rs.getString(DocumentItemTableName.CN_ITEM);
                    int quantity = rs.getInt(DocumentItemTableName.CN_QUANTITY);
                    String branch = rs.getString(DocumentItemTableName.CN_BRANCH);

                    DocumentItemDTO doc = new DocumentItemDTO(
                            driverName,
                            truck,
                            dateTime,
                            whichShift,
                            item,
                            quantity,
                            branch
                    );
                    results.add(doc);
//                    System.out.println(results.size());

                }
            }

        } catch (SQLException e) {
            throw new Exception("Database error while retrieving document items: " + e.getMessage(), e);
        }
        return results;
    }
    public void updateDocumentItemField(DocumentItemDTO dto, String columnName, String newValue) throws Exception {
        // רק שדות שמותר לעדכן (הגנה מפני SQL injection)
        List<String> allowedColumns = List.of(
                DocumentItemTableName.CN_DRIVER,
                DocumentItemTableName.CN_TRUCK
        );

        if (!allowedColumns.contains(columnName)) {
            throw new Exception("Invalid column name: " + columnName);
        }

        String sql = "UPDATE " + TABLE_NAME + " SET " + columnName + " = ? WHERE " +
                DocumentItemTableName.CN_DATE + " = ? AND " +
                DocumentItemTableName.CN_WHICH_SHIFT + " = ? AND " +
                DocumentItemTableName.CN_DRIVER + " = ? AND " +
                DocumentItemTableName.CN_TRUCK + " = ? AND " +
                DocumentItemTableName.CN_BRANCH + " = ? AND " +
                DocumentItemTableName.CN_ITEM + " = ?";

        try (Connection conn = DriverManager.getConnection(_connection);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, newValue); // הערך החדש
            pstmt.setString(2, dto.driverName().toString());
            pstmt.setString(3, dto.whichShift().name());
            pstmt.setString(4, dto.driverName());
            pstmt.setString(5, dto.truck());
            pstmt.setString(6, dto.branch());
            pstmt.setString(7, dto.item());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new Exception("No matching document item found to update.");
            }

        } catch (SQLException e) {
            throw new Exception("Database error while updating document item: " + e.getMessage(), e);
        }
    }

    public void deleteAllDocumentItems() throws Exception {
        String sql = "DELETE FROM " + TABLE_NAME;

        try (Connection conn = DriverManager.getConnection(_connection);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            int rowsAffected = stmt.executeUpdate();
            System.out.println("Deleted " + rowsAffected + " document item(s) from the table.");

        } catch (SQLException e) {
            throw new Exception("Database error while deleting all document items: " + e.getMessage(), e);
        }
    }






}