package DataAccessLayer;

import DomainLayer.Authority;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class WorkerController {
    private final String _connection; // Database connection string
    public static final String TABLE_NAME = "WorkerDAO";
    public static final String TABLE_NAME_ROLEWORKER = "RoleWorkerDAO";

    private int rowsEffected = 0;
    public WorkerController() {
        String currentDirectory = System.getProperty("user.dir");

        Path dbPath = Paths.get(currentDirectory, "DataAccessLayer", "DataBase.db")
                .normalize()
                .toAbsolutePath();


        this._connection = "jdbc:sqlite:DataBase.db";
    }
    public void addWorker(WorkerDAO workerDAO) throws Exception {
        String sql = "INSERT INTO " + TABLE_NAME + " (" +
                WorkerDAO.CN_ID + ", " +
                WorkerDAO.CN_NAME + ", " +
                WorkerDAO.CN_BRANCH_NAME + ", " +
                WorkerDAO.CN_BANK_NAME + ", " +
                WorkerDAO.CN_BANK_BRANCH + ", " +
                WorkerDAO.CN_BANK_NUMBER + ", " +
                WorkerDAO.CN_SALARY + ", " +
                WorkerDAO.CN_TERMS_OF_EMPLOYMENT + ", " +
                WorkerDAO.CN_DEAL_START_DATE + ", " +
                WorkerDAO.CN_IS_FIRE + ", " +
                WorkerDAO.CN_PASSWORD +
                ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, workerDAO.getId());
            stmt.setString(2, workerDAO.getName());
            stmt.setString(3, workerDAO.getBranchName());
            stmt.setString(4, workerDAO.getBankName());
            stmt.setString(5, workerDAO.getBankBranch());
            stmt.setString(6, workerDAO.getBankNumber());
            stmt.setDouble(7, workerDAO.getSalary());
            stmt.setString(8, workerDAO.getTermsOfEmployment());
            stmt.setLong(9, workerDAO.getDealStartDate().getTime()); // או setDate אם אתה מעדיף
            stmt.setBoolean(10, workerDAO.isFire());
            stmt.setString(11, workerDAO.getPassword());
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new Exception("The worker was not added.");
            }

        } catch (SQLException e) {
            throw new Exception("Database error: " + e.getMessage(), e);
        }
    }


    public void addWorkerRole(String workerId, String role) throws Exception {
        String sql = "INSERT INTO " + TABLE_NAME_ROLEWORKER+ " (" +
                WorkerRoleDAO.CN_WORKER_ID + ", " +
                WorkerRoleDAO.CN_ROLE_NAME + ") VALUES (?, ?)"; // Removed the extra comma

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            // Set parameters for the prepared statement
            stmt.setString(1, workerId);
            stmt.setString(2, role);

            // Execute the insert and check for errors
            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected == 0) {
                throw new Exception("The worker role was not added.");
            }

        } catch (SQLException e) {
            throw new Exception("Database error: " + e.getMessage(), e);
        }
    }

    public List<WorkerDAO> getAllWorkers() {
        List<WorkerDAO> workers = new ArrayList<>();
        String sql = "SELECT * FROM WorkerDAO"; // נניח ששם הטבלה הוא Worker

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String id = rs.getString(WorkerDAO.CN_ID);
                String name = rs.getString(WorkerDAO.CN_NAME);
                String bankName = rs.getString(WorkerDAO.CN_BANK_NAME);
                String bankBranch = rs.getString(WorkerDAO.CN_BANK_BRANCH);
                String bankNumber = rs.getString(WorkerDAO.CN_BANK_NUMBER);
                double salary = rs.getDouble(WorkerDAO.CN_SALARY);
                String termsOfEmployment = rs.getString(WorkerDAO.CN_TERMS_OF_EMPLOYMENT);
                Date dealStartDate = new Date(rs.getLong(WorkerDAO.CN_DEAL_START_DATE));
                boolean isFire = rs.getBoolean(WorkerDAO.CN_IS_FIRE);
                String password = rs.getString(WorkerDAO.CN_PASSWORD);
                String branchName = rs.getString(WorkerDAO.CN_BRANCH_NAME);

                WorkerDAO worker = new WorkerDAO(id, name, bankName, bankBranch, bankNumber,
                        salary, termsOfEmployment, dealStartDate, password, branchName,isFire);
                workers.add(worker);
            }

        } catch (SQLException e) {
            System.err.println("Database error while fetching workers: " + e.getMessage());
        }

        return workers;
    }

    public List<WorkerRoleDAO> getAllTheWorkerRoles(String id) {
        List<WorkerRoleDAO> workerRoles = new ArrayList<>();
        String sql = "SELECT " + WorkerRoleDAO.CN_ROLE_NAME +
                " FROM " + TABLE_NAME_ROLEWORKER +
                " WHERE " + WorkerRoleDAO.CN_WORKER_ID + " = ?";
        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, id);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                String roleName = rs.getString(WorkerRoleDAO.CN_ROLE_NAME);
                workerRoles.add(new WorkerRoleDAO(id, roleName));
            }
        } catch (SQLException e) {
            System.err.println("Database error while fetching roles for worker '" + id + "': " + e.getMessage());
        }
        return workerRoles;
    }

    public void updateWorkerDetail(String whichfield, String id, String newValue) {
        List<String> allowedFields = List.of(
                WorkerDAO.CN_NAME,
                WorkerDAO.CN_BANK_NAME,
                WorkerDAO.CN_BANK_BRANCH,
                WorkerDAO.CN_BANK_NUMBER,
                WorkerDAO.CN_SALARY,
                WorkerDAO.CN_TERMS_OF_EMPLOYMENT,
                WorkerDAO.CN_PASSWORD,
                WorkerDAO.CN_BRANCH_NAME,
                WorkerDAO.CN_AUTHORITY,
                WorkerDAO.CN_IS_FIRE,
                WorkerDAO.CN_DEAL_START_DATE  // ✅ הוספה כאן
        );


        if (!allowedFields.contains(whichfield)) {
            System.err.println("Attempt to update illegal field: " + whichfield);
            return;
        }

        String sql = "UPDATE " + TABLE_NAME + " SET " + whichfield + " = ? WHERE " + WorkerDAO.CN_ID + " = ?";

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            // בחר את סוג הנתון המתאים
            switch (whichfield) {
                case WorkerDAO.CN_SALARY:
                    stmt.setDouble(1, Double.parseDouble(newValue));
                    break;
                case WorkerDAO.CN_IS_FIRE:
                    stmt.setBoolean(1, Boolean.parseBoolean(newValue));
                    break;
                default:
                    stmt.setString(1, newValue);
            }

            stmt.setString(2, id);

            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected == 0) {
                System.err.println("No worker updated. Check if ID exists.");
            }

        } catch (SQLException e) {
            System.err.println("Database error while updating worker detail: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Invalid format for field '" + whichfield + "': " + newValue);
        }
    }
    public void deleteWorkerRole(String id) {
        String sql = "DELETE FROM " + TABLE_NAME_ROLEWORKER + " WHERE " + WorkerRoleDAO.CN_WORKER_ID + " = ?";

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, id);

            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected == 0) {
                System.out.println("No roles found for worker with ID: " + id);
            } else {
                System.out.println("Deleted " + rowsAffected + " role(s) for worker with ID: " + id);
            }

        } catch (SQLException e) {
            System.err.println("Database error while deleting worker roles: " + e.getMessage());
        }
    }
    public void deleteAllFromTable(String name) {
        String sql = "DELETE FROM " + name;

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            int rowsAffected = stmt.executeUpdate();
            System.out.println("Deleted " + rowsAffected + " rows from table " + name);

        } catch (SQLException e) {
            System.err.println("Database error while deleting all rows from table '" + name + "': " + e.getMessage());
        }
    }
    public void deleteWorkerById(String workerId) {
        String sql = "DELETE FROM WorkerDAO WHERE " + WorkerDAO.CN_ID + " = ?";

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, workerId);
            int rowsAffected = stmt.executeUpdate();
            System.out.println("Deleted " + rowsAffected + " worker(s) with " + WorkerDAO.CN_ID + " = " + workerId);

        } catch (SQLException e) {
            System.err.println("Error deleting worker with " + WorkerDAO.CN_ID + " '" + workerId + "': " + e.getMessage());
        }
    }


    public WorkerDAO getWorkerById(String id) {
        String sql = "SELECT * FROM " + TABLE_NAME + " WHERE " + WorkerDAO.CN_ID + " = ?";
        WorkerDAO worker = null;

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String name = rs.getString(WorkerDAO.CN_NAME);
                String bankName = rs.getString(WorkerDAO.CN_BANK_NAME);
                String bankBranch = rs.getString(WorkerDAO.CN_BANK_BRANCH);
                String bankNumber = rs.getString(WorkerDAO.CN_BANK_NUMBER);
                double salary = rs.getDouble(WorkerDAO.CN_SALARY);
                String termsOfEmployment = rs.getString(WorkerDAO.CN_TERMS_OF_EMPLOYMENT);
                Date dealStartDate = new Date(rs.getLong(WorkerDAO.CN_DEAL_START_DATE));
                boolean isFire = rs.getBoolean(WorkerDAO.CN_IS_FIRE);
                String password = rs.getString(WorkerDAO.CN_PASSWORD);
                String branchName = rs.getString(WorkerDAO.CN_BRANCH_NAME);

                worker = new WorkerDAO(id, name, bankName, bankBranch, bankNumber,
                        salary, termsOfEmployment, dealStartDate, password, branchName, isFire);
            }

        } catch (SQLException e) {
            System.err.println("Database error while fetching worker by ID '" + id + "': " + e.getMessage());
        }

        return worker;
    }






}
