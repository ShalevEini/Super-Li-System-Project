package tests;

import DomainLayer.*;
import PresentationLayer.TransportController;
import org.junit.jupiter.api.*;
import java.time.LocalDateTime;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TransportSystemTest {
    private TransportController controller;
    private LocalDateTime testDateTime;

    // Test data constants
    private static final String TRUCK_LICENSE_1 = "123-45-678";
    private static final String TRUCK_MODEL_1 = "Volvo FH";
    private static final String DRIVER_NAME_1 = "John Doe";
    private static final String SOURCE_ADDRESS = "Tel Aviv Port";
    private static final String DEST_ADDRESS_1 = "Haifa Port";

    @BeforeEach
    void setUp() {
        controller = new TransportController();
        testDateTime = LocalDateTime.now();
    }

    @Test
    @Order(1)
    @DisplayName("Test 1: Create Valid Transport")
    void test1_createValidTransport() {
        int transportId = controller.createTransport(
                testDateTime,
                TRUCK_LICENSE_1,
                DRIVER_NAME_1,
                SOURCE_ADDRESS,
                Arrays.asList(DEST_ADDRESS_1),
                "North"
        );

        TransportBL transport = controller.getTransport(transportId);
        assertNotNull(transport, "Transport should be created");
        assertEquals(SOURCE_ADDRESS, transport.getSource().getAddress());
    }

    @Test
    @Order(2)
    @DisplayName("Test 2: Weight Validation")
    void test2_weightValidation() {
        int transportId = controller.createTransport(
                testDateTime,
                TRUCK_LICENSE_1,
                DRIVER_NAME_1,
                SOURCE_ADDRESS,
                Arrays.asList(DEST_ADDRESS_1),
                "North"
        );

        // Try setting invalid weight (original max weight is 24000)
        assertThrows(IllegalArgumentException.class, () -> {
            controller.setTransportWeight(transportId, 30000.0);
        });

        // Set valid weight
        assertDoesNotThrow(() -> {
            controller.setTransportWeight(transportId, 20000.0);
        });
    }

    @Test
    @Order(3)
    @DisplayName("Test 3: Driver License Validation")
    void test3_driverLicenseValidation() {
        // Add a CE license truck
        controller.addTruck("234-56-789", "Scania R450", 8000, 26000, "C+E");

        // Try to assign C license driver to CE truck
        assertThrows(IllegalArgumentException.class, () -> {
            controller.createTransport(
                    testDateTime,
                    "234-56-789", // CE license required
                    DRIVER_NAME_1, // Has only C license
                    SOURCE_ADDRESS,
                    Arrays.asList(DEST_ADDRESS_1),
                    "North"
            );
        });
    }

    @Test
    @Order(4)
    @DisplayName("Test 4: Multiple Destinations")
    void test4_multipleDestinations() {
        int transportId = controller.createTransport(
                testDateTime,
                TRUCK_LICENSE_1,
                DRIVER_NAME_1,
                SOURCE_ADDRESS,
                Arrays.asList(DEST_ADDRESS_1, "Ashdod Port"),
                "South"
        );

        TransportBL transport = controller.getTransport(transportId);
        assertEquals(2, transport.getDestinations().size());
    }

    @Test
    @Order(5)
    @DisplayName("Test 5: Add New Site")
    void test5_addNewSite() {
        String newAddress = "New Site";
        int phone = 51234567;
        String contact = "New Contact";

        controller.addSite(newAddress, phone, contact);
        assertTrue(controller.getSites().containsKey(newAddress));
    }

    @Test
    @Order(6)
    @DisplayName("Test 6: Add New Truck")
    void test6_addNewTruck() {
        String license = "999-88-777";
        controller.addTruck(license, "New Model", 7000, 22000, "C");
        assertTrue(controller.getTrucks().containsKey(license));
    }

    @Test
    @Order(7)
    @DisplayName("Test 7: Add New Driver")
    void test7_addNewDriver() {
        String name = "Jane Smith";
        controller.addDriver(name, "C+E");
        assertTrue(controller.getDrivers().containsKey(name));
    }

    @Test
    @Order(8)
    @DisplayName("Test 8: Get All Transports")
    void test8_getAllTransports() {
        controller.createTransport(
                testDateTime,
                TRUCK_LICENSE_1,
                DRIVER_NAME_1,
                SOURCE_ADDRESS,
                Arrays.asList(DEST_ADDRESS_1),
                "North"
        );

        assertFalse(controller.getAllTransports().isEmpty());
    }

    @Test
    @Order(9)
    @DisplayName("Test 9: Non-existent Transport")
    void test9_getNonExistentTransport() {
        assertNull(controller.getTransport(999));
    }

    @Test
    @Order(10)
    @DisplayName("Test 10: Initial Data Loading")
    void test10_initialDataLoaded() {
        assertFalse(controller.getTrucks().isEmpty(), "Should have initial trucks");
        assertFalse(controller.getDrivers().isEmpty(), "Should have initial drivers");
        assertFalse(controller.getSites().isEmpty(), "Should have initial sites");
    }
}