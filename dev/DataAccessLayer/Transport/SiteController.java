package DataAccessLayer.Transport;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SiteController {
    private static final String TABLE_NAME = "SiteDAO";
    private final String connectionString;

    public SiteController() {
        this.connectionString = "jdbc:sqlite:DataBase.db";
    }

//    public void createTableIfNotExists() throws SQLException {
//        String sql = "CREATE TABLE IF NOT EXISTS " + TABLE_NAME + " (\n"
//                + SiteDAO.CN_ADDRESS + " TEXT PRIMARY KEY,\n"
//                + SiteDAO.CN_PHONE_NUMBER + " TEXT,\n"
//                + SiteDAO.CN_CONTACT_PERSON + " TEXT\n"
//                + ");";
//        try (Connection conn = DriverManager.getConnection(this.connectionString);
//             Statement stmt = conn.createStatement()) {
//            stmt.execute(sql);
//        }
//    }

    public void addSite(SiteDAO siteDAO) throws Exception {
        String sql = "INSERT INTO " + TABLE_NAME + " (" +
                SiteDAO.CN_ADDRESS + ", " +
                SiteDAO.CN_PHONE_NUMBER + ", " +
                SiteDAO.CN_CONTACT_PERSON + ") VALUES (?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, siteDAO.getAddress());
            pstmt.setString(2, siteDAO.getPhoneNumber());
            pstmt.setString(3, siteDAO.getContactPerson());
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new Exception("The site was not added to the database.");
            }
        } catch (SQLException e) {
            if (e.getErrorCode() == 19) {
                throw new Exception("Site with address '" + siteDAO.getAddress() + "' already exists.", e);
            }
            throw new Exception("Database error adding site: " + e.getMessage(), e);
        }
    }

//    public SiteDAO getSiteByAddress(String address) {
//        String sql = "SELECT * FROM " + TABLE_NAME + " WHERE " + SiteDAO.CN_ADDRESS + " = ?";
//        SiteDAO siteDAO = null;
//        try (Connection conn = DriverManager.getConnection(this.connectionString);
//             PreparedStatement pstmt = conn.prepareStatement(sql)) {
//            pstmt.setString(1, address);
//            ResultSet rs = pstmt.executeQuery();
//            if (rs.next()) {
//                siteDAO = new SiteDAO(
//                        rs.getString(SiteDAO.CN_ADDRESS),
//                        rs.getString(SiteDAO.CN_PHONE_NUMBER),
//                        rs.getString(SiteDAO.CN_CONTACT_PERSON)
//                );
//                siteDAO.persistAfterLoad();
//            }
//        } catch (SQLException e) {
//            System.err.println("Database error fetching site '" + address + "': " + e.getMessage());
//        }
//        return siteDAO;
//    }

    public List<SiteDAO> getAllSites() {
        List<SiteDAO> sitesList = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLE_NAME;
        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                SiteDAO siteDAO = new SiteDAO(
                        rs.getString(SiteDAO.CN_ADDRESS),
                        rs.getString(SiteDAO.CN_PHONE_NUMBER),
                        rs.getString(SiteDAO.CN_CONTACT_PERSON)
                );
                siteDAO.persistAfterLoad();
                sitesList.add(siteDAO);
            }
        } catch (SQLException e) {
            System.err.println("Database error fetching all sites: " + e.getMessage());
        }
        return sitesList;
    }

    public void updateSite(SiteDAO siteDAO) throws Exception {
        String sql = "UPDATE " + TABLE_NAME + " SET " +
                SiteDAO.CN_PHONE_NUMBER + " = ?, " +
                SiteDAO.CN_CONTACT_PERSON + " = ? " +
                "WHERE " + SiteDAO.CN_ADDRESS + " = ?";
        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, siteDAO.getPhoneNumber());
            pstmt.setString(2, siteDAO.getContactPerson());
            pstmt.setString(3, siteDAO.getAddress());
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new Exception("Site with address '" + siteDAO.getAddress() + "' not found for update.");
            }
        } catch (SQLException e) {
            throw new Exception("Database error updating site: " + e.getMessage(), e);
        }
    }

    public void deleteSite(String address) throws Exception {
        String sql = "DELETE FROM " + TABLE_NAME + " WHERE " + SiteDAO.CN_ADDRESS + " = ?";
        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, address);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new Exception("Site with address '" + address + "' not found for deletion.");
            }
        } catch (SQLException e) {
            throw new Exception("Database error deleting site: " + e.getMessage(), e);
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