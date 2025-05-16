package DomainLayer;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ShiftFacadeTest {
    private static ShiftFacade shiftFacade;
    private static WorkerFacade workerFacade;
    private static BranchFacade branchFacade;
    private static RoleFacade roleFacade;
    @BeforeAll
    static void setUp() {
        branchFacade = new BranchFacade();
        roleFacade = new RoleFacade();
        workerFacade = new WorkerFacade(branchFacade, roleFacade);
        shiftFacade = new ShiftFacade(workerFacade, roleFacade, branchFacade);
        workerFacade.DeleteAllTheData();
        workerFacade.LoadDefultData();
        workerFacade.CreateExapmle();


    }
    @AfterAll
    static void restore(){
        workerFacade.DeleteAllTheData();
        shiftFacade=new ShiftFacade(workerFacade,roleFacade,branchFacade);
        workerFacade.LoadDefultData();
        workerFacade.CreateExapmle();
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
        cal1.set(2025, Calendar.MAY, 12, 12, 0, 0);
        cal1.set(Calendar.MILLISECOND, 0);
        assertEquals(workerFacade.getWorker("101"), shiftFacade.addInlay(cal1.getTime(), ShiftBL.shiftType.Night, "101"));
    }
    @Test
    public void addShiftWork(){
        Dictionary<String, Integer> requirements = new Hashtable<>();
        requirements.put("storekeeper",1);
        requirements.put("cashier", 2);
        shiftFacade.addShift(new Date(), ShiftBL.shiftType.Night, "super1", requirements, 3);
    }
    @Test
    public void deleteShiftWork(){
        Calendar cal1 = Calendar.getInstance();
        cal1.set(2025, Calendar.MAY, 12, 12, 0, 0);
        cal1.set(Calendar.MILLISECOND, 0);
        shiftFacade.deleteShift(cal1.getTime(), ShiftBL.shiftType.Day, "super1");
    }
    @Test
    public void SwitchWorkersWork(){
        Calendar cal1 = Calendar.getInstance();
        cal1.set(2025, Calendar.MAY, 12, 12, 0, 0);
        cal1.set(Calendar.MILLISECOND, 0);
        ShiftBL shift1 = shiftFacade.searchForShifts(workerFacade.getBranchFacade().getBranch("super1"), cal1.getTime(), ShiftBL.shiftType.Night);
        Calendar cal2 = Calendar.getInstance();
        cal2.set(2025, Calendar.MAY, 12, 12, 0, 0);
        cal2.set(Calendar.MILLISECOND, 0);
        ShiftBL shift2 = shiftFacade.searchForShifts(workerFacade.getBranchFacade().getBranch("super1"), cal2.getTime(), ShiftBL.shiftType.Day);
        shift1.addWorker(workerFacade.getWorker("3"), "storekeeper");
        shift2.addWorker(workerFacade.getWorker("4"), "storekeeper");
        shiftFacade.SwitchWorker(cal1.getTime(), ShiftBL.shiftType.Night, "super1", cal2.getTime(), ShiftBL.shiftType.Day, "super1", "3", "4");
    }
    @Test
    public void removeWorkerWork(){//shift not submitted, no shift manager, but this class doesnt check this
        Calendar cal1 = Calendar.getInstance();
        cal1.set(2025, Calendar.MAY, 12, 12, 0, 0);
        cal1.set(Calendar.MILLISECOND, 0);
        ShiftBL shift2 = shiftFacade.searchForShifts(workerFacade.getBranchFacade().getBranch("super1"), cal1.getTime(), ShiftBL.shiftType.Day);
        shift2.addWorker(workerFacade.getWorker("3"), "storekeeper");
        shiftFacade.removeWorkerFromShift(cal1.getTime(), ShiftBL.shiftType.Day, "super1", "3");
    }
    @Test
    public void removeWorkerWorkNotWorkNoMinimum(){
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            Calendar cal1 = Calendar.getInstance();
            cal1.set(2025, Calendar.MAY, 12, 12, 0, 0);
            cal1.set(Calendar.MILLISECOND, 0);
            ShiftBL shift1 = shiftFacade.searchForShifts(workerFacade.getBranchFacade().getBranch("super1"), cal1.getTime(), ShiftBL.shiftType.Night);
            shift1.addWorker(workerFacade.getWorker("3"), "storekeeper");
            shiftFacade.removeWorkerFromShift(cal1.getTime(), ShiftBL.shiftType.Night, "super1", "3");
        });
        assertEquals("you cannot remove the worker since without him there won't be enough mandatory workers of role: storekeeper", exception.getMessage());
    }
    @Test
    public void tryToAssignWorkerToShiftWork(){
        Calendar cal1 = Calendar.getInstance();
        cal1.set(2025, Calendar.MAY, 12, 12, 0, 0);
        cal1.set(Calendar.MILLISECOND, 0);
        shiftFacade.tryToAssignWorkerToShift("3", "storekeeper", cal1.getTime(), ShiftBL.shiftType.Night, "super1");
    }
    @Test
    public void isShiftMeetingCriteriaWork(){
        Calendar cal1 = Calendar.getInstance();
        cal1.set(2025, Calendar.MAY, 12, 12, 0, 0);
        cal1.set(Calendar.MILLISECOND, 0);
        shiftFacade.tryToAssignWorkerToShift("3", "storekeeper", cal1.getTime(), ShiftBL.shiftType.Night, "super1");
        shiftFacade.tryToAssignWorkerToShift("2", "Shift manager", cal1.getTime(), ShiftBL.shiftType.Night, "super1");
        assertEquals(true, shiftFacade.isShiftMeetingCriteria(cal1.getTime(), ShiftBL.shiftType.Night, "super1"));
    }
    @Test
    public void isShiftMeetingCriteriaFailNonExistingAlwaysRequiredShiftManager(){
        Calendar cal1 = Calendar.getInstance();
        cal1.set(2025, Calendar.MAY, 12, 12, 0, 0);
        cal1.set(Calendar.MILLISECOND, 0);
        shiftFacade.tryToAssignWorkerToShift("3", "storekeeper", cal1.getTime(), ShiftBL.shiftType.Night, "super1");
        assertEquals(false, shiftFacade.isShiftMeetingCriteria(cal1.getTime(), ShiftBL.shiftType.Night, "super1"));
    }
}
