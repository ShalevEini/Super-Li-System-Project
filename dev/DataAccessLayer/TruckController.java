package DataAccessLayer;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TruckController {
    private static final String TABLE_NAME = "TruckDAO";
    private final String connectionString;

    public TruckController() {
        this.connectionString = "jdbc:sqlite:DataBase.db";
    }

    public void createTableIfNotExists() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS " + TABLE_NAME + " (\n"
                + TruckDAO.CN_LICENSE_NUMBER + " TEXT PRIMARY KEY,\n"
                + TruckDAO.CN_MODEL + " TEXT NOT NULL,\n"
                + TruckDAO.CN_MAX_WEIGHT + " REAL NOT NULL,\n"
                + TruckDAO.CN_LICENSES_REQUIRED + " TEXT\n"
                + ");";
        try (Connection conn = DriverManager.getConnection(this.connectionString);
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        }
    }

    public void addTruck(TruckDAO truckDAO) throws Exception {
        String sql = "INSERT INTO " + TABLE_NAME + " (" +
                TruckDAO.CN_LICENSE_NUMBER + ", " +
                TruckDAO.CN_MODEL + ", " +
                TruckDAO.CN_MAX_WEIGHT + ", " +
                TruckDAO.CN_LICENSES_REQUIRED + ") VALUES (?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, truckDAO.getLicenseNumber());
            pstmt.setString(2, truckDAO.getModel());
            pstmt.setDouble(3, truckDAO.getMaxWeight());
            pstmt.setString(4, truckDAO.getLicensesRequiredAsString());
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new Exception("The truck was not added to the database.");
            }
        } catch (SQLException e) {
            if (e.getErrorCode() == 19 ) {
                throw new Exception("Truck with license number '" + truckDAO.getLicenseNumber() + "' already exists.", e);
            }
            throw new Exception("Database error adding truck: " + e.getMessage(), e);
        }
    }

    public TruckDAO getTruckByLicenseNumber(String licenseNumber) {
        String sql = "SELECT * FROM " + TABLE_NAME + " WHERE " + TruckDAO.CN_LICENSE_NUMBER + " = ?";
        TruckDAO truckDAO = null;
        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, licenseNumber);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                truckDAO = new TruckDAO(
                        rs.getString(TruckDAO.CN_LICENSE_NUMBER),
                        rs.getString(TruckDAO.CN_MODEL),
                        rs.getDouble(TruckDAO.CN_MAX_WEIGHT),
                        rs.getString(TruckDAO.CN_LICENSES_REQUIRED)
                );
                truckDAO.persistAfterLoad();
            }
        } catch (SQLException e) {
            System.err.println("Database error fetching truck '" + licenseNumber + "': " + e.getMessage());
        }
        return truckDAO;
    }

    public List<TruckDAO> getAllTrucks() {
        List<TruckDAO> trucksList = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLE_NAME;
        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                TruckDAO truckDAO = new TruckDAO(
                        rs.getString(TruckDAO.CN_LICENSE_NUMBER),
                        rs.getString(TruckDAO.CN_MODEL),
                        rs.getDouble(TruckDAO.CN_MAX_WEIGHT),
                        rs.getString(TruckDAO.CN_LICENSES_REQUIRED)
                );
                truckDAO.persistAfterLoad();
                trucksList.add(truckDAO);
            }
        } catch (SQLException e) {
            System.err.println("Database error fetching all trucks: " + e.getMessage());
        }
        return trucksList;
    }

    public void updateTruck(TruckDAO truckDAO) throws Exception {
        String sql = "UPDATE " + TABLE_NAME + " SET " +
                TruckDAO.CN_MODEL + " = ?, " +
                TruckDAO.CN_MAX_WEIGHT + " = ?, " +
                TruckDAO.CN_LICENSES_REQUIRED + " = ? " +
                "WHERE " + TruckDAO.CN_LICENSE_NUMBER + " = ?";
        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, truckDAO.getModel());
            pstmt.setDouble(2, truckDAO.getMaxWeight());
            pstmt.setString(3, truckDAO.getLicensesRequiredAsString());
            pstmt.setString(4, truckDAO.getLicenseNumber());
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new Exception("Truck with license number '" + truckDAO.getLicenseNumber() + "' not found for update.");
            }
        } catch (SQLException e) {
            throw new Exception("Database error updating truck: " + e.getMessage(), e);
        }
    }

    public void deleteTruck(String licenseNumber) throws Exception {
        String sql = "DELETE FROM " + TABLE_NAME + " WHERE " + TruckDAO.CN_LICENSE_NUMBER + " = ?";
        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, licenseNumber);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new Exception("Truck with license number '" + licenseNumber + "' not found for deletion.");
            }
        } catch (SQLException e) {
            throw new Exception("Database error deleting truck: " + e.getMessage(), e);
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