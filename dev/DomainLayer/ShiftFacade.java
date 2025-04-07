package DomainLayer;

import java.util.*;

public class ShiftFacade {
    private Dictionary<BranchBL,List<ShiftBL>> shiftList;
    private  WorkerFacade workerFacade;
    private RoleFacade roleFacade;
    private BranchFacade branchFacade;
    public ShiftFacade(WorkerFacade workerFacade, RoleFacade roleFacade, BranchFacade branchFacade) {
        shiftList = new Hashtable<>();
        this.workerFacade = workerFacade;
        this.roleFacade = roleFacade;
        this.branchFacade = branchFacade;
    }
    private void checkIfDatePassed(Date date){
        Date currDate = new Date();
        if(currDate.after(date)){
            throw new RuntimeException("provided date for shift has already passed");
        }
    }
    private ShiftBL searchForShifts(BranchBL branch, Date date, ShiftBL.shiftType shiftType){
        boolean found = false;
        ShiftBL toReturn = null;
        List<ShiftBL> shiftsToSearch = shiftList.get(branch);
        for(ShiftBL shift: shiftsToSearch){
            if(shift.getDate().equals(date) && shift.getWhichShift().equals(shiftType)){
                toReturn = shift;
                found = true;
                break;
            }
        }
        if(!found)
            throw new RuntimeException("shift not found with date: "+date+" and type: "+shiftType);
        return toReturn;
    }
    public ShiftBL addShift(Date date, ShiftBL.shiftType whichShift, String branch, Dictionary<String, Integer> howMuchWorkerYouNeed) {
        BranchBL currBranch = branchFacade.getBranch(branch);
        Enumeration<String> workerTypes = howMuchWorkerYouNeed.keys();
        while(workerTypes.hasMoreElements()){
            String currRole = workerTypes.nextElement();
            if(!roleFacade.isExistingRole(currRole)){
                throw new IllegalArgumentException("non existing role:"+ currRole);
            }
        }
        Dictionary<String, List<String>> workers = new Hashtable<>();
        ShiftBL newShift = new ShiftBL(workers, date, whichShift, currBranch, howMuchWorkerYouNeed);
        if(shiftList.get(currBranch)==null) {
            List<ShiftBL> shifts = new LinkedList<>();
            shiftList.put(currBranch, shifts);
        }
        shiftList.get(currBranch).add(newShift);
        return newShift;
    }
    public Worker addInlay(Date date, ShiftBL.shiftType whichShift,String id) {
        ShiftBL shift = searchForShifts(workerFacade.getBranch(id),date,whichShift);
        shift.addWorker(workerFacade.getWorker(id));
        return workerFacade.getWorker(id);
    }
    public ShiftBL deleteShift(Date date, ShiftBL.shiftType whichShift, String branch) {
        BranchBL currBranch = branchFacade.getBranch(branch);
        List<ShiftBL> shiftsToSearch = shiftList.get(currBranch);
        boolean deleted = false;
        for(ShiftBL shift: shiftsToSearch){
            if(shift.getDate().equals(date) && shift.getWhichShift().equals(whichShift)){
                if(shift.WasTheShiftSubmitted() && shift.isShiftEmpty())//cannot remove a shift once workers were assigned to it
                    throw new RuntimeException("cannot remove a shift once submitted");
                shiftsToSearch.remove(shift);//i want unit test to see if it works
                return shift;
            }
        }
        throw new RuntimeException("unable to delete shift");
    }
    public List<String> seeWhoCanWorkInTheShift(Date date, ShiftBL.shiftType whichShift, String branch) {
        BranchBL currBranch = branchFacade.getBranch(branch);
        ShiftBL shift = searchForShifts(currBranch, date, whichShift);
        return shift.getUniqueWorkers();
    }
    public List<Worker> assignWorkers(Date date, ShiftBL.shiftType whichShift, String branch, Dictionary<String, List<String>> workers) {
        BranchBL currBranch = branchFacade.getBranch(branch);
        ShiftBL shift = searchForShifts(currBranch, date, whichShift);
        shift.assignWorkers(workers);
        shift.submitShift();
        List<Worker> workers1 = new LinkedList<>();
        for(String id: shift.getUniqueWorkers()){
            workers1.add(workerFacade.getWorker(id));
        }
        return workers1;
    }
    public List<Worker> SwitchWorker(Date date1, ShiftBL.shiftType whichShift1, String branch1, Date date2, ShiftBL.shiftType whichShift2, String branch2, String id1, String id2) {
        BranchBL currBranch1 = branchFacade.getBranch(branch1);
        ShiftBL shift1 = searchForShifts(currBranch1, date1, whichShift1);
        Worker worker1 = workerFacade.getWorker(id1);
        removeWorkerFromShift(date1,whichShift1,branch1,id1);

        BranchBL currBranch2 = branchFacade.getBranch(branch2);
        ShiftBL shift2 = searchForShifts(currBranch2, date2, whichShift2);
        Worker worker2 = workerFacade.getWorker(id2);
        removeWorkerFromShift(date2,whichShift2,branch2,id2);
        if(!shift1.getWorkerRoleInShift(worker1).equals(shift2.getWorkerRoleInShift(worker2)))
            throw new RuntimeException("you can only switch worker shifts if they have the same role in the shift");
        shift1.addWorker(worker2);
        shift2.addWorker(worker1);
        List<Worker> result = new LinkedList<>();
        result.add(worker1);
        result.add(worker2);
        return result;
    }
    public Worker removeWorkerFromShift(Date date, ShiftBL.shiftType whichShift, String branch,String id) {
        BranchBL currBranch = branchFacade.getBranch(branch);
        ShiftBL shift = searchForShifts(currBranch, date, whichShift);
        if(!shift.WasTheShiftSubmitted())
            throw new RuntimeException("you can only remove worker from a submitted shift");
        shift.removeWorker(workerFacade.getWorker(id));
        return workerFacade.getWorker(id);

    }
    public boolean isLoggedIn(String id){
        return workerFacade.isLoggedIn(id);
    }
}
