package DomainLayer;

import java.util.*;

public class ShiftFacade {
    private Dictionary<String,Shift> shiftList;
    private  Dictionary<String,inlay> inlayList;
    private  WorkerFacade workerFacade;
    private RoleFacade roleFacade;
    private BranchFacade branchFacade;
    public ShiftFacade(WorkerFacade workerFacade, RoleFacade roleFacade, BranchFacade branchFacade) {
        shiftList = new Hashtable<String,Shift>();
        inlayList=new Hashtable<String,inlay>();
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
