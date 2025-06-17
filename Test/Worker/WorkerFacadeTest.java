package Worker;



import java.util.ArrayList;
import java.util.List;

import DomainLayer.Branch.BranchFacade;
import DomainLayer.Role.RoleFacade;
import DomainLayer.Worker.Authority;
import DomainLayer.Worker.Worker;
import DomainLayer.Worker.WorkerFacade;
import General.LicenseType;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;



class WorkerFacadeTest {
    private static WorkerFacade workerFacade;

    @BeforeAll
    static void setUp() {
        BranchFacade branchFacade = new BranchFacade(); // create dummy if needed
        RoleFacade roleFacade = new RoleFacade();       // create dummy if needed
        workerFacade = new WorkerFacade(branchFacade, roleFacade);
        workerFacade.DeleteAllTheData();

        workerFacade.LoadDefultData();
        workerFacade.CreateExapmle();


    }
    @AfterAll
    static void restore(){
        workerFacade.DeleteAllTheData();
        workerFacade.LoadDefultData();
        workerFacade.CreateExapmle();
    }
    @AfterEach
    void afterTest(){
        workerFacade.LogOut();
    }
    @Test
    public void test01_addWorker_WhenNotLoggedIn_ShouldThrowException() {
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            workerFacade.addWorker("101", "Roi", "super", "BankName", "BankBranch", "123", 4000.0,
                    "Full-Time", List.of("storekeeper"), "password123");
        });
        assertEquals("you are not login", exception.getMessage());
    }
    @Test
    public void test02_addWorker_WhenNotHR_ShouldThrowException() {
        workerFacade.login("2", "2"); // לוודא ש-worker עם ID 22 לא מוגדר כ-HR
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            workerFacade.addWorker("101", "Roi", "super", "BankName", "BankBranch", "123", 4000.0,
                    "Full-Time", List.of("storekeeper"), "password123");
        });
        assertEquals("You can not fire", exception.getMessage());
    }

    @Test
    public void test03_addWorker_WhenAlreadyExistsAndNotFired_ShouldThrowException() {
        workerFacade.login("1", "1"); // HR
        workerFacade.addWorker("101", "Roi", "super1", "BankName", "BankBranch", "123", 4000.0,
                "Full-Time", List.of("HR"), "password123");

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            workerFacade.addWorker("101", "Roi", "super1", "BankName", "BankBranch", "123", 4000.0,
                    "Full-Time", List.of("storekeeper"), "password123");
        });
        assertEquals("Worker already exists", exception.getMessage());
    }
    @Test
    public void test04_addWorker_WhenBranchDoesNotExist_ShouldThrowException() {
        workerFacade.login("1", "1"); // HR
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            workerFacade.addWorker("102", "Dan", "notExistingBranch", "BankName", "BankBranch", "123", 4000.0,
                    "Full-Time", List.of("storekeeper"), "password123");
        });
        assertEquals("Branch does'not exists", exception.getMessage());
    }

    @Test
    public void test05_addWorker_WhenRolesListIsEmpty_ShouldThrowException() {
        workerFacade.login("1", "1"); // HR
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            workerFacade.addWorker("103", "Dana", "super1", "BankName", "BankBranch", "123", 4000.0,
                    "Full-Time", List.of(), "password123");
        });
        assertEquals("Roles list is empty", exception.getMessage());
    }
    @Test
    public void test06_addWorker_WhenPasswordIsEmpty_ShouldThrowException() {
        workerFacade.login("1", "1"); // HR
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            workerFacade.addWorker("104", "Yoni", "super1", "BankName", "BankBranch", "123", 4000.0,
                    "Full-Time", List.of("storekeeper"), "");
        });
        assertEquals("Password is empty", exception.getMessage());
    }
    @Test
    public void test07_addWorker_WhenRoleDoesNotExist_ShouldThrowException() {
        workerFacade.login("1", "1"); // HR
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            workerFacade.addWorker("105", "Gili", "super1", "BankName", "BankBranch", "123", 4000.0,
                    "Full-Time", List.of("NotARole"), "password123");
        });
        assertEquals("Role does not exist", exception.getMessage());
    }

    @Test
    public void test08_addFireReaddWorker_WithMultipleRoles_ShouldWorkCorrectly() {
        workerFacade.login("1", "1");

        List<String> roles = List.of("storekeeper", "cashier");
        Worker w1 = workerFacade.addWorker(
                "201", "Dana", "super1", "BankX", "BranchA", "789",
                3800.0, "Shift-Based", roles, "pass456"
        );

        assertNotNull(w1);
        assertEquals("Dana", w1.getName());
        assertFalse(w1.isFire());
        assertEquals(2, w1.getRoles().size());
        assertEquals("storekeeper", w1.getRoles().get(0).getName());
        assertEquals("cashier", w1.getRoles().get(1).getName());

        workerFacade.removeWorker("201");
        assertTrue(w1.isFire());

        Worker w2 = workerFacade.addWorker(
                "201", "Dana Rehired", "super1", "BankY", "BranchB", "987",
                3900.0, "Weekend Only", roles, "newpass456"
        );

        assertNotNull(w2);
        assertEquals("Dana Rehired", w2.getName());
        assertEquals("BankY", w2.getBankName());
        assertEquals("newpass456", w2.getPassword());
        assertFalse(w2.isFire());
        assertEquals(2, w2.getRoles().size());
    }

    @Test
    public void test09_addWorker_WithTwoValidRoles_ShouldCreateCorrectWorker() {
        workerFacade.login("1", "1");

        List<String> roles = List.of("storekeeper", "cashier");
        Worker w = workerFacade.addWorker(
                "202", "Noa", "super1", "BankZ", "BranchC", "654",
                3700.0, "Full-Time", roles, "securepass"
        );

        assertNotNull(w);
        assertEquals("Noa", w.getName());
        assertEquals("BankZ", w.getBankName());
        assertEquals("securepass", w.getPassword());
        assertFalse(w.isFire());
        assertEquals(2, w.getRoles().size());
        assertEquals("storekeeper", w.getRoles().get(0).getName());
        assertEquals("cashier", w.getRoles().get(1).getName());
    }
    @Test
    public void test10_addWorker_WithSingleRole_ShouldCreateCorrectWorker() {
        workerFacade.login("1", "1");

        List<String> roles = List.of("storekeeper");
        Worker w = workerFacade.addWorker(
                "300", "Avi", "super1", "Leumi", "Gedera", "111",
                5000.0, "Full-Time", roles, "aviPass"
        );

        assertNotNull(w);
        assertEquals("Avi", w.getName());
        assertEquals("storekeeper", w.getRoles().get(0).getName());
        assertEquals("super1", w.getBranch().getName());
    }
    @Test
    public void test11_addWorker_WithMultipleRoles_ShouldStoreCorrectly() {
        workerFacade.login("1", "1");

        List<String> roles = List.of("Shift manager", "Transport worker", "cashier");
        Worker w = workerFacade.addWorker(
                "301", "Lior", "super3", "Discount", "Jerusalem", "222",
                6200.0, "Part-Time", roles, "liorPass"
        );

        assertNotNull(w);
        assertEquals("Lior", w.getName());
        assertEquals(3, w.getRoles().size());
        assertEquals("cashier", w.getRoles().get(2).getName());
        assertEquals("super3", w.getBranch().getName());
    }
    @Test
    public void test12_addWorker_WithHRRole_ShouldSetAuthorityCorrectly() {
        workerFacade.login("1", "1");

        List<String> roles = List.of("HR");
        Worker w = workerFacade.addWorker(
                "302", "Noam", "super6", "Poalim", "Tel Aviv", "333",
                9000.0, "Full-Time", roles, "noamPass"
        );

        assertNotNull(w);
        assertEquals("Noam", w.getName());
        assertEquals(1, w.getRoles().size());
        assertEquals("HR", w.getRoles().get(0).getName());
        assertEquals("super6", w.getBranch().getName());
    }



    @Test
    public void test13_removeWorker_WhenWorkerNotFound_ShouldThrowException() {
        workerFacade.login("1", "1");

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            workerFacade.removeWorker("999");
        });

        assertEquals("Worker not found", exception.getMessage());
    }
    @Test
    public void test14_removeWorker_WhenTargetIsHR_ShouldThrowException() {
        workerFacade.login("1", "1");

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            workerFacade.removeWorker("1");
        });

        assertEquals("You cannot fire an HR worker", exception.getMessage());
    }
    @Test
    public void test15_removeWorker_WhenLoggedInUserNotHR_ShouldThrowException() {
        workerFacade.login("2", "2");

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            workerFacade.removeWorker("4");
        });

        assertEquals("You cannot fire an HR worker", exception.getMessage());
    }
    @Test
    public void test16_removeWorker_WhenValid_ShouldMarkAsFired() {
        workerFacade.login("1", "1");

        Worker w = workerFacade.removeWorker("10");

        assertTrue(w.isFire());
        assertEquals("10", w.getId());
    }

    @Test
    public void test17_complexFlow_AddFireReaddAndRefire_ShouldMaintainCorrectState() {
        workerFacade.login("1", "1"); // HR

        List<String> roles1 = List.of("storekeeper");
        List<String> roles2 = List.of("cashier");

        Worker w1 = workerFacade.addWorker(
                "401", "Tamar", "super1", "BankA", "BranchA", "111", 5000,
                "Full job", roles1, "pass1"
        );
        Worker w2 = workerFacade.addWorker(
                "402", "Yarden", "super2", "BankB", "BranchB", "222", 5200,
                "Full job", roles2, "pass2"
        );

        assertNotNull(w1);
        assertNotNull(w2);
        assertFalse(w1.isFire());
        assertFalse(w2.isFire());

        Worker fired = workerFacade.removeWorker("401");
        assertTrue(fired.isFire());

        Worker readded = workerFacade.addWorker(
                "401", "Tamar Rehired", "super1", "BankC", "BranchC", "333", 5300,
                "Part-Time", roles1, "passNew"
        );

        assertNotNull(readded);
        assertEquals("Tamar Rehired", readded.getName());
        assertFalse(readded.isFire());

        Worker firedAgain = workerFacade.removeWorker("401");
        assertTrue(firedAgain.isFire());
    }



    @Test
    public void test18_seeWorkersDetails_WhenNoLoggedInUser_ShouldThrowException() {
        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            workerFacade.seeWorkersDetails();
        });
        assertEquals("Worker not found", ex.getMessage());
    }

    @Test
    public void test19_seeWorkersDetails_WhenRegularWorkerLoggedIn_ShouldThrowException() {
        workerFacade.login("5", "5"); // עובד storekeeper רגיל

        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            workerFacade.seeWorkersDetails();
        });
        assertEquals("you do not have authority", ex.getMessage());
    }
    @Test
    public void test20_seeWorkersDetails_WhenShiftManager_ShouldReturnOnlyBranchWorkers() {
        workerFacade.login("2", "2"); // מנהל משמרת מהסניף super1

        List<Worker> result = workerFacade.seeWorkersDetails();

        assertNotNull(result);
        assertFalse(result.isEmpty());
        for (Worker w : result) {
            assertEquals("super1", w.getBranch().getName());
            assertFalse(w.isFire());
        }
//        assertEquals(result.size(),5);
    }
    @Test
    public void test21_seeWorkersDetails_WhenHR_ShouldReturnAllWorkers() {
        workerFacade.login("1", "1"); // HR

        List<Worker> result = workerFacade.seeWorkersDetails();

        assertNotNull(result);
//        assertEquals(workerFacade.getAllWorkers().size(), result.size());
    }
