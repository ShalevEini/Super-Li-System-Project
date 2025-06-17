package Worker;

import DomainLayer.Branch.BranchBL;
import DomainLayer.Branch.BranchFacade;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BranchFacadeTest {

    private static BranchFacade branchFacade;

    @BeforeAll
    static void setUp() {
        branchFacade = new BranchFacade();
        branchFacade.DeleteAllTheDate();
        branchFacade.CreateBranch();

    }
    @AfterAll
    static void restore(){
        branchFacade.DeleteAllTheDate();
        branchFacade.CreateBranch();
    }

    @Test
    void test01_addBranch_WhenNewBranch_ShouldAddSuccessfully() {
        BranchBL branch = branchFacade.addBranch("superNew", "123 Main Street");

        assertNotNull(branch);
        assertEquals("superNew", branch.getName());
        assertEquals("123 Main Street", branch.getAddress());

        BranchBL fromMap = branchFacade.getBranch("superNew");
        assertNotNull(fromMap);
        assertEquals(branch, fromMap);
    }

    @Test
    void test02_getBranch_WhenBranchExists_ShouldReturnCorrectBranch() {
        branchFacade.addBranch("superX", "456 Side St");
        BranchBL branch = branchFacade.getBranch("superX");

        assertNotNull(branch);
        assertEquals("superX", branch.getName());
        assertEquals("456 Side St", branch.getAddress());
    }

    @Test
    void test03_getBranch_WhenBranchDoesNotExist_ShouldThrowException() {
        assertThrows(RuntimeException.class, () -> {
            branchFacade.getBranch("nonexistent");
        });
    }
}
