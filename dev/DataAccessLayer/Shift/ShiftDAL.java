package DataAccessLayer.Shift;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import DTO.ShiftDTO;
import DTO.ShiftRoleDTO;
import DTO.ShiftWorkerDTO;
import DTO.potentialWorkersDTO;
import DomainLayer.Shift.ShiftBL;

public class ShiftDAL implements JdbcShift{
    private final String _connection; // Database connection string
    public static final String TABLE_NAME = "ShiftDAO";
    public static final String TABLE_NAME_WORKER_SHIFT = "WorkerShiftDAO";
    public static final String TABLE_NAME_ROLE_SHIFT = "RoleShift";
    public static final String TABLE_NAME_POTENTIAL_WORKERS = "PotentialWorkersDAO";
    private int rowsEffected = 0;
    public ShiftDAL() {
        String currentDirectory = System.getProperty("user.dir");

        Path dbPath = Paths.get(currentDirectory, "DataAccessLayer", "DataBase.db")
                .normalize()
                .toAbsolutePath();


        this._connection = "jdbc:sqlite:DataBase.db";
    }
    public void AddPotentialWorkers(String workerId, ShiftDTO dto) throws Exception {
        String sql = "INSERT INTO " + TABLE_NAME_POTENTIAL_WORKERS + " (" +
                ShiftTableName.CN_SHIFT_DATE + ", " +
                ShiftTableName.CN_SHIFT_BRANCH + ", " +
                ShiftTableName.CN_WORKER_ID + ", " +
                ShiftTableName.CN_SHIFT_TYPE +
                ") VALUES (?, ?, ?, ?)";

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setLong(1, dto.ShiftDate().getTime());
            stmt.setString(2, dto.ShiftBranch());
            stmt.setString(3, workerId);
            stmt.setInt(4, dto.whichShift().ordinal());


            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected == 0) {
                throw new Exception("The shift was not added.");
            }

        } catch (SQLException e) {
            throw new Exception("Database error: " + e.getMessage(), e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
    public void AddWorkerToShift(String workerId, ShiftDTO dto,String Role) throws Exception {
        String sql = "INSERT INTO " + TABLE_NAME_WORKER_SHIFT + " (" +
                ShiftTableName.CN_ROLE + ", " +
                ShiftTableName.CN_SHIFT_DATE + ", " +
                ShiftTableName.CN_SHIFT_BRANCH + ", " +
                ShiftTableName.CN_WORKER_ID + ", " +
                ShiftTableName.CN_SHIFT_TYPE +
                ") VALUES (?, ?, ?, ?,?)";

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, Role);
            stmt.setLong(2, dto.ShiftDate().getTime());
            stmt.setString(3, dto.ShiftBranch());
            stmt.setString(4, workerId);
            stmt.setInt(5, dto.whichShift().ordinal());


            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected == 0) {
                throw new Exception("The shift was not added.");
            }

        } catch (SQLException e) {
            throw new Exception("Database error: " + e.getMessage(), e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
    public void AddRoleToShift(ShiftDTO dto, String role,int howMuch) throws Exception {
        String sql = "INSERT INTO " + TABLE_NAME_ROLE_SHIFT + " (" +
                ShiftTableName.CN_ROLE + ", " +
                ShiftTableName.CN_SHIFT_DATE + ", " +
                ShiftTableName.CN_SHIFT_BRANCH + ", " +
                ShiftTableName.CN_HOW_MUCH + ", " +
                ShiftTableName.CN_SHIFT_TYPE +
                ") VALUES (?, ?, ?, ?,?)";

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, role);
            stmt.setLong(2, dto.ShiftDate().getTime());
            stmt.setString(3, dto.ShiftBranch());
            stmt.setInt(4, howMuch);
            stmt.setInt(5, dto.whichShift().ordinal());


            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected == 0) {
                throw new Exception("The shift was not added.");
            }

        } catch (SQLException e) {
            throw new Exception("Database error: " + e.getMessage(), e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
    public void AddShift(ShiftDTO dto) throws Exception {
        String sql = "INSERT INTO " + TABLE_NAME + " (" +
                ShiftTableName.CN_SHIFT_TYPE + ", " +
                ShiftTableName.CN_SHIFT_DATE + ", " +
                ShiftTableName.CN_HOW_MUCH_TIME_THE_SHIFT + ", " +
                ShiftTableName.CN_SHIFT_BRANCH +
                ") VALUES (?, ?, ?, ?)";

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, dto.whichShift().ordinal());
            stmt.setLong(2, dto.ShiftDate().getTime());
            stmt.setDouble(3, dto.HowMuchTimeTheShift());
            stmt.setString(4, dto.ShiftBranch());

            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected == 0) {
                throw new Exception("The shift was not added.");
            }

        } catch (SQLException e) {
            throw new Exception("Database error: " + e.getMessage(), e);
        }
    }

    public void deleteWorkerFromShift(ShiftDTO dto,String workerId) throws Exception {
        String sql = "DELETE FROM " + TABLE_NAME_WORKER_SHIFT +
                " WHERE " + ShiftTableName.CN_SHIFT_DATE + " = ?" +
                " AND " + ShiftTableName.CN_SHIFT_BRANCH + " = ?" +
                " AND " + ShiftTableName.CN_SHIFT_TYPE + " = ?" +
                " AND " + ShiftTableName.CN_WORKER_ID + " = ?";

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setLong(1, dto.ShiftDate().getTime());
            stmt.setString(2, dto.ShiftBranch());
            stmt.setInt(3, dto.whichShift().ordinal());
            stmt.setString(4, workerId);

            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected == 0) {
                System.out.println("No shifts found to delete.");
            } else {
                System.out.println("Deleted " + rowsAffected + " shift(s).");
            }

        } catch (SQLException e) {
            System.err.println("Database error while deleting shift: " + e.getMessage());
        }
    }

    public List<ShiftDTO> getAllShifts() {
        List<ShiftDTO> shifts = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLE_NAME;

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Date shiftDate = new Date(Long.parseLong(rs.getString(ShiftTableName.CN_SHIFT_DATE)));
                String shiftBranch = rs.getString(ShiftTableName.CN_SHIFT_BRANCH);
                ShiftBL.shiftType whichShift = ShiftBL.shiftType.values()[rs.getInt(ShiftTableName.CN_SHIFT_TYPE)];
                double howMuchTime = rs.getDouble(ShiftTableName.CN_HOW_MUCH_TIME_THE_SHIFT);
                shifts.add(new ShiftDTO(shiftDate, shiftBranch, whichShift, howMuchTime));
            }
        } catch (SQLException e) {
            System.err.println("Database error while fetching all shifts: " + e.getMessage());
        }
        return shifts;
    }

    public List<ShiftWorkerDTO> getAllWorkerShifts() {
        List<ShiftWorkerDTO> workerShifts = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLE_NAME_WORKER_SHIFT;

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String workerId = rs.getString(ShiftTableName.CN_WORKER_ID);
                Date shiftDate = new Date(Long.parseLong(rs.getString(ShiftTableName.CN_SHIFT_DATE)));
                String shiftBranch = rs.getString(ShiftTableName.CN_SHIFT_BRANCH);
                ShiftBL.shiftType whichShift = ShiftBL.shiftType.values()[rs.getInt(ShiftTableName.CN_SHIFT_TYPE)];
                String role = rs.getString(ShiftTableName.CN_ROLE);

                workerShifts.add(new ShiftWorkerDTO(workerId, shiftDate, shiftBranch, role,whichShift));
            }
        } catch (SQLException e) {
            System.err.println("Database error while fetching all worker shifts: " + e.getMessage());
        }
        return workerShifts;
    }
    public List<potentialWorkersDTO> getAllPotentialWorkers() {
        List<potentialWorkersDTO> potentialWorkers = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLE_NAME_POTENTIAL_WORKERS;

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String workerId = rs.getString(ShiftTableName.CN_WORKER_ID);
                Date shiftDate = new Date(Long.parseLong(rs.getString(ShiftTableName.CN_SHIFT_DATE)));
                String shiftBranch = rs.getString(ShiftTableName.CN_SHIFT_BRANCH);
                ShiftBL.shiftType whichShift = ShiftBL.shiftType.values()[rs.getInt(ShiftTableName.CN_SHIFT_TYPE)];

                potentialWorkers.add(new potentialWorkersDTO(workerId, shiftDate, shiftBranch, whichShift));
            }
        } catch (SQLException e) {
            System.err.println("Database error while fetching all potential workers: " + e.getMessage());
        }
        return potentialWorkers;
    }

    public List<ShiftRoleDTO> getAllRoleShifts() {
        List<ShiftRoleDTO> roleShifts = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLE_NAME_ROLE_SHIFT;

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String role = rs.getString(ShiftTableName.CN_ROLE);
                Date shiftDate = new Date(Long.parseLong(rs.getString(ShiftTableName.CN_SHIFT_DATE)));
                String shiftBranch = rs.getString(ShiftTableName.CN_SHIFT_BRANCH);
                ShiftBL.shiftType whichShift = ShiftBL.shiftType.values()[rs.getInt(ShiftTableName.CN_SHIFT_TYPE)];
                Integer howMuch = rs.getInt(ShiftTableName.CN_HOW_MUCH);

                roleShifts.add(new ShiftRoleDTO(role, shiftDate, shiftBranch, whichShift,howMuch));
            }
        } catch (SQLException e) {
            System.err.println("Database error while fetching all role shifts: " + e.getMessage());
        }
        return roleShifts;
    }


    public  void deleteAllFromTable(String name) {
        String sql = "DELETE FROM " + name;

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            int rowsAffected = stmt.executeUpdate();
            System.out.println("Deleted " + rowsAffected + " rows from table " + name);

        } catch (SQLException e) {
            System.err.println("Database error while deleting all rows from table '" + name + "': " + e.getMessage());
        }
    }

    public void deleteShiftFromTable(String tableName, ShiftDTO dto) throws Exception {
        // הגנה בסיסית מפני SQL Injection: רק אם השם חוקי (אותיות בלבד)
        if (!tableName.matches("^[a-zA-Z_][a-zA-Z0-9_]*$")) {
            throw new IllegalArgumentException("Invalid table name: " + tableName);
        }

        String sql = "DELETE FROM " + tableName + " WHERE " +
                ShiftTableName.CN_SHIFT_DATE + " = ? AND " +
                ShiftTableName.CN_SHIFT_BRANCH + " = ? AND " +
                ShiftTableName.CN_SHIFT_TYPE + " = ?";

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setLong(1, dto.ShiftDate().getTime());
            stmt.setString(2, dto.ShiftBranch());
            stmt.setInt(3, dto.whichShift().ordinal());

            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected == 0) {
                throw new Exception("No rows deleted from " + tableName + ". Check if the shift exists.");
            }

        } catch (SQLException e) {
            throw new Exception("Database error while deleting from " + tableName + ": " + e.getMessage(), e);
        }
    }










}
