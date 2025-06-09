package DataAccessLayer.WorkerDAOMoudle;

import DTO.LicenceWorkerDTO;
import General.LicenseType;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class WorkerLicenseDAL implements WorkerLicenseJdbc {
    private final String _connection; // Database connection string
    public static final String TABLE_NAME = "LicenseDAO";
    private int rowsEffected = 0;
    public WorkerLicenseDAL() {
        String currentDirectory = System.getProperty("user.dir");

        Path dbPath = Paths.get(currentDirectory, "DataAccessLayer", "DataBase.db")
                .normalize()
                .toAbsolutePath();


        this._connection = "jdbc:sqlite:DataBase.db";
    }
    public void addLicense(LicenceWorkerDTO license) throws Exception {
        String sql = "INSERT INTO " + TABLE_NAME + " (" +
                WorkerLicenseTableName.CN_WORKER_ID + ", " +
                WorkerLicenseTableName.CN_LICENSE_TYPE + ") " +
                "VALUES (?, ?)";

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, license.workerId()); // גישה ישירה - או הוסף getter
            stmt.setInt(2, license.licenseType().ordinal());

            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected == 0) {
                throw new Exception("The license was not added.");
            }

        } catch (SQLException e) {
            throw new Exception("Database error: " + e.getMessage(), e);
        }
    }
    public void deleteLicensesByWorkerId(String workerId) throws Exception {
        String sql = "DELETE FROM " + TABLE_NAME + " WHERE " + WorkerLicenseTableName.CN_WORKER_ID + " = ?";

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, workerId);
            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected == 0) {
                System.out.println("No licenses found for worker ID: " + workerId);
            } else {
                System.out.println("Deleted " + rowsAffected + " license(s) for worker ID: " + workerId);
            }

        } catch (SQLException e) {
            throw new Exception("Database error while deleting licenses: " + e.getMessage(), e);
        }
    }
    public List<LicenceWorkerDTO> getAllLicenses() throws Exception {
        List<LicenceWorkerDTO> licenses = new ArrayList<>();
        String sql = "SELECT " + WorkerLicenseTableName.CN_WORKER_ID + ", " + WorkerLicenseTableName.CN_LICENSE_TYPE + " FROM " + TABLE_NAME;

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String workerId = rs.getString(WorkerLicenseTableName.CN_WORKER_ID);
                int licenseOrdinal = rs.getInt(WorkerLicenseTableName.CN_LICENSE_TYPE);
                LicenseType licenseType = LicenseType.values()[licenseOrdinal];

                LicenceWorkerDTO license = new LicenceWorkerDTO(licenseType, workerId);
                licenses.add(license);
            }

        } catch (SQLException e) {
            throw new Exception("Database error while fetching licenses: " + e.getMessage(), e);
        }

        return licenses;
    }
    public List<LicenceWorkerDTO> getLicensesByWorkerId(String workerId) throws Exception {
        List<LicenceWorkerDTO> licenses = new ArrayList<>();
        String sql = "SELECT " + WorkerLicenseTableName.CN_LICENSE_TYPE + " FROM " + TABLE_NAME +
                " WHERE " + WorkerLicenseTableName.CN_WORKER_ID + " = ?";

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, workerId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    int licenseOrdinal = rs.getInt(WorkerLicenseTableName.CN_LICENSE_TYPE);
                    LicenseType licenseType = LicenseType.values()[licenseOrdinal];
                    licenses.add(new LicenceWorkerDTO(licenseType, workerId));
                }
            }

        } catch (SQLException e) {
            throw new Exception("Database error while fetching licenses for workerId '" + workerId + "': " + e.getMessage(), e);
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
