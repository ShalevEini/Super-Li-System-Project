package DomainLayer;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ShiftFacadeTest {
    private ShiftFacade shiftFacade;
    private WorkerFacade workerFacade;
    @BeforeEach
    void setUp() {
        BranchFacade branchFacade = new BranchFacade();
        RoleFacade roleFacade = new RoleFacade();
        workerFacade = new WorkerFacade(branchFacade, roleFacade);
        shiftFacade = new ShiftFacade(workerFacade, roleFacade, branchFacade);
        shiftFacade.CreateExample();
    }

    @Test
    public void addInlayNotSameDatehNeedError(){
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            workerFacade.login("1", "1");
            workerFacade.addWorker("101", "Roi", "super1", "BankName", "BankBranch", "123", 4000.0,
                            "Full-Time", List.of("storekeeper"), "password123");
            Calendar cal1 = Calendar.getInstance();
            cal1.set(2024, Calendar.FEBRUARY, 2, 0, 0, 0);
            cal1.set(Calendar.MILLISECOND, 0);
            shiftFacade.addInlay(cal1.getTime(), ShiftBL.shiftType.Night, "101");
        });
        assertEquals("shift not found with date: Fri Feb 02 00:00:00 IST 2024 and type: Night", exception.getMessage());
    }
    @Test
    public void addInlayWork(){
        workerFacade.login("1", "1");
        workerFacade.addWorker("101", "Roi", "super1", "BankName", "BankBranch", "123", 4000.0,
                "Full-Time", List.of("storekeeper"), "password123");
        Calendar cal1 = Calendar.getInstance();
        cal1.set(2024, Calendar.FEBRUARY, 1, 0, 0, 0);
        cal1.set(Calendar.MILLISECOND, 0);
        assertEquals(workerFacade.getWorker("101"), shiftFacade.addInlay(cal1.getTime(), ShiftBL.shiftType.Night, "101"));
    }

}
