package DomainLayer;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RoleFacadeTest {

    private static RoleFacade roleFacade;

    @BeforeAll
    static void setUp() {
        roleFacade = new RoleFacade();
        roleFacade.DeleteAllTheDate();
        roleFacade.CreateRoles();
    }
    @AfterAll
    static void AfterAll(){
        roleFacade.DeleteAllTheDate();
        roleFacade.CreateRoles();
    }
    @Test
    void addRole_SuccessfullyAddsRole() {
        RoleBL role = roleFacade.addRole("cleaner");

        assertNotNull(role);
        assertEquals("cleaner", role.getName());

        RoleBL retrieved = roleFacade.getRole("cleaner");
        assertEquals(role, retrieved);
    }

    @Test
    void addRole_AlreadyExists_ThrowsException() {
        roleFacade.addRole("driver");

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            roleFacade.addRole("driver");
        });

        assertEquals("Role already exists", ex.getMessage());
    }

    @Test
    void getRole_ExistingRole_ReturnsCorrectRole() {
        roleFacade.addRole("manager");
        RoleBL role = roleFacade.getRole("manager");

        assertNotNull(role);
        assertEquals("manager", role.getName());
    }

    @Test
    void getRole_NonExistingRole_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            roleFacade.getRole("unknown");
        });
    }

    @Test
    void isExistingRole_ReturnsTrueIfExists() {
        roleFacade.addRole("security");
        assertTrue(roleFacade.isExistingRole("security"));
    }

    @Test
    void isExistingRole_ReturnsFalseIfNotExists() {
        assertFalse(roleFacade.isExistingRole("notRealRole"));
    }

    @Test
    void getAllTheRoles_ReturnsAllRoleNames() {
        roleFacade.addRole("c");
        roleFacade.addRole("a");

        List<String> allRoles = roleFacade.getAllTheRoles();

//        assertEquals(8, allRoles.size());
        assertTrue(allRoles.contains("c"));
        assertTrue(allRoles.contains("a"));
    }

    @Test
    void CreateRoles_AddsDefaultRoles() {
//        roleFacade.CreateRoles();

        List<String> allRoles = roleFacade.getAllTheRoles();
        assertTrue(allRoles.contains("HR"));
        assertTrue(allRoles.contains("Shift manager"));
        assertTrue(allRoles.contains("storekeeper"));
        assertTrue(allRoles.contains("cashier"));
        assertTrue(allRoles.contains("Transport worker"));

    }
}