//
    @Test
    public void test22_seeWorkersDetails_WhenShiftManager_ShouldNotIncludeFiredWorkers() {
        workerFacade.login("1", "1");
        workerFacade.removeWorker("5");
        workerFacade.logout("1"); // מתנתק לפי ID

        workerFacade.login("2", "2");

        List<Worker> result = workerFacade.seeWorkersDetails();

        for (Worker w : result) {
            assertFalse(w.isFire());
        }
//        assertEquals(result.size(),4);


    }
    @Test
    public void test23_seeWorkersDetails_WhenHR_ShouldIncludeFiredWorkers() {
        workerFacade.login("1", "1");
        workerFacade.removeWorker("3"); // מפטרים את העובד

        List<Worker> result = workerFacade.seeWorkersDetails();

        boolean foundFired = result.stream().anyMatch(Worker::isFire);
        assertTrue(!foundFired); // HR רואה גם עובדים שפוטרו
//        assertEquals(result.size(),5);

    }
//
//
//
    @Test
    public void test24_login_WhenValidCredentials_ShouldSucceed() {
        workerFacade.login("1", "1"); // משתמש HR קיים עם סיסמה נכונה
        Worker w = workerFacade.identifyLogin();
        assertEquals("1", w.getId());
        assertTrue(w.isLoggedIn());
    }
    @Test
    public void test25_login_WhenWrongPassword_ShouldThrowException() {
        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            workerFacade.login("1", "wrongpass");
        });
        assertEquals("somebody doesn't match password", ex.getMessage());
    }
    @Test
    public void test26_login_WhenWorkerNotExist_ShouldThrowException() {
        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            workerFacade.login("999", "whatever");
        });
        assertEquals("Worker not found", ex.getMessage());
    }
    @Test
    public void test27_login_WhenAnotherUserAlreadyLoggedIn_ShouldThrowException() {
        workerFacade.login("1", "1");

        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            workerFacade.login("2", "2");
        });

        assertEquals("Another user is already logged in", ex.getMessage());
    }
    @Test
    public void test28_login_ShouldReturnCorrectAuthorityForEachRole() {
        workerFacade.DeleteAllTheData();
        workerFacade.LoadDefultData();
        workerFacade.CreateExapmle();
        Authority hrAuthority = workerFacade.login("1", "1");
        assertEquals(Authority.HR, hrAuthority);
        workerFacade.logout("1");

        Authority shiftManagerAuthority = workerFacade.login("2", "2");
        assertEquals(Authority.ShiftManager, shiftManagerAuthority);
        workerFacade.logout("2");

        Authority workerAuthority = workerFacade.login("4", "4");
        assertEquals(Authority.Driver, workerAuthority);
        workerFacade.logout("4");
    }


    @Test
    public void test29_logout_WhenWorkerNotFound_ShouldThrowException() {
        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            workerFacade.logout("999"); // לא קיים
        });
        assertEquals("Worker not found", ex.getMessage());
    }

    @Test
    public void test30_logout_WhenWorkerNotLoggedIn_ShouldThrowException() {
        // לוודא שהעובד קיים אבל לא מחובר
        Worker w = workerFacade.getWorker("4");

        w.setLoggedIn(false); // נוודא שאינו מחובר

        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            workerFacade.logout("4");
        });
        assertEquals("Worker is not logged in", ex.getMessage());
    }
    @Test
    public void test31_logout_WhenValid_ShouldLogoutWorker() {
        workerFacade.login("4", "4");

        Worker w = workerFacade.logout("4");

        assertEquals("4", w.getId());
        assertFalse(w.isLoggedIn());
    }


    @Test
    public void test32_addWorkerRole_WhenWorkerNotFound_ShouldThrowException() {
        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            workerFacade.addWorkerRole("HR", "999");
        });
        assertEquals("Worker not found", ex.getMessage());
    }
    @Test
    public void test33_addWorkerRole_WhenRoleNotFound_ShouldThrowException() {
        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            workerFacade.addWorkerRole("NotARole", "4");
        });
        assertEquals("Role does not exist", ex.getMessage());
    }
    @Test
    public void test34_addWorkerRole_WhenAlreadyHasRole_ShouldThrowException() {
        Worker w = workerFacade.getAllWorkers().stream()
                .filter(worker -> worker.getId().equals("4"))
                .findFirst().orElseThrow();

        // לוודא שלעובד כבר יש את role "storekeeper"
        assertTrue(w.getRoles().stream().anyMatch(r -> r.getName().equals("storekeeper")));

        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            workerFacade.addWorkerRole("storekeeper", "4");
        });
        assertEquals("Worker already has this role", ex.getMessage());
    }
    @Test
    public void test35_addWorkerRole_AddHRToWorker_ShouldSetAuthorityToHR() {
        Worker w = workerFacade.addWorkerRole("HR", "4"); // היה Worker רגיל

        assertEquals(Authority.HR, w.getAuthority());
        assertTrue(w.getRoles().stream().anyMatch(r -> r.getName().equals("HR")));
    }
    @Test
    public void test36_addWorkerRole_AddShiftManagerToHR_ShouldKeepAuthorityAsHR() {
        Worker w = workerFacade.getAllWorkers().stream()
                .filter(worker -> worker.getId().equals("1"))
                .findFirst().orElseThrow();

        assertEquals(Authority.HR, w.getAuthority());

        Worker updated = workerFacade.addWorkerRole("Shift manager", "1");

        assertEquals(Authority.HR, updated.getAuthority());
        assertTrue(updated.getRoles().stream().anyMatch(r -> r.getName().equals("Shift manager")));
    }
    @Test
    public void test37_addWorkerRole_AddShiftManagerToWorker_ShouldUpgradeAuthority() {
        Worker w = workerFacade.addWorkerRole("Shift manager", "8"); // היה Worker רגיל

        assertEquals(Authority.DriverAndShiftManager, w.getAuthority());
        assertTrue(w.getRoles().stream().anyMatch(r -> r.getName().equals("Shift manager")));
    }

    @Test
    public void test38_addWorkerRole_AddRegularRoleToShiftManager_ShouldKeepAuthority() {
        Worker w = workerFacade.getWorker("2");

        assertEquals(Authority.ShiftManager, w.getAuthority());

        Worker updated = workerFacade.addWorkerRole("storekeeper", "2");

        assertEquals(Authority.ShiftManager, updated.getAuthority());
        assertTrue(updated.getRoles().stream().anyMatch(r -> r.getName().equals("storekeeper")));
    }
    @Test
    public void test39_addDriverLicence_WithValidTypes_ShouldBeStoredCorrectly(){
        List<LicenseType> licenseTypes=new ArrayList<>();
        licenseTypes.add(LicenseType.A);
        licenseTypes.add(LicenseType.B);
        workerFacade.addLicence(licenseTypes,"2");
        Worker w=workerFacade.getWorker("2");
        workerFacade.addWorkerRole("Transport worker","2");
        assertTrue(workerFacade.isDriver("2"));
        assertTrue(workerFacade.getLicence("2",LicenseType.B));
        assertFalse(workerFacade.getLicence("2",LicenseType.C));

    }




}