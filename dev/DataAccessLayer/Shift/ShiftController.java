package DataAccessLayer.Shift;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.Dictionary;
import java.util.List;
import DataAccessLayer.Shift.ShiftDAO;
import DomainLayer.ShiftBL;

public class ShiftController {
    private final String _connection; // Database connection string
    public static final String TABLE_NAME = "ShiftDAO";
    public static final String TABLE_NAME_WORKER_SHIFT = "WorkerShiftDAO";
    public static final String TABLE_NAME_ROLE_SHIFT = "RoleShift";
    public static final String TABLE_NAME_POTENTIAL_WORKERS = "PotentialWorkersDAO";
    private int rowsEffected = 0;
    public ShiftController() {
        String currentDirectory = System.getProperty("user.dir");

        Path dbPath = Paths.get(currentDirectory, "DataAccessLayer", "DataBase.db")
                .normalize()
                .toAbsolutePath();


        this._connection = "jdbc:sqlite:DataBase.db";
    }
    public void AddPotentialWorkers(String workerId,ShiftDAO dao) throws Exception {
        String sql = "INSERT INTO " + TABLE_NAME_POTENTIAL_WORKERS + " (" +
                potentialWorkersDAO.CN_SHIFT_DATE + ", " +
                potentialWorkersDAO.CN_SHIFT_BRANCH + ", " +
                potentialWorkersDAO.CN_WORKER_ID + ", " +
                potentialWorkersDAO.CN_SHIFT_TYPE +
                ") VALUES (?, ?, ?, ?)";

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setLong(1, dao.getShiftDate().getTime());
            stmt.setString(2, dao.getShiftBranch());
            stmt.setString(3, workerId);
            stmt.setInt(4, dao.getWhichShift().ordinal());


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
    public void AddWorkerToShift(String workerId, ShiftDAO dao,String Role) throws Exception {
        String sql = "INSERT INTO " + TABLE_NAME_WORKER_SHIFT + " (" +
                WorkerShiftDAO.CN_ROLE + ", " +
                WorkerShiftDAO.CN_SHIFT_DATE + ", " +
                WorkerShiftDAO.CN_SHIFT_BRANCH + ", " +
                WorkerShiftDAO.CN_WORKER_ID + ", " +
                WorkerShiftDAO.CN_SHIFT_TYPE +
                ") VALUES (?, ?, ?, ?,?)";

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, Role);
            stmt.setLong(2, dao.getShiftDate().getTime());
            stmt.setString(3, dao.getShiftBranch());
            stmt.setString(4, workerId);
            stmt.setInt(5, dao.getWhichShift().ordinal());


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
    public void AddRoleToShift(ShiftDAO dao, String role,int howMuch) throws Exception {
        String sql = "INSERT INTO " + TABLE_NAME_ROLE_SHIFT + " (" +
                RoleShiftDAO.CN_ROLE + ", " +
                RoleShiftDAO.CN_SHIFT_DATE + ", " +
                RoleShiftDAO.CN_SHIFT_BRANCH + ", " +
                RoleShiftDAO.CN_HOW_MUCH + ", " +
                RoleShiftDAO.CN_SHIFT_TYPE +
                ") VALUES (?, ?, ?, ?,?)";

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, role);
            stmt.setLong(2, dao.getShiftDate().getTime());
            stmt.setString(3, dao.getShiftBranch());
            stmt.setInt(4, howMuch);
            stmt.setInt(5, dao.getWhichShift().ordinal());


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
    public void AddShift(ShiftDAO dao) throws Exception {
        String sql = "INSERT INTO " + TABLE_NAME + " (" +
                ShiftDAO.CN_SHIFT_TYPE + ", " +
                ShiftDAO.CN_SHIFT_DATE + ", " +
                ShiftDAO.CN_HOW_MUCH_TIME_THE_SHIFT + ", " +
                ShiftDAO.CN_SHIFT_BRANCH +
                ") VALUES (?, ?, ?, ?)";

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, dao.getWhichShift().ordinal());
            stmt.setLong(2, dao.getShiftDate().getTime());
            stmt.setDouble(3, dao.getHowMuchTimeTheShift());
            stmt.setString(4, dao.getShiftBranch());

            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected == 0) {
                throw new Exception("The shift was not added.");
            }

        } catch (SQLException e) {
            throw new Exception("Database error: " + e.getMessage(), e);
        }
    }
    public void deleteRolePotentioalShift(ShiftDAO dao,String whichtable) throws Exception {
        String sql = "DELETE FROM " + whichtable +
                " WHERE " + potentialWorkersDAO.CN_SHIFT_DATE + " = ?" +
                " AND " + potentialWorkersDAO.CN_SHIFT_BRANCH + " = ?" +
                " AND " + potentialWorkersDAO.CN_SHIFT_TYPE + " = ?";

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setLong(1, dao.getShiftDate().getTime());
            stmt.setString(2, dao.getShiftBranch());
            stmt.setInt(3, dao.getWhichShift().ordinal());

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
    public void deleteWorkerFromShift(ShiftDAO dao,String workerId) throws Exception {
        String sql = "DELETE FROM " + TABLE_NAME_WORKER_SHIFT +
                " WHERE " + WorkerShiftDAO.CN_SHIFT_DATE + " = ?" +
                " AND " + WorkerShiftDAO.CN_SHIFT_BRANCH + " = ?" +
                " AND " + WorkerShiftDAO.CN_SHIFT_TYPE + " = ?" +
                " AND " + WorkerShiftDAO.CN_WORKER_ID + " = ?";

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setLong(1, dao.getShiftDate().getTime());
            stmt.setString(2, dao.getShiftBranch());
            stmt.setInt(3, dao.getWhichShift().ordinal());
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

    public List<ShiftDAO> getAllShifts() {
        List<ShiftDAO> shifts = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLE_NAME;

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Date shiftDate = new Date(Long.parseLong(rs.getString(ShiftDAO.CN_SHIFT_DATE)));
                String shiftBranch = rs.getString(ShiftDAO.CN_SHIFT_BRANCH);
                ShiftBL.shiftType whichShift = ShiftBL.shiftType.values()[rs.getInt(ShiftDAO.CN_SHIFT_TYPE)];
                double howMuchTime = rs.getDouble(ShiftDAO.CN_HOW_MUCH_TIME_THE_SHIFT);
                shifts.add(new ShiftDAO(shiftDate, shiftBranch, whichShift, howMuchTime));
            }
        } catch (SQLException e) {
            System.err.println("Database error while fetching all shifts: " + e.getMessage());
        }
        return shifts;
    }
    public List<WorkerShiftDAO> getAllWorkerShifts() {
        List<WorkerShiftDAO> workerShifts = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLE_NAME_WORKER_SHIFT;

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String workerId = rs.getString(WorkerShiftDAO.CN_WORKER_ID);
                Date shiftDate = new Date(Long.parseLong(rs.getString(WorkerShiftDAO.CN_SHIFT_DATE)));
                String shiftBranch = rs.getString(WorkerShiftDAO.CN_SHIFT_BRANCH);
                ShiftBL.shiftType whichShift = ShiftBL.shiftType.values()[rs.getInt(WorkerShiftDAO.CN_SHIFT_TYPE)];
                String role = rs.getString(WorkerShiftDAO.CN_ROLE);

                workerShifts.add(new WorkerShiftDAO(workerId, shiftDate, shiftBranch, whichShift, role));
            }
        } catch (SQLException e) {
            System.err.println("Database error while fetching all worker shifts: " + e.getMessage());
        }
        return workerShifts;
    }
    public List<potentialWorkersDAO> getAllPotentialWorkers() {
        List<potentialWorkersDAO> potentialWorkers = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLE_NAME_POTENTIAL_WORKERS;

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String workerId = rs.getString(potentialWorkersDAO.CN_WORKER_ID);
                Date shiftDate = new Date(Long.parseLong(rs.getString(potentialWorkersDAO.CN_SHIFT_DATE)));
                String shiftBranch = rs.getString(potentialWorkersDAO.CN_SHIFT_BRANCH);
                ShiftBL.shiftType whichShift = ShiftBL.shiftType.values()[rs.getInt(potentialWorkersDAO.CN_SHIFT_TYPE)];

                potentialWorkers.add(new potentialWorkersDAO(workerId, shiftDate, shiftBranch, whichShift));
            }
        } catch (SQLException e) {
            System.err.println("Database error while fetching all potential workers: " + e.getMessage());
        }
        return potentialWorkers;
    }

    public List<RoleShiftDAO> getAllRoleShifts() {
        List<RoleShiftDAO> roleShifts = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLE_NAME_ROLE_SHIFT;

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String role = rs.getString(RoleShiftDAO.CN_ROLE);
                Date shiftDate = new Date(Long.parseLong(rs.getString(RoleShiftDAO.CN_SHIFT_DATE)));
                String shiftBranch = rs.getString(RoleShiftDAO.CN_SHIFT_BRANCH);
                ShiftBL.shiftType whichShift = ShiftBL.shiftType.values()[rs.getInt(RoleShiftDAO.CN_SHIFT_TYPE)];
                Integer howMuch = rs.getInt(RoleShiftDAO.CN_HOW_MUCH);

                roleShifts.add(new RoleShiftDAO(role, shiftDate, shiftBranch, whichShift,howMuch));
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

    public void deleteShiftFromTable(String tableName, ShiftDAO dao) throws Exception {
        // הגנה בסיסית מפני SQL Injection: רק אם השם חוקי (אותיות בלבד)
        if (!tableName.matches("^[a-zA-Z_][a-zA-Z0-9_]*$")) {
            throw new IllegalArgumentException("Invalid table name: " + tableName);
        }

        String sql = "DELETE FROM " + tableName + " WHERE " +
                ShiftDAO.CN_SHIFT_DATE + " = ? AND " +
                ShiftDAO.CN_SHIFT_BRANCH + " = ? AND " +
                ShiftDAO.CN_SHIFT_TYPE + " = ?";

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setLong(1, dao.getShiftDate().getTime());
            stmt.setString(2, dao.getShiftBranch());
            stmt.setInt(3, dao.getWhichShift().ordinal());

            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected == 0) {
                throw new Exception("No rows deleted from " + tableName + ". Check if the shift exists.");
            }

        } catch (SQLException e) {
            throw new Exception("Database error while deleting from " + tableName + ": " + e.getMessage(), e);
        }
    }










}
