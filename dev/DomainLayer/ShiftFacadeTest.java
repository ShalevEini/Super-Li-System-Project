package DomainLayer;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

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
        restore();


    }
    @AfterAll
    static void restore(){
        workerFacade.DeleteAllTheData();
        shiftFacade.DeleteAllTheData();
        workerFacade.LoadDefultData();
        workerFacade.CreateExapmle();
        shiftFacade.CreateExample();
    }
    @BeforeEach
    void setUpEach() {
        workerFacade.logout();
    }

    @Test
    public void addInlayNotSameDatehNeedError(){
        workerFacade.login("2","2");
        Calendar cal = Calendar.getInstance();
        cal.set(2026, Calendar.MAY, 2, 0, 0, 0);
        cal.set(Calendar.MILLISECOND, 0);
        Date date = cal.getTime();
        Exception exception = assertThrows(RuntimeException.class, () -> {
            shiftFacade.addInlay(date, ShiftBL.shiftType.Day, "2");
        });
        String actualMessage = exception.getMessage();
        assertNotNull(actualMessage);
        assertTrue(actualMessage.matches(".*shift not found with date:.*and type: Day.*"));

    }
    @Test
    public void addInlayWork(){
        workerFacade.login("3","3");
        Calendar cal = Calendar.getInstance();
        cal.set(2026, Calendar.MAY, 30, 0, 0, 0);
        cal.set(Calendar.MILLISECOND, 0);
        Date date = cal.getTime();

        Worker worker= shiftFacade.addInlay(date, ShiftBL.shiftType.Day,"3");
        BranchBL branchBL=branchFacade.getBranch("super1");
        ShiftBL shiftBL=shiftFacade.searchForShifts(branchBL,date,ShiftBL.shiftType.Day);
        List<String> workerWhoSubmitInlay=shiftBL.getPotentialWorkers();
        assertTrue(workerWhoSubmitInlay.contains("3"));
        assertEquals(worker.getId(),"3");
    }
    @Test
    public void addShiftWork(){
        Dictionary<String, Integer> requirements = new Hashtable<>();
        requirements.put("storekeeper",1);
        requirements.put("cashier", 2);
        Date date = new Date();
       ShiftBL shiftBL=  shiftFacade.addShift(date, ShiftBL.shiftType.Night, "super1", requirements, 3);
       assertEquals(shiftBL.getPotentialWorkers().size(),0);
       assertEquals(0, shiftBL.getWorkers().size());
       assertEquals(shiftBL.getWhichShift(),ShiftBL.shiftType.Night);
       assertEquals(shiftBL.getDate(),date);
       assertEquals(shiftBL.getBranch().getName(),"super1");
       assertEquals(shiftBL.getHowMuchTimeTheShift(),3);

        BranchBL branchBL = branchFacade.getBranch("super1");
        ShiftBL found = assertDoesNotThrow(() ->
                shiftFacade.searchForShifts(branchBL, date, ShiftBL.shiftType.Night)
        );
        assertEquals(found.getDate(), date);
        assertEquals(found.getWhichShift(), ShiftBL.shiftType.Night);

    }
    @Test
    public void deleteShiftWork() {
        Dictionary<String, Integer> requirements = new Hashtable<>();
        requirements.put("storekeeper", 1);
        requirements.put("cashier", 2);

        Calendar cal = Calendar.getInstance();
        cal.set(2026, Calendar.JUNE, 30, 0, 0, 0);
        cal.set(Calendar.MILLISECOND, 0);
        Date date = cal.getTime();

        shiftFacade.addShift(date, ShiftBL.shiftType.Night, "super1", requirements, 3);
        shiftFacade.deleteShift(date, ShiftBL.shiftType.Night, "super1");

        BranchBL branchBL = branchFacade.getBranch("super1");

        Exception exception = assertThrows(RuntimeException.class, () -> {
            shiftFacade.searchForShifts(branchBL, date, ShiftBL.shiftType.Night);
        });
        assertTrue(exception.getMessage().contains("shift not found"));
    }
    @Test
    public void SwitchWorkersWork(){
        Date date1 = new Date(2026 - 1900, 4, 18, 12, 0);
        Date date2 = new Date(2026 - 1900, 4, 18, 22, 0);

        ShiftBL.shiftType whichShift1=ShiftBL.shiftType.Day;
        ShiftBL.shiftType whichShift2=ShiftBL.shiftType.Night;


        shiftFacade.SwitchWorker(date1,whichShift1,"super1",date2,whichShift2,"super1","4","8");
        BranchBL branchBL = branchFacade.getBranch("super1");
        ShiftBL shiftBL1=shiftFacade.searchForShifts(branchBL,date1,whichShift1);
        ShiftBL shiftBL2=shiftFacade.searchForShifts(branchBL,date2,whichShift2);
        Worker worker1=workerFacade.getWorker("4");
        Worker worker2=workerFacade.getWorker("8");
        assertFalse(shiftBL1.existsInShift(worker1));
        assertFalse(shiftBL2.existsInShift(worker2));
        assertTrue(shiftBL2.existsInShift(worker1));
        assertTrue(shiftBL1.existsInShift(worker2));


    }
    @Test
    public void removeWorkerWork(){//shift not submitted, no shift manager, but this class doesnt check this
        Date date = new Date(2026 - 1900, 4, 19, 12, 0);
        shiftFacade.removeWorkerFromShift(date, ShiftBL.shiftType.Night,"super1","10");
        BranchBL branchBL = branchFacade.getBranch("super1");
        ShiftBL shiftBL=shiftFacade.searchForShifts(branchBL,date, ShiftBL.shiftType.Night);
        Worker worker=workerFacade.getWorker("10");
        assertFalse(shiftBL.existsInShift(worker));


    }
    @Test
    public void removeWorkerWorkNotWorkNoMinimum(){
        Date date = new Date(2026 - 1900, 4, 19, 12, 0);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            shiftFacade.removeWorkerFromShift(date, ShiftBL.shiftType.Night,"super1","2");
        });
        assertEquals("you cannot remove the worker since without him there won't be enough mandatory workers of role: Shift manager", exception.getMessage());
        BranchBL branchBL = branchFacade.getBranch("super1");
        ShiftBL shiftBL=shiftFacade.searchForShifts(branchBL,date, ShiftBL.shiftType.Night);
        Worker worker=workerFacade.getWorker("2");
        assertTrue(shiftBL.existsInShift(worker));
    }
    @Test
    public void tryToAssignWorkerToShiftWork(){
        Date date = new Date(2026 - 1900, 4, 20, 12, 0);
        ShiftBL.shiftType whichShift1=ShiftBL.shiftType.Night;
        String branch="super1";
        shiftFacade.tryToAssignWorkerToShift("10","Transport worker",date,whichShift1,branch);
        BranchBL branchBL = branchFacade.getBranch("super1");
        ShiftBL shiftBL=shiftFacade.searchForShifts(branchBL,date, whichShift1);
        Worker worker=workerFacade.getWorker("10");
        assertTrue(shiftBL.existsInShift(worker));

    }
    @Test
    public void isShiftMeetingCriteriaWork(){
        Date date = new Date(2026 - 1900, 4, 30, 12, 0);
        ShiftBL.shiftType whichShift1=ShiftBL.shiftType.Day;
        String branch="super1";
        shiftFacade.tryToAssignWorkerToShift("10","Transport worker",date,whichShift1,branch);
        assertFalse(shiftFacade.isShiftMeetingCriteria(date,whichShift1,branch));
        shiftFacade.tryToAssignWorkerToShift("2","Shift manager",date,whichShift1,branch);
        assertTrue(shiftFacade.isShiftMeetingCriteria(date,whichShift1,branch));
    }
    @Test
    public void isShiftMeetingCriteriaFailNonExistingAlwaysRequiredShiftManager(){
        Date date = new Date(2026 - 1900, 4, 30, 12, 0);
        ShiftBL.shiftType whichShift1=ShiftBL.shiftType.Day;
        String branch="super1";
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            shiftFacade.tryToAssignWorkerToShift("3","Transport worker",date,whichShift1,branch);
        });
        assertEquals(exception.getMessage(),"worker: 3 doesnt have the role required");
    }
    @Test
    public void removeWorkerAndAddWorker(){
        Date date = new Date(2026 - 1900, 4, 21, 12, 0);
        shiftFacade.removeWorkerFromShift(date, ShiftBL.shiftType.Night,"super1","3");
        BranchBL branchBL = branchFacade.getBranch("super1");
        ShiftBL shiftBL=shiftFacade.searchForShifts(branchBL,date, ShiftBL.shiftType.Night);
        Worker worker=workerFacade.getWorker("3");
        assertFalse(shiftBL.existsInShift(worker));
        shiftFacade.tryToAssignWorkerToShift("3","storekeeper",date,ShiftBL.shiftType.Night,"super1");
        ShiftBL shiftBL1=shiftFacade.searchForShifts(branchBL,date, ShiftBL.shiftType.Night);
        assertTrue(shiftBL1.existsInShift(worker));
    }
    @Test
    public void getShift(){
        Date date = new Date(2026 - 1900, 4, 21, 12, 0);
        ShiftBL.shiftType whichShift1=ShiftBL.shiftType.Night;
        String branch="super1";
        BranchBL branchBL = branchFacade.getBranch("super1");
        ShiftBL shiftBL=shiftFacade.searchForShifts(branchBL,date, whichShift1);
        Worker worker=workerFacade.getWorker("2");
        assertTrue(shiftBL.existsInShift(worker));
    }
    @Test
    public void CreateShiftAndAddWorker(){
        Dictionary<String, Integer> requirements = new Hashtable<>();
        ShiftBL.shiftType whichShift1=ShiftBL.shiftType.Day;
        Date date = new Date(2026 - 1900, 4, 29, 12, 0);
        String branch="super1";
        ShiftBL shiftBL=  shiftFacade.addShift(date, whichShift1, "super1", requirements, 7);
        shiftFacade.tryToAssignWorkerToShift("2","Shift manager",date,whichShift1,"super1");
        BranchBL branchBL = branchFacade.getBranch("super1");
        ShiftBL shiftBL1=shiftFacade.searchForShifts(branchBL,date, whichShift1);
        Worker worker=workerFacade.getWorker("2");
        assertTrue(shiftBL1.existsInShift(worker));
    }
    @Test
    public void CreateShiftAndRemoveWorker(){
        Dictionary<String, Integer> requirements = new Hashtable<>();
        ShiftBL.shiftType whichShift1=ShiftBL.shiftType.Day;
        Date date = new Date(2026 - 1900, 4, 28, 12, 0);
        String branch="super1";
        ShiftBL shiftBL=  shiftFacade.addShift(date, whichShift1, "super1", requirements, 7);
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            shiftFacade.removeWorkerFromShift(date,whichShift1,branch,"2");
        });
        assertEquals(exception.getMessage(),"you can only remove worker from a submitted shift");

    }
    @Test
    public void CreateShiftAndAddWorkerAndRemoveHim(){
        Dictionary<String, Integer> requirements = new Hashtable<>();
        ShiftBL.shiftType whichShift1=ShiftBL.shiftType.Day;
        Date date = new Date(2026 - 1900, 4, 27, 12, 0);
        String branch="super1";
        ShiftBL shiftBL=  shiftFacade.addShift(date, whichShift1, "super1", requirements, 7);
        shiftFacade.tryToAssignWorkerToShift("2","Shift manager",date,whichShift1,"super1");
        shiftFacade.tryToAssignWorkerToShift("3","storekeeper",date,whichShift1,"super1");

        shiftFacade.removeWorkerFromShift(date,whichShift1,branch,"3");
        BranchBL branchBL = branchFacade.getBranch("super1");
        ShiftBL shiftBL1=shiftFacade.searchForShifts(branchBL,date, whichShift1);
        Worker worker=workerFacade.getWorker("3");
        assertFalse(shiftBL1.existsInShift(worker));
    }
}
