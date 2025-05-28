package DataAccessLayer.Branch;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class BranchController {
    private final String _connection; // Database connection string
    private static final String TABLE_NAME = "BranchDAO";
    private int rowsEffected = 0;

    public BranchController() {
        String currentDirectory = System.getProperty("user.dir");

        Path dbPath = Paths.get(currentDirectory, "DataAccessLayer", "DataBase.db")
                .normalize()
                .toAbsolutePath();


        this._connection = "jdbc:sqlite:DataBase.db";
    }

    public void addBranch(BranchDAO branch) throws Exception {
        String sql = "INSERT INTO " + TABLE_NAME + " (" +
                BranchDAO.CN_Branch_NAME + ", " +
                BranchDAO.CN_Address_NAME + ") " +
                "VALUES (?, ?)";

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, branch.getName());
            stmt.setString(2, branch.getAddress());
            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected == 0) {
                throw new Exception("The branch was not added.");
            }

        } catch (SQLException e) {
            throw new Exception("Database error: " + e.getMessage(), e);
        }
    }
    public List<BranchDAO> getAllBranches() {
        List<BranchDAO> branches = new ArrayList<>();
        String sql = "SELECT " + BranchDAO.CN_Branch_NAME + ", " + BranchDAO.CN_Address_NAME + " FROM " + TABLE_NAME;

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String name = rs.getString(BranchDAO.CN_Branch_NAME);
                String address = rs.getString(BranchDAO.CN_Address_NAME);
                branches.add(new BranchDAO(name, address));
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
    public void deleteByBranchName(String branchName) {
        String sql = "DELETE FROM " + TABLE_NAME + " WHERE " + BranchDAO.CN_Branch_NAME + " = ?";

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, branchName);
            int rowsAffected = stmt.executeUpdate();
            System.out.println("Deleted " + rowsAffected + " rows from table " + TABLE_NAME + " where " + BranchDAO.CN_Branch_NAME + " = " + branchName);

        } catch (SQLException e) {
            System.err.println("Database error while deleting rows from table '" + TABLE_NAME + "' for branch '" + branchName + "': " + e.getMessage());
        }
    }




}
