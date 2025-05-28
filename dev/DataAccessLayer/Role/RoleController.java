package DataAccessLayer.Role;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RoleController {
    private final String _connection; // Database connection string
    private static final String TABLE_NAME = "RoleDAO";
    private int rowsEffected = 0;
    public RoleController() {
        String currentDirectory = System.getProperty("user.dir");

        Path dbPath = Paths.get(currentDirectory, "DataAccessLayer", "DataBase.db")
                .normalize()
                .toAbsolutePath();


        this._connection = "jdbc:sqlite:DataBase.db";
    }
    public void addRole(RoleDAO role) throws Exception {
        String sql = "INSERT INTO " + TABLE_NAME + " (" +
                RoleDAO.CN_ROLE_NAME + ") VALUES (?)";

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, role.getName());
            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected == 0) {
                throw new Exception("The role was not added.");
            }

        } catch (SQLException e) {
            throw new Exception("Database error: " + e.getMessage(), e);
        }
    }
    public List<RoleDAO> getAllRoles() throws Exception {
        List<RoleDAO> roles = new ArrayList<>();
        String sql = "SELECT " + RoleDAO.CN_ROLE_NAME + " FROM " + TABLE_NAME;

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String name = rs.getString(RoleDAO.CN_ROLE_NAME);
                roles.add(new RoleDAO(name));
            }

        } catch (Exception e) {
            throw new Exception("Database error: " + e.getMessage(), e);
        }

        return roles;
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
    public void deleteRoleByName(String roleName) {
        String sql = "DELETE FROM RoleDAO WHERE " + RoleDAO.CN_ROLE_NAME + " = ?";

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, roleName);
            int rowsAffected = stmt.executeUpdate();
            System.out.println("Deleted " + rowsAffected + " role(s) named '" + roleName + "'");

        } catch (SQLException e) {
            System.err.println("Error deleting role '" + roleName + "': " + e.getMessage());
        }
    }





}
