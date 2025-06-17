package DataAccessLayer.Role;

import DTO.RoleDTO;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RoleDAL implements  JdbcRole{
    private final String _connection; // Database connection string
    private static final String TABLE_NAME = "RoleDAO";
    private int rowsEffected = 0;
    public RoleDAL() {
        String currentDirectory = System.getProperty("user.dir");

        Path dbPath = Paths.get(currentDirectory, "DataAccessLayer", "DataBase.db")
                .normalize()
                .toAbsolutePath();


        this._connection = "jdbc:sqlite:DataBase.db";
    }
    public void addRole(RoleDTO role) throws Exception {
        String sql = "INSERT INTO " + TABLE_NAME + " (" +
                RoleTableName.CN_ROLE_NAME + ") VALUES (?)";

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, role.role());
            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected == 0) {
                throw new Exception("The role was not added.");
            }

        } catch (SQLException e) {
            throw new Exception("Database error: " + e.getMessage(), e);
        }
    }
    public List<RoleDTO> getAllRoles() throws Exception {
        List<RoleDTO> roles = new ArrayList<>();
        String sql = "SELECT " + RoleTableName.CN_ROLE_NAME + " FROM " + TABLE_NAME;

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String name = rs.getString(RoleTableName.CN_ROLE_NAME);
                roles.add(new RoleDTO(name));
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






}
