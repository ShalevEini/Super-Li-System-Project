package Service.WorkerMoudle;

import DomainLayer.Branch.BranchBL;
import DomainLayer.Shift.ShiftBL;
import DomainLayer.Shift.ShiftFacade;
import DomainLayer.Worker.Worker;

import java.util.*;

public class ShiftService {
    private ShiftFacade sf;
    public  ShiftService(ShiftFacade shiftFacade){
        sf = shiftFacade;
    }
    private void checkIfDatePassed(Date date){
        Date currDate = new Date();
        if(currDate.after(date)){
            throw new RuntimeException("provided date for shift has already passed");
        }
    }
    public Result<ShiftSL> addShift(Date date, ShiftBL.shiftType whichShift, String branch, Dictionary<String, Integer> howMuchWorkerYouNeed, double HowMuchTimeTheShift) {
        try{
            checkIfDatePassed(date);
            Enumeration<String> workerTypes = howMuchWorkerYouNeed.keys();
            while(workerTypes.hasMoreElements()){
                String currRole = workerTypes.nextElement();
                if(!(howMuchWorkerYouNeed.get(currRole) > 0))
                    throw new IllegalArgumentException("not legal amount for role:" + howMuchWorkerYouNeed.get(currRole));
            }
            ShiftSL shift = new ShiftSL(sf.addShift(date, whichShift, branch, howMuchWorkerYouNeed,HowMuchTimeTheShift));
            return new Result<>(shift);
        } catch(Exception e){
            return new Result<>(e.getMessage());
        }
    }
    public Result<WorkerSL> addInlay(Date date, ShiftBL.shiftType whichShift, String id) {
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
    public Result<WorkerSL> removeWorkerFromShiftTrytoAssignWorker(Date date, ShiftBL.shiftType whichShift, String branch,String id) {
        try {
            WorkerSL workerSL = new WorkerSL(sf.removeWorkerFromShiftTrytoAssignWorker(date, whichShift, branch, id));
            return new Result<>(workerSL);
        } catch (Exception e){
            return new Result<>(e.getMessage());
        }
    }
    public Result<WorkerSL> tryToAssignWorkerToShift(String id, String role, Date date, ShiftBL.shiftType type, String branch){
        try{
            Result<WorkerSL> result = new Result<>(new WorkerSL(sf.tryToAssignWorkerToShift(id, role, date, type, branch)));
            if(result.getErrorMessage()!=null)
                throw new RuntimeException(result.getErrorMessage());
            return result;
        } catch (Exception e){
            return new Result<>(e.getMessage());
        }
    }
    public Result<Boolean> isShiftMeetingCriteria(Date date, ShiftBL.shiftType type, String branch){
        Result<Boolean> result = new Result<>(sf.isShiftMeetingCriteria(date, type, branch));
        if(result.getErrorMessage()!=null)
            throw new RuntimeException(result.getErrorMessage());
        return result;
    }
    public Result<Boolean> deleteWorkersOfShift(Date date, ShiftBL.shiftType type, String branch){
        Result<Boolean> result = new Result<>(sf.deleteWorkersOfShift(date,type, branch));
        if(result.getErrorMessage()!=null)
            throw new RuntimeException(result.getErrorMessage());
        return result;
    }
    public Result<Boolean> didWorkerAddInlay(String id, Date date, String branch , ShiftBL.shiftType type){
        Result<Boolean> result = new Result<>(sf.didWorkerAddInlay(id, date, branch, type));
        if(result.getErrorMessage()!=null)
            throw new RuntimeException(result.getErrorMessage());
        return result;
    }
    public Result<ShiftSL> ViewShift(String id, Date date,ShiftBL.shiftType type){
        try {
            ShiftBL shiftBL= sf.ViewShift(id, date, type);
            ShiftSL shiftSL=new ShiftSL(shiftBL);
            return new Result<>(shiftSL);
        }catch (Exception e){
            return new Result<ShiftSL>(e.getMessage());
        }
    }
    public Result<ShiftSL> ViewShiftHR(Date date,ShiftBL.shiftType type,String branch){
        try {
            ShiftBL shiftBL= sf.ViewShiftHR(date, type,branch);
            ShiftSL shiftSL=new ShiftSL(shiftBL);
            return new Result<>(shiftSL);
        }catch (Exception e){
            return new Result<ShiftSL>(e.getMessage());
        }
    }
    public void CreateExapmle(){
        try {
            sf.CreateExample();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
    public Result<Boolean> submit(Date date,ShiftBL.shiftType type,String branch){
        try {
            sf.submit(branch, date, type);
            return new Result<>(true);
        }catch (Exception e){
            return new Result<>(e.getMessage());
        }
    }
    public Result<Boolean> isSubmit(String branch, Date date, ShiftBL.shiftType shiftType){
        try {
            boolean b= sf.isSubmit(branch, date, shiftType);
            return new Result<>(b);
        }catch (Exception e){
            return new Result<>(e.getMessage());
        }
    }
    public Result<List<WorkerSL>> getAllthePosibleWorker(String branch, Date date, ShiftBL.shiftType shiftType){
        try {
            List<Worker> workersBL=sf.getAllthePosibleWorker(branch,date,shiftType);
            List<WorkerSL> ListWorkerSL=new ArrayList<>();
            for(Worker WorkerBL:workersBL){
                ListWorkerSL.add(new WorkerSL(WorkerBL));
            }
            return new Result<>(ListWorkerSL);
        }catch (Exception e){

            return new Result<>(e.getMessage());

        }
    }
    public Result<List<WorkerSL>> getAllTheWorkerOfTheBranchWhoDidnotSubmitInlay(String branch, Date date, ShiftBL.shiftType shiftType){
        try {
            List<Worker> workersBL=sf.getAllTheWorkerOfTheBranchWhoDidnotSubmitInlay(branch,date,shiftType);
            List<WorkerSL> ListWorkerSL=new ArrayList<>();
            for(Worker WorkerBL:workersBL){
                ListWorkerSL.add(new WorkerSL(WorkerBL));
            }
            return new Result<>(ListWorkerSL);
        }catch (Exception e){

            return new Result<>(e.getMessage());

        }
    }
    public Result<Boolean>  isThereIsStoreKeeper(String branch,Date date,ShiftBL.shiftType type){
        try {
            boolean isStore=sf.isThereIsStoreKeeper(branch,date,type);
            return new Result<>(isStore);
        }catch (Exception e){
            return new Result<>(e.getMessage());

        }
    }
    public void LoadData(){
        try {
            sf.loadData();
        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
    }
    public Result<Map<BranchSL,List<ShiftSL>>> getAllShiftsAsMap(){
        try {
            Map<BranchBL,List<ShiftBL>> shiftBLMap=sf.getAllShiftsAsMap();
            Map<BranchSL,List<ShiftSL>> shiftSLMap=new HashMap<>();
            for(Map.Entry<BranchBL,List<ShiftBL>> entry:shiftBLMap.entrySet()){
                List<ShiftSL> shiftSLList=new ArrayList<>();
                for(ShiftBL shiftBL:entry.getValue()){
                    ShiftSL shiftSL=new ShiftSL(shiftBL);
                    shiftSLList.add(shiftSL);
                }
                shiftSLMap.put(new BranchSL(entry.getKey()),shiftSLList);
            }
            return new Result<>(shiftSLMap);
        }catch (Exception e){
            return new Result<>(e.getMessage());
        }
    }



}
