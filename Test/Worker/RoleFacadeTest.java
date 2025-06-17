package Worker;

import DomainLayer.Role.RoleBL;
import DomainLayer.Role.RoleFacade;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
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
    void test01_addRole_WhenNewRole_ShouldAddSuccessfully() {
        RoleBL role = roleFacade.addRole("cleaner");

        assertNotNull(role);
        assertEquals("cleaner", role.getName());

        RoleBL retrieved = roleFacade.getRole("cleaner");
        assertEquals(role, retrieved);
    }

    @Test
    void test02_addRole_WhenRoleAlreadyExists_ShouldThrowException() {
        roleFacade.addRole("driver");

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            roleFacade.addRole("driver");
        });

        assertEquals("Role already exists", ex.getMessage());
    }

    @Test
    void test03_getRole_WhenRoleExists_ShouldReturnCorrectRole() {
        roleFacade.addRole("manager");
        RoleBL role = roleFacade.getRole("manager");

        assertNotNull(role);
        assertEquals("manager", role.getName());
    }

    @Test
    void test04_getRole_WhenRoleDoesNotExist_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            roleFacade.getRole("unknown");
        });
    }

    @Test
    void test05_isExistingRole_WhenRoleExists_ShouldReturnTrue() {
        roleFacade.addRole("security");
        assertTrue(roleFacade.isExistingRole("security"));
    }

    @Test
    void test06_isExistingRole_WhenRoleDoesNotExist_ShouldReturnFalse() {
        assertFalse(roleFacade.isExistingRole("notRealRole"));
    }

    @Test
    void test07_getAllTheRoles_WhenRolesAdded_ShouldContainNewRoles() {
        roleFacade.addRole("c");
        roleFacade.addRole("a");

        List<String> allRoles = roleFacade.getAllTheRoles();

//        assertEquals(8, allRoles.size());
        assertTrue(allRoles.contains("c"));
        assertTrue(allRoles.contains("a"));
    }

    @Test
    void test08_createRoles_WhenCalled_ShouldInitializeDefaultRoles() {
//        roleFacade.CreateRoles();

        List<String> allRoles = roleFacade.getAllTheRoles();
        assertTrue(allRoles.contains("HR"));
        assertTrue(allRoles.contains("Shift manager"));
        assertTrue(allRoles.contains("storekeeper"));
        assertTrue(allRoles.contains("cashier"));
        assertTrue(allRoles.contains("Transport worker"));

    }
}
