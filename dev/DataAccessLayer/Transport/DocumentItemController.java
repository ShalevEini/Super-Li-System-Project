package DataAccessLayer.Transport;

import DomainLayer.Shift.ShiftBL;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;



public class DocumentItemController {
    private final String _connection; // Database connection string
    public static final String TABLE_NAME = "TransportDocumentDAO";
    private int rowsEffected = 0;
    public DocumentItemController() {
        String currentDirectory = System.getProperty("user.dir");

        Path dbPath = Paths.get(currentDirectory, "DataAccessLayer", "DataBase.db")
                .normalize()
                .toAbsolutePath();


        this._connection = "jdbc:sqlite:DataBase.db";
    }
    public void addDocumentItem(DocumentItemDAO item) throws Exception {
        String sql = "INSERT INTO " + TABLE_NAME + " (" +
                DocumentItemDAO.CN_DRIVER + ", " +
                DocumentItemDAO.CN_TRUCK + ", " +
                DocumentItemDAO.CN_DATE + ", " +
                DocumentItemDAO.CN_WHICH_SHIFT + ", " +
                DocumentItemDAO.CN_ITEM + ", " +
                DocumentItemDAO.CN_QUANTITY + ", " +
                DocumentItemDAO.CN_BRANCH +
                ") VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(_connection);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, item.getDriverName());
            pstmt.setString(2, item.getTruck());
            pstmt.setString(3, item.getDateTime().toString());
            pstmt.setString(4, item.getWhichShift().name());
            pstmt.setString(5, item.getItem());
            pstmt.setInt(6, item.getQuantity());
            pstmt.setString(7, item.getBranch());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new Exception("The document item was not added.");
            }

        } catch (SQLException e) {
            throw new Exception("Database error while inserting document item: " + e.getMessage(), e);
        }
    }
    public void updateDocumentItemQuantity(DocumentItemDAO item) throws Exception {
        String sql = "UPDATE " + TABLE_NAME + " SET " +
                DocumentItemDAO.CN_QUANTITY + " = ? WHERE " +
                DocumentItemDAO.CN_DATE + " = ? AND " +
                DocumentItemDAO.CN_WHICH_SHIFT + " = ? AND " +
                DocumentItemDAO.CN_DRIVER + " = ? AND " +
                DocumentItemDAO.CN_TRUCK + " = ? AND " +
                DocumentItemDAO.CN_BRANCH + " = ? AND " +
                DocumentItemDAO.CN_ITEM + " = ?";

        try (Connection conn = DriverManager.getConnection(_connection);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, item.getQuantity());
            pstmt.setString(2, item.getDateTime().toString());
            pstmt.setString(3, item.getWhichShift().name());
            pstmt.setString(4, item.getDriverName());
            pstmt.setString(5, item.getTruck());
            pstmt.setString(6, item.getBranch());
            pstmt.setString(7, item.getItem());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new Exception("No matching document item found to update.");
            }

        } catch (SQLException e) {
            throw new Exception("Database error while updating document item quantity: " + e.getMessage(), e);
        }
    }
    public void deleteDocumentItem(DocumentItemDAO item) throws Exception {
        String sql = "DELETE FROM " + TABLE_NAME + " WHERE " +
                DocumentItemDAO.CN_DATE + " = ? AND " +
                DocumentItemDAO.CN_WHICH_SHIFT + " = ? AND " +
                DocumentItemDAO.CN_DRIVER + " = ? AND " +
                DocumentItemDAO.CN_TRUCK + " = ? AND " +
                DocumentItemDAO.CN_BRANCH + " = ? AND " +
                DocumentItemDAO.CN_ITEM + " = ?";

        try (Connection conn = DriverManager.getConnection(_connection);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, item.getDateTime().toString());
            pstmt.setString(2, item.getWhichShift().name());
            pstmt.setString(3, item.getDriverName());
            pstmt.setString(4, item.getTruck());
            pstmt.setString(5, item.getBranch());
            pstmt.setString(6, item.getItem());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new Exception("No matching document item found to delete.");
            }

        } catch (SQLException e) {
            throw new Exception("Database error while deleting document item: " + e.getMessage(), e);
        }
    }
    public List<DocumentItemDAO> getDocumentsByTransport(LocalDateTime dateTime, ShiftBL.shiftType whichShift,
                                                         String driverName, String truck) throws Exception {
        List<DocumentItemDAO> results = new ArrayList<>();
//        System.out.println(dateTime+","+whichShift.name()+","+driverName+","+truck);

        String sql = "SELECT * FROM " + TABLE_NAME + " WHERE " +
                DocumentItemDAO.CN_DATE + " = ? AND " +
                DocumentItemDAO.CN_WHICH_SHIFT + " = ? AND " +
                DocumentItemDAO.CN_DRIVER + " = ? AND " +
                DocumentItemDAO.CN_TRUCK + " = ?";

        try (Connection conn = DriverManager.getConnection(_connection);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, dateTime.toString());
            pstmt.setString(2, whichShift.name());
            pstmt.setString(3, driverName);
            pstmt.setString(4, truck);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    String item = rs.getString(DocumentItemDAO.CN_ITEM);
                    int quantity = rs.getInt(DocumentItemDAO.CN_QUANTITY);
                    String branch = rs.getString(DocumentItemDAO.CN_BRANCH);

                    DocumentItemDAO doc = new DocumentItemDAO(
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
    public void updateDocumentItemField(DocumentItemDAO item, String columnName, String newValue) throws Exception {
        // רק שדות שמותר לעדכן (הגנה מפני SQL injection)
        List<String> allowedColumns = List.of(
                DocumentItemDAO.CN_DRIVER,
                DocumentItemDAO.CN_TRUCK
        );

        if (!allowedColumns.contains(columnName)) {
            throw new Exception("Invalid column name: " + columnName);
        }

        String sql = "UPDATE " + TABLE_NAME + " SET " + columnName + " = ? WHERE " +
                DocumentItemDAO.CN_DATE + " = ? AND " +
                DocumentItemDAO.CN_WHICH_SHIFT + " = ? AND " +
                DocumentItemDAO.CN_DRIVER + " = ? AND " +
                DocumentItemDAO.CN_TRUCK + " = ? AND " +
                DocumentItemDAO.CN_BRANCH + " = ? AND " +
                DocumentItemDAO.CN_ITEM + " = ?";

        try (Connection conn = DriverManager.getConnection(_connection);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, newValue); // הערך החדש
            pstmt.setString(2, item.getDateTime().toString());
            pstmt.setString(3, item.getWhichShift().name());
            pstmt.setString(4, item.getDriverName());
            pstmt.setString(5, item.getTruck());
            pstmt.setString(6, item.getBranch());
            pstmt.setString(7, item.getItem());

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