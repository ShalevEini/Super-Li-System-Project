package DataAccessLayer.Truck;

import DTO.TruckDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TruckDAL implements TruckJdbc {
    private static final String TABLE_NAME = "TruckDAO";
    private final String connectionString;

    public TruckDAL() {
        this.connectionString = "jdbc:sqlite:DataBase.db";
    }



    public void addTruckBasic(TruckDTO dto) throws Exception {
        String sql = "INSERT INTO " + TABLE_NAME + " (" +
                TruckTableName.CN_LICENSE_NUMBER + ", " +
                TruckTableName.CN_MODEL + ", " +
                TruckTableName.CN_TRUCK_WEIGHT + ", " +
                TruckTableName.CN_MAX_WEIGHT + ") VALUES (?, ?, ?,?)";

        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, dto.licenseNumber());
            pstmt.setString(2, dto.model());
            pstmt.setDouble(3, dto.truckWeight());
            pstmt.setDouble(4, dto.maxWeight());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new Exception("The truck was not added to the database.");
            }

        } catch (SQLException e) {
            if (e.getErrorCode() == 19) { // PRIMARY KEY violation
                throw new Exception("Truck with license number '" + dto.licenseNumber() + "' already exists.", e);
            }
            throw new Exception("Database error adding truck: " + e.getMessage(), e);
        }
    }




    public List<TruckDTO> getAllTrucks() {
        List<TruckDTO> trucksList = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLE_NAME;

        try (Connection conn = DriverManager.getConnection(this.connectionString);
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                TruckDTO truckDAO = new TruckDTO(
                        rs.getString(TruckTableName.CN_LICENSE_NUMBER),
                        rs.getString(TruckTableName.CN_MODEL),
                        rs.getDouble(TruckTableName.CN_MAX_WEIGHT),
                        rs.getDouble(TruckTableName.CN_TRUCK_WEIGHT)
                );
                trucksList.add(truckDAO);
            }

        } catch (SQLException e) {
            System.err.println("Database error fetching all trucks: " + e.getMessage());
        }

        return trucksList;
    }




    public void deleteTruck(String licenseNumber) throws Exception {
        String sql = "DELETE FROM " + TABLE_NAME + " WHERE " + TruckTableName.CN_LICENSE_NUMBER + " = ?";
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