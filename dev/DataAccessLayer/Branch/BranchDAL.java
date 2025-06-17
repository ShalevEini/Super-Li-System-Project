package DataAccessLayer.Branch;

import DTO.BranchDTO;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class BranchDAL implements JdbcBranch{
    private final String _connection; // Database connection string
    private static final String TABLE_NAME = "BranchDAO";
    private int rowsEffected = 0;

    public BranchDAL() {
        String currentDirectory = System.getProperty("user.dir");

        Path dbPath = Paths.get(currentDirectory, "DataAccessLayer", "DataBase.db")
                .normalize()
                .toAbsolutePath();


        this._connection = "jdbc:sqlite:DataBase.db";
    }


    public void addBranch(BranchDTO branch) throws Exception {
        String sql = "INSERT INTO " + TABLE_NAME + " (" +
                BranchTableName.CN_Branch_NAME + ", " +
                BranchTableName.CN_Address_NAME + ") " +
                "VALUES (?, ?)";

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, branch.name());
            stmt.setString(2, branch.address());
            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected == 0) {
                throw new Exception("The branch was not added.");
            }

        } catch (SQLException e) {
            throw new Exception("Database error: " + e.getMessage(), e);
        }
    }

    public List<BranchDTO> getAllBranches() {
        List<BranchDTO> branches = new ArrayList<>();
        String sql = "SELECT " + BranchTableName.CN_Branch_NAME + ", " + BranchTableName.CN_Address_NAME + " FROM " + TABLE_NAME;

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String name = rs.getString(BranchTableName.CN_Branch_NAME);
                String address = rs.getString(BranchTableName.CN_Address_NAME);
                branches.add(new BranchDTO(name, address));
            }

        } catch (SQLException e) {
            System.err.println("Database error while fetching branches: " + e.getMessage());
        }

        return branches;
    }
    public void deleteAllFromTable() {
        String sql = "DELETE FROM " + TABLE_NAME;

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            int rowsAffected = stmt.executeUpdate();
            System.out.println("Deleted " + rowsAffected + " rows from table " + TABLE_NAME);

        } catch (SQLException e) {
            System.err.println("Database error while deleting all rows from table '" + TABLE_NAME + "': " + e.getMessage());
        }
    }





}
