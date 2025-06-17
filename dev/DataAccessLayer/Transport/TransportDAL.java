package DataAccessLayer.Transport;

import DTO.TransportDTO;
import DomainLayer.Shift.ShiftBL;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TransportDAL implements  JdbcTransport{
    private final String _connection; // Database connection string
    public static final String TABLE_NAME = "TransportDAO";
    private int rowsEffected = 0;
    public TransportDAL() {
        String currentDirectory = System.getProperty("user.dir");

        Path dbPath = Paths.get(currentDirectory, "DataAccessLayer", "DataBase.db")
                .normalize()
                .toAbsolutePath();


        this._connection = "jdbc:sqlite:DataBase.db";
    }
    public void addTransport(TransportDTO dto) throws Exception {
        String sql = "INSERT INTO " + TABLE_NAME + " (" +
                TransportTableName.CN_DATE_TIME + ", " +
                TransportTableName.CN_WHICH_SHIFT + ", " +
                TransportTableName.CN_TRUCK_LICENSE_NUMBER + ", " +
                TransportTableName.CN_DRIVER_NAME + ", " +
                TransportTableName.CN_SOURCE_ADDRESS + ", " +
                TransportTableName.CN_OVERALL_SHIPMENT_WEIGHT +
                ") VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(_connection);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, dto.dateTime().toString());
            pstmt.setString(2, dto.whichShift().name());
            pstmt.setString(3, dto.truckLicenseNumber());
            pstmt.setString(4, dto.driverName());
            pstmt.setString(5, dto.sourceAddress());
            pstmt.setDouble(6, dto.overallShipmentWeight());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new Exception("The transport was not added.");
            }

        } catch (SQLException e) {
            throw new Exception("Database error while inserting transport: " + e.getMessage(), e);
        }
    }
    public void removeTransport(TransportDTO dto) throws Exception {
        String sql = "DELETE FROM " + TABLE_NAME + " WHERE " +
                TransportTableName.CN_DATE_TIME + " = ? AND " +
                TransportTableName.CN_WHICH_SHIFT + " = ? AND " +
                TransportTableName.CN_TRUCK_LICENSE_NUMBER + " = ? AND " +
                TransportTableName.CN_DRIVER_NAME + " = ?";

        try (Connection conn = DriverManager.getConnection(_connection);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, dto.dateTime().toString());
            pstmt.setString(2, dto.whichShift().name());
            pstmt.setString(3, dto.truckLicenseNumber());
            pstmt.setString(4, dto.driverName());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new Exception("No matching transport found to delete.");
            }

        } catch (SQLException e) {
            throw new Exception("Database error while deleting transport: " + e.getMessage(), e);
        }
    }
    public void updateStringField(TransportDTO dto, String columnName, String newValue) throws Exception {
        // הגנה מפני SQL Injection - רק שמות עמודות ידועים מותרים
        List<String> allowedColumns = List.of(
                TransportTableName.CN_DRIVER_NAME,
                TransportTableName.CN_TRUCK_LICENSE_NUMBER,
                TransportTableName.CN_SOURCE_ADDRESS
                // אל תכניס CN_DATE_TIME ו-CN_WHICH_SHIFT לפה – אלה לא String לעריכה
        );

        if (!allowedColumns.contains(columnName)) {
            throw new Exception("Invalid column name: " + columnName);
        }

        String sql = "UPDATE " + TABLE_NAME + " SET " + columnName + " = ? WHERE " +
                TransportTableName.CN_DATE_TIME + " = ? AND " +
                TransportTableName.CN_WHICH_SHIFT + " = ? AND " +
                TransportTableName.CN_TRUCK_LICENSE_NUMBER + " = ? AND " +
                TransportTableName.CN_DRIVER_NAME + " = ?";

        try (Connection conn = DriverManager.getConnection(_connection);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            System.out.println(newValue+","+dto.dateTime().toString()+","+dto.whichShift().name()+","+dto.truckLicenseNumber()+","+dto.driverName());
            pstmt.setString(1, newValue);
            pstmt.setString(2, dto.dateTime().toString());
            pstmt.setString(3, dto.whichShift().name());
            pstmt.setString(4, dto.truckLicenseNumber());
            pstmt.setString(5, dto.driverName());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new Exception("No matching transport found to update.");
            }

        } catch (SQLException e) {
            throw new Exception("Database error while updating transport field: " + e.getMessage(), e);
        }
    }
    public void updateShipmentWeight(TransportDTO dto, double newWeight) throws Exception {
        String sql = "UPDATE " + TABLE_NAME + " SET " +
                TransportTableName.CN_OVERALL_SHIPMENT_WEIGHT + " = ? WHERE " +
                TransportTableName.CN_DATE_TIME + " = ? AND " +
                TransportTableName.CN_WHICH_SHIFT + " = ? AND " +
                TransportTableName.CN_TRUCK_LICENSE_NUMBER + " = ? AND " +
                TransportTableName.CN_DRIVER_NAME + " = ?";

        try (Connection conn = DriverManager.getConnection(_connection);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setDouble(1, newWeight);
            pstmt.setString(2, dto.dateTime().toString());
            pstmt.setString(3, dto.whichShift().name());
            pstmt.setString(4, dto.truckLicenseNumber());
            pstmt.setString(5, dto.driverName());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new Exception("No matching transport found to update weight.");
            }

        } catch (SQLException e) {
            throw new Exception("Database error while updating shipment weight: " + e.getMessage(), e);
        }
    }

    public List<TransportDTO> getAllTransports() throws Exception {
        List<TransportDTO> transports = new ArrayList<>();

        String sql = "SELECT * FROM " + TABLE_NAME;

        try (Connection conn = DriverManager.getConnection(_connection);
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                LocalDateTime dateTime = LocalDateTime.parse(rs.getString(TransportTableName.CN_DATE_TIME));
                ShiftBL.shiftType shift = ShiftBL.shiftType.valueOf(rs.getString(TransportTableName.CN_WHICH_SHIFT));
                String truckLicense = rs.getString(TransportTableName.CN_TRUCK_LICENSE_NUMBER);
                String driverName = rs.getString(TransportTableName.CN_DRIVER_NAME);
                String sourceAddress = rs.getString(TransportTableName.CN_SOURCE_ADDRESS);
                double weight = rs.getDouble(TransportTableName.CN_OVERALL_SHIPMENT_WEIGHT);

                TransportDTO transport = new TransportDTO(dateTime, shift, truckLicense, driverName, sourceAddress, weight);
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