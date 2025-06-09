package DataAccessLayer.WorkerDAOMoudle;

import DTO.WorkerDTO;
import DTO.WorkerRoleDTO;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class WorkerDAL implements WorkerJdbc {
    private final String _connection; // Database connection string
    public static final String TABLE_NAME = "WorkerDAO";
    public static final String TABLE_NAME_ROLEWORKER = "RoleWorkerDAO";

    private int rowsEffected = 0;
    public WorkerDAL() {
        String currentDirectory = System.getProperty("user.dir");

        Path dbPath = Paths.get(currentDirectory, "DataAccessLayer", "DataBase.db")
                .normalize()
                .toAbsolutePath();


        this._connection = "jdbc:sqlite:DataBase.db";
    }
    public void addWorker(WorkerDTO dto) throws Exception {
        String sql = "INSERT INTO " + TABLE_NAME + " (" +
                WorkerTableName.CN_ID + ", " +
                WorkerTableName.CN_NAME + ", " +
                WorkerTableName.CN_BRANCH_NAME + ", " +
                WorkerTableName.CN_BANK_NAME + ", " +
                WorkerTableName.CN_BANK_BRANCH + ", " +
                WorkerTableName.CN_BANK_NUMBER + ", " +
                WorkerTableName.CN_SALARY + ", " +
                WorkerTableName.CN_TERMS_OF_EMPLOYMENT + ", " +
                WorkerTableName.CN_DEAL_START_DATE + ", " +
                WorkerTableName.CN_IS_FIRE + ", " +
                WorkerTableName.CN_PASSWORD +
                ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, dto.id());
            stmt.setString(2, dto.name());
            stmt.setString(3, dto.BranchName());
            stmt.setString(4, dto.bankName());
            stmt.setString(5, dto.bankBranch());
            stmt.setString(6, dto.bankNumber());
            stmt.setDouble(7, dto.salary());
            stmt.setString(8, dto.termsOfEmployment());
            stmt.setLong(9, dto.dealStartDate().getTime()); // או setDate אם אתה מעדיף
            stmt.setBoolean(10, dto.isFire());
            stmt.setString(11, dto.password());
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
                WorkerTableName.CN_WORKER_ID + ", " +
                WorkerTableName.CN_ROLE_NAME + ") VALUES (?, ?)"; // Removed the extra comma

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

    public List<WorkerDTO> getAllWorkers() {
        List<WorkerDTO> workers = new ArrayList<>();
        String sql = "SELECT * FROM WorkerDAO"; // נניח ששם הטבלה הוא Worker

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String id = rs.getString(WorkerTableName.CN_ID);
                String name = rs.getString(WorkerTableName.CN_NAME);
                String bankName = rs.getString(WorkerTableName.CN_BANK_NAME);
                String bankBranch = rs.getString(WorkerTableName.CN_BANK_BRANCH);
                String bankNumber = rs.getString(WorkerTableName.CN_BANK_NUMBER);
                double salary = rs.getDouble(WorkerTableName.CN_SALARY);
                String termsOfEmployment = rs.getString(WorkerTableName.CN_TERMS_OF_EMPLOYMENT);
                Date dealStartDate = new Date(rs.getLong(WorkerTableName.CN_DEAL_START_DATE));
                boolean isFire = rs.getBoolean(WorkerTableName.CN_IS_FIRE);
                String password = rs.getString(WorkerTableName.CN_PASSWORD);
                String branchName = rs.getString(WorkerTableName.CN_BRANCH_NAME);

                WorkerDTO worker = new WorkerDTO(id,name,bankName,bankBranch,bankNumber,salary,termsOfEmployment,dealStartDate,isFire,password,branchName);
                workers.add(worker);
            }

        } catch (SQLException e) {
            System.err.println("Database error while fetching workers: " + e.getMessage());
        }

        return workers;
    }

    public List<WorkerRoleDTO> getAllTheWorkerRoles(String id) {
        List<WorkerRoleDTO> workerRoles = new ArrayList<>();
        String sql = "SELECT " + WorkerTableName.CN_ROLE_NAME +
                " FROM " + TABLE_NAME_ROLEWORKER +
                " WHERE " + WorkerTableName.CN_WORKER_ID + " = ?";
        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, id);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                String roleName = rs.getString(WorkerTableName.CN_ROLE_NAME);
                workerRoles.add(new WorkerRoleDTO(id, roleName));
            }
        } catch (SQLException e) {
            System.err.println("Database error while fetching roles for worker '" + id + "': " + e.getMessage());
        }
        return workerRoles;
    }

    public void updateWorkerDetail(String whichfield, String id, String newValue) {
        List<String> allowedFields = List.of(
                WorkerTableName.CN_NAME,
                WorkerTableName.CN_BANK_NAME,
                WorkerTableName.CN_BANK_BRANCH,
                WorkerTableName.CN_BANK_NUMBER,
                WorkerTableName.CN_SALARY,
                WorkerTableName.CN_TERMS_OF_EMPLOYMENT,
                WorkerTableName.CN_PASSWORD,
                WorkerTableName.CN_BRANCH_NAME,
                WorkerTableName.CN_AUTHORITY,
                WorkerTableName.CN_IS_FIRE,
                WorkerTableName.CN_DEAL_START_DATE  // ✅ הוספה כאן
        );


        if (!allowedFields.contains(whichfield)) {
            System.err.println("Attempt to update illegal field: " + whichfield);
            return;
        }

        String sql = "UPDATE " + TABLE_NAME + " SET " + whichfield + " = ? WHERE " + WorkerTableName.CN_ID + " = ?";

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            // בחר את סוג הנתון המתאים
            switch (whichfield) {
                case WorkerTableName.CN_SALARY:
                    stmt.setDouble(1, Double.parseDouble(newValue));
                    break;
                case WorkerTableName.CN_IS_FIRE:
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
        String sql = "DELETE FROM " + TABLE_NAME_ROLEWORKER + " WHERE " + WorkerTableName.CN_WORKER_ID + " = ?";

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
        String sql = "DELETE FROM WorkerDAO WHERE " + WorkerTableName.CN_ID + " = ?";

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, workerId);
            int rowsAffected = stmt.executeUpdate();
            System.out.println("Deleted " + rowsAffected + " worker(s) with " + WorkerTableName.CN_ID + " = " + workerId);

        } catch (SQLException e) {
            System.err.println("Error deleting worker with " + WorkerTableName.CN_ID + " '" + workerId + "': " + e.getMessage());
        }
    }


    public WorkerDTO getWorkerById(String id) {
        String sql = "SELECT * FROM " + TABLE_NAME + " WHERE " + WorkerTableName.CN_ID + " = ?";
        WorkerDTO worker = null;

        try (Connection con = DriverManager.getConnection(_connection);
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String name = rs.getString(WorkerTableName.CN_NAME);
                String bankName = rs.getString(WorkerTableName.CN_BANK_NAME);
                String bankBranch = rs.getString(WorkerTableName.CN_BANK_BRANCH);
                String bankNumber = rs.getString(WorkerTableName.CN_BANK_NUMBER);
                double salary = rs.getDouble(WorkerTableName.CN_SALARY);
                String termsOfEmployment = rs.getString(WorkerTableName.CN_TERMS_OF_EMPLOYMENT);
                Date dealStartDate = new Date(rs.getLong(WorkerTableName.CN_DEAL_START_DATE));
                boolean isFire = rs.getBoolean(WorkerTableName.CN_IS_FIRE);
                String password = rs.getString(WorkerTableName.CN_PASSWORD);
                String branchName = rs.getString(WorkerTableName.CN_BRANCH_NAME);

                worker = new WorkerDTO(id,name,bankName,bankBranch,bankNumber,salary,termsOfEmployment,dealStartDate,isFire,password,branchName);
            }

        } catch (SQLException e) {
            System.err.println("Database error while fetching worker by ID '" + id + "': " + e.getMessage());
        }

        return worker;
    }






}
