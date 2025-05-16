//package tests;
//
//import DomainLayer.FacadeBL;
//import General.LicenseType;
//import PresentationLayer.ShipmentsPL.TransportModel;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import java.time.LocalDate;
//import java.time.LocalDateTime;
//import java.time.LocalTime;
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//class TransportTests {
//
//    private FacadeBL facade;
//
//    @BeforeEach
//    void initializeSystem() {
//        facade = FacadeBL.getInstance();
//        facade.clear();
////        facade.loadData();
//    }
//
//    @Test
//    void addingValidShipmentShouldBeSuccessful() {
//        List<String> availableTrucks = facade.getAvailableTrucks(LocalDateTime.now().plusDays(2), 1000);
//        assertFalse(availableTrucks.isEmpty(), "No available trucks found.");
//    }
//
//    @Test
//    void addingShipmentWithOverweightShouldFail() {
//        String truckPlate = facade.getAvailableTrucks(LocalDateTime.now().plusDays(1), 1000).get(0);
//        assertThrows(IllegalArgumentException.class, () -> {
//            facade.isShipmentValid(new TransportModel(
//                    LocalDateTime.now().plusDays(1),
//                    truckPlate,
//                    "David Driver",
//                    facade.getSiteByAddress("123 Main St"),
//                    List.of()
//            ));
//        });
//    }
//
////    @Test
////    void retrievingShipmentsByDriverShouldWork() {
////        int driverId = 1; // Example ID from loadExampleData
////        List<TransportModel> shipments = facade.getShipments(driverId);
////        assertNotNull(shipments);
////        assertTrue(shipments.size() >= 0);
////    }
//
//    @Test
//    void checkingTruckAvailabilityShouldBeAccurate() {
//        String truckPlate = facade.getAvailableTrucks(LocalDateTime.now().plusDays(1), 5000).get(0);
//        boolean available = facade.isTruckAvailable(truckPlate, LocalDateTime.now().plusDays(1));
//        assertTrue(available);
//    }
//}
