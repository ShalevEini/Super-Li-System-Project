package DomainLayer;

import java.util.ArrayList;
import java.util.Date;
import java.util.Dictionary;
import java.util.List;

public class ShiftFacade {
    private List<Shift> shiftList;
    private  WorkerFacade workerFacade;
    private RoleFacade roleFacade;
    private BranchFacade branchFacade;
    public ShiftFacade(WorkerFacade workerFacade, RoleFacade roleFacade, BranchFacade branchFacade) {
        shiftList = new ArrayList<Shift>();
        this.workerFacade = workerFacade;
        this.roleFacade = roleFacade;
        this.branchFacade = branchFacade;
    }
    public boolean addShift(Date date, int whichShift, String branch, Dictionary<String, String> howMuchWorkerYouNeed) {

    }
    public boolean addInlay(Date date, int whichShift, String branch,String id) {

    }
    public boolean deleteShift(Date date, int whichShift, String branch) {

    }
    public boolean seeWhoCanWorkInTheShift(Date date, int whichShift, String branch) {

    }
    public boolean assignWorker(Date date, int whichShift, String branch, Dictionary<String, List<String>> workers) {

    }
    public boolean SwitchWorker(Date date1, int whichShift1, String branch1,Date date2, int whichShift2, String branch3,String id1,String id2) {

    }
    public  boolean removeWorkerFromShift(Date date, int whichShift, String branch,String id) {

    }
}
