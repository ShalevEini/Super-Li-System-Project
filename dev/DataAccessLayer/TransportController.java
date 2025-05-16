package DataAccessLayer;

import DomainLayer.ShiftBL;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class TransportController {
    private final String _connection; // Database connection string
    public static final String TABLE_NAME = "TransportDAO";
    private int rowsEffected = 0;
    public TransportController() {
        String currentDirectory = System.getProperty("user.dir");

        Path dbPath = Paths.get(currentDirectory, "DataAccessLayer", "DataBase.db")
                .normalize()
                .toAbsolutePath();


        this._connection = "jdbc:sqlite:DataBase.db";
    }
    public void addTransport(TransportDAO transportDAO) throws Exception {
        String sql = "INSERT INTO " + TABLE_NAME + " (" +
                TransportDAO.CN_DATE_TIME + ", " +
                TransportDAO.CN_WHICH_SHIFT + ", " +
                TransportDAO.CN_TRUCK_LICENSE_NUMBER + ", " +
                TransportDAO.CN_DRIVER_NAME + ", " +
                TransportDAO.CN_SOURCE_ADDRESS + ", " +
                TransportDAO.CN_OVERALL_SHIPMENT_WEIGHT +
                ") VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(_connection);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, transportDAO.getDateTime().toString());
            pstmt.setString(2, transportDAO.getWhichShift().name());
            pstmt.setString(3, transportDAO.getTruckLicenseNumber());
            pstmt.setString(4, transportDAO.getDriverName());
            pstmt.setString(5, transportDAO.getSourceAddress());
            pstmt.setDouble(6, transportDAO.getOverallShipmentWeight());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new Exception("The transport was not added.");
            }

        } catch (SQLException e) {
            throw new Exception("Database error while inserting transport: " + e.getMessage(), e);
        }
    }
    public void removeTransport(TransportDAO transportDAO) throws Exception {
        String sql = "DELETE FROM " + TABLE_NAME + " WHERE " +
                TransportDAO.CN_DATE_TIME + " = ? AND " +
                TransportDAO.CN_WHICH_SHIFT + " = ? AND " +
                TransportDAO.CN_TRUCK_LICENSE_NUMBER + " = ? AND " +
                TransportDAO.CN_DRIVER_NAME + " = ?";

        try (Connection conn = DriverManager.getConnection(_connection);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, transportDAO.getDateTime().toString());
            pstmt.setString(2, transportDAO.getWhichShift().name());
            pstmt.setString(3, transportDAO.getTruckLicenseNumber());
            pstmt.setString(4, transportDAO.getDriverName());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new Exception("No matching transport found to delete.");
            }

        } catch (SQLException e) {
            throw new Exception("Database error while deleting transport: " + e.getMessage(), e);
        }
    }
    public void updateStringField(TransportDAO transportDAO, String columnName, String newValue) throws Exception {
        // הגנה מפני SQL Injection - רק שמות עמודות ידועים מותרים
        List<String> allowedColumns = List.of(
                TransportDAO.CN_DRIVER_NAME,
                TransportDAO.CN_TRUCK_LICENSE_NUMBER,
                TransportDAO.CN_SOURCE_ADDRESS
                // אל תכניס CN_DATE_TIME ו-CN_WHICH_SHIFT לפה – אלה לא String לעריכה
        );

        if (!allowedColumns.contains(columnName)) {
            throw new Exception("Invalid column name: " + columnName);
        }

        String sql = "UPDATE " + TABLE_NAME + " SET " + columnName + " = ? WHERE " +
                TransportDAO.CN_DATE_TIME + " = ? AND " +
                TransportDAO.CN_WHICH_SHIFT + " = ? AND " +
                TransportDAO.CN_TRUCK_LICENSE_NUMBER + " = ? AND " +
                TransportDAO.CN_DRIVER_NAME + " = ?";

        try (Connection conn = DriverManager.getConnection(_connection);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, newValue);
            pstmt.setString(2, transportDAO.getDateTime().toString());
            pstmt.setString(3, transportDAO.getWhichShift().name());
            pstmt.setString(4, transportDAO.getTruckLicenseNumber());
            pstmt.setString(5, transportDAO.getDriverName());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new Exception("No matching transport found to update.");
            }

        } catch (SQLException e) {
            throw new Exception("Database error while updating transport field: " + e.getMessage(), e);
        }
    }
    public void updateShipmentWeight(TransportDAO transportDAO, double newWeight) throws Exception {
        String sql = "UPDATE " + TABLE_NAME + " SET " +
                TransportDAO.CN_OVERALL_SHIPMENT_WEIGHT + " = ? WHERE " +
                TransportDAO.CN_DATE_TIME + " = ? AND " +
                TransportDAO.CN_WHICH_SHIFT + " = ? AND " +
                TransportDAO.CN_TRUCK_LICENSE_NUMBER + " = ? AND " +
                TransportDAO.CN_DRIVER_NAME + " = ?";

        try (Connection conn = DriverManager.getConnection(_connection);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setDouble(1, newWeight);
            pstmt.setString(2, transportDAO.getDateTime().toString());
            pstmt.setString(3, transportDAO.getWhichShift().name());
            pstmt.setString(4, transportDAO.getTruckLicenseNumber());
            pstmt.setString(5, transportDAO.getDriverName());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new Exception("No matching transport found to update weight.");
            }

        } catch (SQLException e) {
            throw new Exception("Database error while updating shipment weight: " + e.getMessage(), e);
        }
    }

    public List<TransportDAO> getAllTransports() throws Exception {
        List<TransportDAO> transports = new ArrayList<>();

        String sql = "SELECT * FROM " + TABLE_NAME;

        try (Connection conn = DriverManager.getConnection(_connection);
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                LocalDateTime dateTime = LocalDateTime.parse(rs.getString(TransportDAO.CN_DATE_TIME));
                ShiftBL.shiftType shift = ShiftBL.shiftType.valueOf(rs.getString(TransportDAO.CN_WHICH_SHIFT));
                String truckLicense = rs.getString(TransportDAO.CN_TRUCK_LICENSE_NUMBER);
                String driverName = rs.getString(TransportDAO.CN_DRIVER_NAME);
                String sourceAddress = rs.getString(TransportDAO.CN_SOURCE_ADDRESS);
                double weight = rs.getDouble(TransportDAO.CN_OVERALL_SHIPMENT_WEIGHT);

                TransportDAO transport = new TransportDAO(shift, dateTime, truckLicense, driverName, sourceAddress, weight);
                transports.add(transport);
            }

        } catch (SQLException e) {
            throw new Exception("Database error while retrieving transports: " + e.getMessage(), e);
        }

        return transports;
    }

    public void deleteAllTransports() throws Exception {
        String sql = "DELETE FROM " + TABLE_NAME;

        try (Connection conn = DriverManager.getConnection(_connection);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            int rowsAffected = stmt.executeUpdate();
            System.out.println("Deleted " + rowsAffected + " transport(s) from the table.");

        } catch (SQLException e) {
            throw new Exception("Database error while deleting all transports: " + e.getMessage(), e);
        }
    }






}