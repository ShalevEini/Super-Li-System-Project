package DataAccessLayer;

import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class TransportController {
    private static final String TABLE_NAME = "TransportDAO";
    private final String connectionString;

    public TransportController() {
        this.connectionString = "jdbc:sqlite:DataBase.db";
    }

    public void addTransport(TransportDAO transportDAO) throws Exception {
        String sql = "INSERT INTO " + TABLE_NAME + " (" +
                TransportDAO.CN_DATE_TIME + ", " +
                TransportDAO.CN_TRUCK_LICENSE_NUMBER + ", " +
                TransportDAO.CN_DRIVER_NAME + ", " +
                TransportDAO.CN_SOURCE_ADDRESS + ", " +
                TransportDAO.CN_OVERALL_SHIPMENT_WEIGHT +
                ") VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, transportDAO.getDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
            pstmt.setString(2, transportDAO.getTruckLicenseNumber());
            pstmt.setString(3, transportDAO.getDriverName());
            pstmt.setString(4, transportDAO.getSourceAddress());
            pstmt.setDouble(5, transportDAO.getOverallShipmentWeight());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new Exception("The transport was not added to the database.");
            }
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    transportDAO.setTransportId(generatedKeys.getInt(1));
                } else {
                    throw new SQLException("Creating transport failed, no ID obtained.");
                }
            }
        } catch (SQLException e) {
            throw new Exception("Database error adding transport: " + e.getMessage(), e);
        }
    }

    public TransportDAO getTransportById(int transportId) {
        String sql = "SELECT * FROM " + TABLE_NAME + " WHERE " + TransportDAO.CN_TRANSPORT_ID + " = ?";
        TransportDAO transportDAO = null;
        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, transportId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                transportDAO = new TransportDAO(
                        rs.getInt(TransportDAO.CN_TRANSPORT_ID),
                        LocalDateTime.parse(rs.getString(TransportDAO.CN_DATE_TIME), DateTimeFormatter.ISO_LOCAL_DATE_TIME),
                        rs.getString(TransportDAO.CN_TRUCK_LICENSE_NUMBER),
                        rs.getString(TransportDAO.CN_DRIVER_NAME),
                        rs.getString(TransportDAO.CN_SOURCE_ADDRESS),
                        rs.getDouble(TransportDAO.CN_OVERALL_SHIPMENT_WEIGHT)
                );
                transportDAO.persistAfterLoad();
            }
        } catch (SQLException e) {
            System.err.println("Database error fetching transport ID '" + transportId + "': " + e.getMessage());
        }
        return transportDAO;
    }

    public List<TransportDAO> getAllTransports() {
        List<TransportDAO> transportsList = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLE_NAME;
        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                TransportDAO transportDAO = new TransportDAO(
                        rs.getInt(TransportDAO.CN_TRANSPORT_ID),
                        LocalDateTime.parse(rs.getString(TransportDAO.CN_DATE_TIME), DateTimeFormatter.ISO_LOCAL_DATE_TIME),
                        rs.getString(TransportDAO.CN_TRUCK_LICENSE_NUMBER),
                        rs.getString(TransportDAO.CN_DRIVER_NAME),
                        rs.getString(TransportDAO.CN_SOURCE_ADDRESS),
                        rs.getDouble(TransportDAO.CN_OVERALL_SHIPMENT_WEIGHT)
                );
                transportDAO.persistAfterLoad();
                TransportDocumentController tdc = new TransportDocumentController();
                transportDAO.setTransportDocuments(tdc.getDocumentsByTransportId(transportDAO.getTransportId()));
                transportsList.add(transportDAO);
            }
        } catch (SQLException e) {
            System.err.println("Database error fetching all transports: " + e.getMessage());
        }
        return transportsList;
    }

    public List<TransportDAO> getTransportsByDriverName(String driverName) {
        List<TransportDAO> transportsList = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLE_NAME + " WHERE " + TransportDAO.CN_DRIVER_NAME + " = ?";
        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, driverName);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                TransportDAO transportDAO = new TransportDAO(
                        rs.getInt(TransportDAO.CN_TRANSPORT_ID),
                        LocalDateTime.parse(rs.getString(TransportDAO.CN_DATE_TIME), DateTimeFormatter.ISO_LOCAL_DATE_TIME),
                        rs.getString(TransportDAO.CN_TRUCK_LICENSE_NUMBER),
                        rs.getString(TransportDAO.CN_DRIVER_NAME),
                        rs.getString(TransportDAO.CN_SOURCE_ADDRESS),
                        rs.getDouble(TransportDAO.CN_OVERALL_SHIPMENT_WEIGHT)
                );
                transportDAO.persistAfterLoad();
                TransportDocumentController tdc = new TransportDocumentController();
                transportDAO.setTransportDocuments(tdc.getDocumentsByTransportId(transportDAO.getTransportId()));
                transportsList.add(transportDAO);
            }
        } catch (SQLException e) {
            System.err.println("Database error fetching transports for driver '" + driverName + "': " + e.getMessage());
        }
        return transportsList;
    }


    public void updateTransportDetail(String fieldName, int transportId, String newValue) throws Exception {
        List<String> allowedFields = List.of(
                TransportDAO.CN_DATE_TIME,
                TransportDAO.CN_TRUCK_LICENSE_NUMBER,
                TransportDAO.CN_DRIVER_NAME,
                TransportDAO.CN_SOURCE_ADDRESS,
                TransportDAO.CN_OVERALL_SHIPMENT_WEIGHT
        );

        if (!allowedFields.contains(fieldName)) {
            throw new IllegalArgumentException("Attempt to update non-allowed or non-existent field for Transport: " + fieldName);
        }

        String sql = "UPDATE " + TABLE_NAME + " SET " + fieldName + " = ? WHERE " + TransportDAO.CN_TRANSPORT_ID + " = ?";
        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            if (fieldName.equals(TransportDAO.CN_OVERALL_SHIPMENT_WEIGHT)) {
                pstmt.setDouble(1, Double.parseDouble(newValue));
            } else {
                pstmt.setString(1, newValue);
            }
            pstmt.setInt(2, transportId);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                System.err.println("No transport updated for ID '" + transportId + "'. It may not exist.");
            }
        } catch (SQLException e) {
            throw new Exception("Database error updating transport detail for field '" + fieldName + "': " + e.getMessage(), e);
        } catch (NumberFormatException e) {
            throw new Exception("Invalid format for field '" + fieldName + "'. Expected a number for overallShipmentWeight.", e);
        }
    }

    public void deleteTransportCascade(int transportId) throws Exception {
        TransportDocumentController tdc = new TransportDocumentController();
        tdc.deleteDocumentsByTransportIdCascade(transportId);

        String sql = "DELETE FROM " + TABLE_NAME + " WHERE " + TransportDAO.CN_TRANSPORT_ID + " = ?";
        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, transportId);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                System.err.println("Transport with ID '" + transportId + "' not found for deletion.");
            }
        } catch (SQLException e) {
            throw new Exception("Database error deleting transport: " + e.getMessage(), e);
        }
    }

    public void deleteAllData() {
        String sql = "DELETE FROM " + TABLE_NAME;
        try (Connection con = DriverManager.getConnection(this.connectionString);
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.executeUpdate();
            System.out.println("Deleted all rows from table " + TABLE_NAME);
        } catch (SQLException e) {
            System.err.println("Database error while deleting all rows from table '" + TABLE_NAME + "': " + e.getMessage());
        }
    }
}