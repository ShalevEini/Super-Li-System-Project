package DataAccessLayer.Transport;

import General.LicenseType;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LicenseTruckController {
    private final String _connection; // Database connection string
    public static final String TABLE_NAME = "LicenseTruckDAO";
    private int rowsEffected = 0;
    public LicenseTruckController() {
        String currentDirectory = System.getProperty("user.dir");

        Path dbPath = Paths.get(currentDirectory, "DataAccessLayer", "DataBase.db")
                .normalize()
                .toAbsolutePath();


        this._connection = "jdbc:sqlite:DataBase.db";
    }
    public void addLicense(LicenseType type,String truck) throws Exception {
        String sql = "INSERT INTO " + TABLE_NAME + " (" +
                LicenseTruckDAO.CN_TRUCK + ", " +
                LicenseTruckDAO.CN_LICENSE_TYPE + ") " +
                "VALUES (?, ?)";

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, truck); // גישה ישירה - או הוסף getter
            stmt.setInt(2, type.ordinal());

            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected == 0) {
                throw new Exception("The license was not added.");
            }

        } catch (SQLException e) {
            throw new Exception("Database error: " + e.getMessage(), e);
        }
    }
    public void deleteLicensesByTruck(String truck) throws Exception {
        String sql = "DELETE FROM " + TABLE_NAME + " WHERE " + LicenseTruckDAO.CN_TRUCK + " = ?";

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, truck);
            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected == 0) {
                System.out.println("No licenses found for truck ID: " + truck);
            } else {
                System.out.println("Deleted " + rowsAffected + " license(s) for truck ID: " + truck);
            }

        } catch (SQLException e) {
            throw new Exception("Database error while deleting licenses: " + e.getMessage(), e);
        }
    }
    public List<LicenseTruckDAO> getLicensesByTruck(String truck) throws Exception {
        List<LicenseTruckDAO> licenses = new ArrayList<>();
        String sql = "SELECT " + LicenseTruckDAO.CN_LICENSE_TYPE +
                " FROM " + TABLE_NAME +
                " WHERE " + LicenseTruckDAO.CN_TRUCK + " = ?";

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, truck);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    int licenseOrdinal = rs.getInt(LicenseTruckDAO.CN_LICENSE_TYPE);
                    LicenseType licenseType = LicenseType.values()[licenseOrdinal];
                    licenses.add(new LicenseTruckDAO(licenseType, truck));
                }
            }

        } catch (SQLException e) {
            throw new Exception("Database error while fetching licenses for truck '" + truck + "': " + e.getMessage(), e);
        }

        return licenses;
    }
    public void deleteAllLicenses() throws Exception {
        String sql = "DELETE FROM " + TABLE_NAME;

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            int rowsAffected = stmt.executeUpdate();

            System.out.println("Deleted " + rowsAffected + " license(s) from the table.");

        } catch (SQLException e) {
            throw new Exception("Database error while deleting all licenses: " + e.getMessage(), e);
        }
    }
}
