package DataAccessLayer.Site;

import DTO.SiteDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SiteDAL implements  JdbcSite {
    private static final String TABLE_NAME = "SiteDAO";
    private final String connectionString;

    public SiteDAL() {
        this.connectionString = "jdbc:sqlite:DataBase.db";
    }



    public void addSite(SiteDTO dto) throws Exception {
        String sql = "INSERT INTO " + TABLE_NAME + " (" +
                SiteTableName.CN_ADDRESS + ", " +
                SiteTableName.CN_PHONE_NUMBER + ", " +
                SiteTableName.CN_CONTACT_PERSON + ") VALUES (?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, dto.address());
            pstmt.setString(2, dto.phoneNumber());
            pstmt.setString(3, dto.contactPerson());
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new Exception("The site was not added to the database.");
            }
        } catch (SQLException e) {
            if (e.getErrorCode() == 19) {
                throw new Exception("Site with address '" + dto.address() + "' already exists.", e);
            }
            throw new Exception("Database error adding site: " + e.getMessage(), e);
        }
    }


    public List<SiteDTO> getAllSites() {
        List<SiteDTO> sitesList = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLE_NAME;
        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                SiteDTO siteDAO = new SiteDTO(
                        rs.getString(SiteTableName.CN_ADDRESS),
                        rs.getString(SiteTableName.CN_PHONE_NUMBER),
                        rs.getString(SiteTableName.CN_CONTACT_PERSON)
                );
                sitesList.add(siteDAO);
            }
        } catch (SQLException e) {
            System.err.println("Database error fetching all sites: " + e.getMessage());
        }
        return sitesList;
    }



    public void deleteSite(String address) throws Exception {
        String sql = "DELETE FROM " + TABLE_NAME + " WHERE " + SiteTableName.CN_ADDRESS + " = ?";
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