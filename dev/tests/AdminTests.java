//package tests;
//import General.LicenseType;
//import General.Role;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//class AdminTests {
//
//    private FacadeBL facade;
//
//    @BeforeEach
//    void setupFacade() {
//        facade = FacadeBL.getInstance();
//        facade.clear();
////        facade.loadData();
//    }
//
//    @Test
//    void driverRegistrationShouldSucceed() {
//        int newDriverId = 101;
//        facade.addWorker(new PresentationLayer.WorkersModels.DriverModel(newDriverId, "John Test", "123 Test St", "0509876543", List.of(LicenseType.C)));
//        assertEquals("John Test", facade.getWorker(newDriverId).getName());
//    }
//
//    @Test
//    void registeringDuplicateDriverIdShouldFail() {
//        int duplicateId = 102;
//        facade.addWorker(new PresentationLayer.WorkersModels.DriverModel(duplicateId, "Driver Alpha", "Alpha St", "0501231234", List.of(LicenseType.C)));
//        assertThrows(IllegalArgumentException.class, () ->
//                facade.addWorker(new PresentationLayer.WorkersModels.DriverModel(duplicateId, "Driver Beta", "Beta St", "0505675678", List.of(LicenseType.B)))
//        );
//    }
//
//    @Test
//    void successfullyRemoveExistingDriver() {
//        int driverId = 103;
//        facade.addWorker(new PresentationLayer.WorkersModels.DriverModel(driverId, "Remove Me", "Gone St", "0501111111", List.of(LicenseType.C)));
//        facade.removeWorker(driverId, Role.DRIVER);
//        assertThrows(IllegalArgumentException.class, () -> facade.getWorker(driverId));
//    }
//
//    @Test
//    void removingNonexistentDriverShouldThrowError() {
//        int nonexistentDriverId = 999;
//        assertThrows(IllegalArgumentException.class, () -> facade.removeWorker(nonexistentDriverId, Role.DRIVER));
//    }
//}
