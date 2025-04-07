package Service;

import DomainLayer.BranchBL;
import DomainLayer.ShiftBL;
import DomainLayer.ShiftFacade;
import DomainLayer.Worker;

import java.util.*;

public class ShiftService {
    private ShiftFacade sf;
    public void ShiftService(ShiftFacade shiftFacade){
        sf = shiftFacade;
    }
    private void checkIfDatePassed(Date date){
        Date currDate = new Date();
        if(currDate.after(date)){
            throw new RuntimeException("provided date for shift has already passed");
        }
    }
    public Result<ShiftSL> addShift(Date date, ShiftBL.shiftType whichShift, String branch, Dictionary<String, Integer> howMuchWorkerYouNeed) {
        try{
            checkIfDatePassed(date);
            Enumeration<String> workerTypes = howMuchWorkerYouNeed.keys();
            while(workerTypes.hasMoreElements()){
                String currRole = workerTypes.nextElement();
                if(!(howMuchWorkerYouNeed.get(currRole) > 0))
                    throw new IllegalArgumentException("not legal amount for role:" + howMuchWorkerYouNeed.get(currRole));
            }
            ShiftSL shift = new ShiftSL(sf.addShift(date, whichShift, branch, howMuchWorkerYouNeed));
            return new Result<>(shift);
        } catch(Exception e){
            return new Result<>(e.getMessage());
        }
    }
    public Result<WorkerSL> addInlay(Date date, ShiftBL.shiftType whichShift,String id) {
        try{
            if(!sf.isLoggedIn(id))
                throw new RuntimeException("worker: "+id+" is not logged in, can't use the system");
            checkIfDatePassed(date);
            WorkerSL workerSL = new WorkerSL(sf.addInlay(date, whichShift, id));
            return new Result<WorkerSL>(workerSL);
        } catch(Exception e){
            return new Result<>(e.getMessage());
        }
    }
    public Result<ShiftSL> deleteShift(Date date, ShiftBL.shiftType whichShift, String branch) {
        try{
            ShiftSL shiftSL = new ShiftSL(sf.deleteShift(date, whichShift, branch));
            return new Result<ShiftSL>(shiftSL);
        } catch(Exception e){
            return new Result<>(e.getMessage());
        }
    }
    public Result<List<WorkerSL>> assignWorkers(Date date, ShiftBL.shiftType whichShift, String branch, Dictionary<String, List<String>> workers) {
        try{
            List<Worker> workersAssigned = sf.assignWorkers(date, whichShift, branch, workers);
            List<WorkerSL> workerSLList = new LinkedList<>();
            for (Worker worker: workersAssigned){
                workerSLList.add(new WorkerSL(worker));
            }
            return new Result<List<WorkerSL>>(workerSLList);
        } catch (Exception e){
            return new Result<>(e.getMessage());
        }
    }
    public Result<List<WorkerSL>> SwitchWorker(Date date1, ShiftBL.shiftType whichShift1, String branch1,Date date2, ShiftBL.shiftType whichShift2, String branch2,String id1,String id2) {
        try {
            List<Worker> workers = sf.SwitchWorker(date1, whichShift1, branch1, date2, whichShift2, branch2, id1, id2);
            List<WorkerSL> workerSLList = new LinkedList<>();
            for (Worker worker: workers){
                workerSLList.add(new WorkerSL(worker));
            }
            return new Result<List<WorkerSL>>(workerSLList);
        } catch (Exception e){
            return new Result<>(e.getMessage());
        }
    }
    public Result<WorkerSL> removeWorkerFromShift(Date date, ShiftBL.shiftType whichShift, String branch,String id) {
        try {
            WorkerSL workerSL = new WorkerSL(sf.removeWorkerFromShift(date, whichShift, branch, id));
            return new Result<>(workerSL);
        } catch (Exception e){
            return new Result<>(e.getMessage());
        }
    }
}
