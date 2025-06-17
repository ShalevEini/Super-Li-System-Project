package DomainLayer.Shift;

import DTO.ShiftDTO;
import DTO.ShiftRoleDTO;
import DTO.ShiftWorkerDTO;
import DTO.potentialWorkersDTO;
import DataAccessLayer.Shift.*;
import DomainLayer.RepositoryImp;
import DomainLayer.Worker.Worker;
import DomainLayer.Worker.WorkerFacade;
import DomainLayer.Branch.BranchBL;
import DomainLayer.Branch.BranchFacade;
import DomainLayer.Role.RoleFacade;

import java.util.*;

public class ShiftFacade {
    private Dictionary<BranchBL,List<ShiftBL>> shiftList;
    private WorkerFacade workerFacade;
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


    public ShiftBL searchForShifts(BranchBL branch, Date date, ShiftBL.shiftType shiftType){
        boolean found = false;
        ShiftBL toReturn = null;
        List<ShiftBL> shiftsToSearch = shiftList.get(branch);
        if(shiftsToSearch == null){
            throw new RuntimeException("there is no shift in this branch: "+branch.getName());
        }
        for(ShiftBL shift: shiftsToSearch){
            if(isSameDay(shift.getDate(),date) && shift.getWhichShift().equals(shiftType)){
                toReturn = shift;
                found = true;
                break;
            }
        }
        if(!found)
            throw new RuntimeException("shift not found with date: "+date+"  type: "+shiftType+" and branch: "+ branch.getName());
        return toReturn;
    }


    public ShiftBL addShift(Date date, ShiftBL.shiftType whichShift, String branch, Dictionary<String, Integer> howMuchWorkerYouNeed,double HowMuchTimeTheShift) {
        checkIfDatePassed(date);
        BranchBL currBranch = branchFacade.getBranch(branch);
        Enumeration<String> workerTypes = howMuchWorkerYouNeed.keys();
        boolean hasShiftManager = false;
        boolean isGood=true;
        try{
            searchForShifts(currBranch, date, whichShift);
            isGood=false;
        } catch (Exception ignored){
        }
        if(!isGood){
            throw new RuntimeException("already exist in the date with same type");

        }
        if(HowMuchTimeTheShift<=0){
            throw new RuntimeException("the length of the shift is not legal");
        }
        while(workerTypes.hasMoreElements()){
            String currRole = workerTypes.nextElement();
            if(!roleFacade.isExistingRole(currRole)){
                throw new IllegalArgumentException("non existing role:"+ currRole);
            }
            if(!hasShiftManager)
                hasShiftManager = currRole.equals("Shift manager");
        }
        if(!hasShiftManager){
            howMuchWorkerYouNeed.put("Shift manager", 1);//each shift needs at least 1
        }
        Dictionary<String, List<String>> workers = new Hashtable<>();
        ShiftBL newShift = new ShiftBL(workers, date, whichShift, currBranch, howMuchWorkerYouNeed,HowMuchTimeTheShift);
        if(shiftList.get(currBranch)==null) {
            List<ShiftBL> shifts = new LinkedList<>();
            shiftList.put(currBranch, shifts);
        }
        shiftList.get(currBranch).add(newShift);
        return newShift;
    }
    public Worker addInlay(Date date, ShiftBL.shiftType whichShift, String id) {
        ShiftBL shift = searchForShifts(workerFacade.getBranch(id),date,whichShift);
        Date currNow = new Date();
        Calendar cal1 = Calendar.getInstance();
        cal1.setTime(shift.getDate());
        cal1.set(cal1.get(Calendar.YEAR), cal1.get(Calendar.MONTH), cal1.get(Calendar.DATE), 16, 0, 0);
        cal1.set(Calendar.MILLISECOND, 0);
        cal1.add(Calendar.DATE, -7);//for this week's shift, submit until 16:00 thursday week before
        int currentDayOfWeek = cal1.get(Calendar.DAY_OF_WEEK);
        if(currentDayOfWeek > Calendar.THURSDAY) {
            int daysToRemove = currentDayOfWeek - Calendar.THURSDAY;
            cal1.add(Calendar.DAY_OF_MONTH, -daysToRemove);
        } else{
            int daysToAdd = (Calendar.THURSDAY - currentDayOfWeek);
            cal1.add(Calendar.DAY_OF_MONTH, daysToAdd);
        }
        if(currNow.after(cal1.getTime()))
            throw new RuntimeException("you cannot add inlay after 16:00 thursday of week before");
        if(workerFacade.isWorkerFired(id)){
            throw new RuntimeException("worker is already fired: "+id);
        }
        shift.addPotentialWorker(workerFacade.getWorker(id));
        return workerFacade.getWorker(id);
    }
    public ShiftBL deleteShift(Date date, ShiftBL.shiftType whichShift, String branch) {
        BranchBL currBranch = branchFacade.getBranch(branch);
        List<ShiftBL> shiftsToSearch = shiftList.get(currBranch);
        for(ShiftBL shift: shiftsToSearch){
            if(isSameDay(date,shift.getDate()) && shift.getWhichShift().equals(whichShift)){
                if(shift.WasTheShiftSubmitted())//cannot remove a shift once workers were assigned to it
                    throw new RuntimeException("cannot remove a shift once submitted");
                shift.deleteTheShift();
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
    public List<Worker> SwitchWorker(Date date1, ShiftBL.shiftType whichShift1, String branch1, Date date2, ShiftBL.shiftType whichShift2, String branch2, String id1, String id2) {
//        checkIfDatePassed(date1);

        BranchBL currBranch1 = branchFacade.getBranch(branch1);
        ShiftBL shift1 = searchForShifts(currBranch1, date1, whichShift1);
        Worker worker1 = workerFacade.getWorker(id1);
        String role2 =shift1.getWorkerRoleInShift(worker1);
//        checkIfDatePassed(date2);
        BranchBL currBranch2 = branchFacade.getBranch(branch2);
        ShiftBL shift2 = searchForShifts(currBranch2, date2, whichShift2);
        Worker worker2 = workerFacade.getWorker(id2);
        String role1=shift2.getWorkerRoleInShift(worker2);


        if(!(branch1.equals(branch2)))
            throw new RuntimeException("workers are assigned to only one branch - so you can't switch workers of different branches");
        if(shift1.getDate().equals(shift2.getDate()) && shift1.getWhichShift().equals(shift2.getWhichShift()))
            throw new RuntimeException("both shifts are equal - cannot switch workers in the same shifts");
        if(!shift1.getWorkerRoleInShift(worker1).equals(shift2.getWorkerRoleInShift(worker2)))
            throw new RuntimeException("you can only switch worker shifts if they have the same role in the shift");
        shift1.addWorker(worker2, role1);
        try {
            shift2.addWorker(worker1, role2);//if adding the 2nd doesnt work, cancel the addition of the first
        } catch(Exception e) {
            removeWorkerFromShift(date1, whichShift1, branch1, id2);//cancel all changes till now
            throw new RuntimeException(e.getMessage());
        }
        //succesfully added both
        try{
            removeWorkerFromShift(date2,whichShift2,branch2,id2);
        } catch (Exception e){
            removeWorkerFromShift(date1, whichShift1, branch1, id2);
            removeWorkerFromShift(date2, whichShift2, branch2, id1);
            throw new RuntimeException(e.getMessage());
        }
        try{
            removeWorkerFromShift(date1,whichShift1,branch1,id1);
        } catch(Exception e) {//in this exception all previous changes should be cancelled
            shift2.addWorker(worker2, role2);
            removeWorkerFromShift(date1, whichShift1, branch1, id2);
            removeWorkerFromShift(date2, whichShift2, branch2, id1);
            throw new RuntimeException(e.getMessage());
        }
        List<Worker> result = new LinkedList<>();
        result.add(worker1);
        result.add(worker2);
        return result;
    }
    public Worker removeWorkerFromShift(Date date, ShiftBL.shiftType whichShift, String branch,String id) {
//        checkIfDatePassed(date);
        BranchBL currBranch = branchFacade.getBranch(branch);
        ShiftBL shift = searchForShifts(currBranch, date, whichShift);
        if(!shift.WasTheShiftSubmitted())
            throw new RuntimeException("you can only remove worker from a submitted shift");
        if(workerFacade.isWorkerFired(id)){
            throw new RuntimeException("worker is already fired: "+id);
        }
        shift.removeWorker(workerFacade.getWorker(id));
        return workerFacade.getWorker(id);

    }
    public boolean isLoggedIn(String id){
        return workerFacade.isLoggedIn(id);
    }
    public Worker removeWorkerFromShiftTrytoAssignWorker(Date date, ShiftBL.shiftType whichShift, String branch,String id) {
        BranchBL currBranch = branchFacade.getBranch(branch);
        ShiftBL shift = searchForShifts(currBranch, date, whichShift);
        if(workerFacade.isWorkerFired(id)){
            throw new RuntimeException("worker is already fired: "+id);
        }
        shift.removeWorkerForSwitch(workerFacade.getWorker(id));
        return workerFacade.getWorker(id);
    }
    public Worker tryToAssignWorkerToShift(String id, String role, Date date, ShiftBL.shiftType type, String branch){
        checkIfDatePassed(date);
        BranchBL currBranch = branchFacade.getBranch(branch);
        roleFacade.getRole(role);
        ShiftBL shift = searchForShifts(currBranch, date, type);
        if(workerFacade.isWorkerFired(id)){
            throw new RuntimeException("worker is already fired: "+id);
        }
        shift.addWorker(workerFacade.getWorker(id), role);
        return workerFacade.getWorker(id);
    }
    public boolean isShiftMeetingCriteria(Date date, ShiftBL.shiftType type, String branch){
        try {
            ShiftBL shiftBL = searchForShifts(branchFacade.getBranch(branch), date, type);
            return shiftBL.isShiftMeetingCriteria();
        } catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
    }
    public boolean deleteWorkersOfShift(Date date, ShiftBL.shiftType type, String branch){
        ShiftBL shiftBL = searchForShifts(branchFacade.getBranch(branch), date, type);
        shiftBL.deleteWorkersOfShift();
        return true;
    }
    public boolean didWorkerAddInlay(String id, Date date, String branch , ShiftBL.shiftType type){
        workerFacade.getWorker(id);
        ShiftBL shiftBL = searchForShifts(branchFacade.getBranch(branch), date, type);
        return shiftBL.didWorkerAddInlay(id);
    }
    public ShiftBL ViewShift(String id, Date date,ShiftBL.shiftType type){
        ShiftBL shiftBL = searchForShifts(workerFacade.getBranch(id), date, type);
        if(!shiftBL.isWorkerInShift(workerFacade.getWorker(id)))
            throw new RuntimeException("you can only view worker in a submitted shift");
        return shiftBL;
    }
    public ShiftBL ViewShiftHR(Date date,ShiftBL.shiftType type,String branch){
        BranchBL branchBL = branchFacade.getBranch(branch);
        ShiftBL shiftBL = searchForShifts(branchBL, date, type);
        return shiftBL;
    }
    public void CreateExample(){
        createDayShiftWithAllRolesInSuper1();
        createDayShiftWithAllRolesInSuper2();
        createNightShiftWithOnlyManagerInSuper2();
        createNightShiftWithAllRolesInSuper1();
        createAdditionalDayShiftWithOnlyManagerInSuper1();
        createNightShiftWithMultipleWorkersInSuper1();
        createNightShiftOnMay20WithMultipleWorkersInSuper1();
        createNightShiftOnMay21WithManagerAndStorekeeperInSuper1();
        CreateEmptyShiftSuper1();
        CreateEmptyShiftSuper2();


    }
    // 1. משמרת יום ב-super1 עם כל שלושת התפקידים
    public void createDayShiftWithAllRolesInSuper1() {
        Date date = new Date(2026 - 1900, 4, 18, 12, 0);
        Hashtable<String, Integer> howMuch = new Hashtable<>();
        howMuch.put("Shift manager", 1);


        addShift(date, ShiftBL.shiftType.Day, "super1", howMuch, 7);

        tryToAssignWorkerToShift("2", "Shift manager", date, ShiftBL.shiftType.Day, "super1");  // עובד רק כ־Shift manager
        tryToAssignWorkerToShift("3", "storekeeper", date, ShiftBL.shiftType.Day, "super1");    // עובד עם גם storekeeper
        tryToAssignWorkerToShift("4", "Transport worker", date, ShiftBL.shiftType.Day, "super1");

        submit("super1", date, ShiftBL.shiftType.Day);
    }

    // 2. משמרת יום ב-super2 עם כל שלושת התפקידים
    public void createDayShiftWithAllRolesInSuper2() {
        Date date = new Date(2026 - 1900, 4, 18, 12, 0);
        Hashtable<String, Integer> howMuch = new Hashtable<>();
        howMuch.put("Shift manager", 1);
        addShift(date, ShiftBL.shiftType.Day, "super2", howMuch, 7);

        tryToAssignWorkerToShift("6", "Shift manager", date, ShiftBL.shiftType.Day, "super2");
        tryToAssignWorkerToShift("5", "storekeeper", date, ShiftBL.shiftType.Day, "super2");
        tryToAssignWorkerToShift("7", "Transport worker", date, ShiftBL.shiftType.Day, "super2");

        submit("super2", date, ShiftBL.shiftType.Day);
    }

    // 3. משמרת לילה ב-super2 עם רק Shift manager
    public void createNightShiftWithOnlyManagerInSuper2() {
        Date date = new Date(2026 - 1900, 4, 18, 22, 0);
        Hashtable<String, Integer> howMuch = new Hashtable<>();
        howMuch.put("Shift manager", 1);

        addShift(date, ShiftBL.shiftType.Night, "super2", howMuch, 7);

        tryToAssignWorkerToShift("6", "Shift manager", date, ShiftBL.shiftType.Night, "super2");

        submit("super2", date, ShiftBL.shiftType.Night);
    }

    // 4. משמרת לילה ב-super1 עם כל שלושת התפקידים
    public void createNightShiftWithAllRolesInSuper1() {
        Date date = new Date(2026 - 1900, 4, 18, 22, 0);
        Hashtable<String, Integer> howMuch = new Hashtable<>();
        howMuch.put("Shift manager", 1);
        howMuch.put("storekeeper", 1);
        howMuch.put("Transport worker", 1);

        addShift(date, ShiftBL.shiftType.Night, "super1", howMuch, 7);

        tryToAssignWorkerToShift("2", "Shift manager", date, ShiftBL.shiftType.Night, "super1");
        tryToAssignWorkerToShift("3", "storekeeper", date, ShiftBL.shiftType.Night, "super1"); // למרות שהוא רק Shift manager, לשם הדוגמה
        tryToAssignWorkerToShift("8", "Transport worker", date, ShiftBL.shiftType.Night, "super1");

        submit("super1", date, ShiftBL.shiftType.Night);
    }

    // 5. משמרת יום נוספת ב-super1 ביום אחר עם רק Shift manager
    public void createAdditionalDayShiftWithOnlyManagerInSuper1() {
        Date date = new Date(2026 - 1900, 4, 19, 12, 0);
        Hashtable<String, Integer> howMuch = new Hashtable<>();
        howMuch.put("Shift manager", 1);

        addShift(date, ShiftBL.shiftType.Day, "super1", howMuch, 7);

        tryToAssignWorkerToShift("2", "Shift manager", date, ShiftBL.shiftType.Day, "super1");
        tryToAssignWorkerToShift("8", "Transport worker", date, ShiftBL.shiftType.Day, "super1");

        submit("super1", date, ShiftBL.shiftType.Day);
    }
    public void createNightShiftWithMultipleWorkersInSuper1() {
        Date date = new Date(2026 - 1900, 4, 19, 12, 0);
        Hashtable<String, Integer> howMuch = new Hashtable<>();
        howMuch.put("Shift manager", 1);

        addShift(date, ShiftBL.shiftType.Night, "super1", howMuch, 7);

        tryToAssignWorkerToShift("2", "Shift manager", date, ShiftBL.shiftType.Night, "super1");
        tryToAssignWorkerToShift("8", "Transport worker", date, ShiftBL.shiftType.Night, "super1");
        tryToAssignWorkerToShift("3", "storekeeper", date, ShiftBL.shiftType.Night, "super1");
        tryToAssignWorkerToShift("9", "Transport worker", date, ShiftBL.shiftType.Night, "super1");
        tryToAssignWorkerToShift("10", "Transport worker", date, ShiftBL.shiftType.Night, "super1");

        submit("super1", date, ShiftBL.shiftType.Night);
    }
    public void createNightShiftOnMay20WithMultipleWorkersInSuper1() {
        Date date = new Date(2026 - 1900, 4, 20, 12, 0);
        Hashtable<String, Integer> howMuch = new Hashtable<>();
        howMuch.put("Shift manager", 1);

        addShift(date, ShiftBL.shiftType.Night, "super1", howMuch, 7);

        tryToAssignWorkerToShift("2", "Shift manager", date, ShiftBL.shiftType.Night, "super1");
        tryToAssignWorkerToShift("8", "Transport worker", date, ShiftBL.shiftType.Night, "super1");
        tryToAssignWorkerToShift("3", "storekeeper", date, ShiftBL.shiftType.Night, "super1");
        tryToAssignWorkerToShift("4", "Transport worker", date, ShiftBL.shiftType.Night, "super1");

        submit("super1", date, ShiftBL.shiftType.Night);
    }
    public void createNightShiftOnMay21WithManagerAndStorekeeperInSuper1() {
        Date date = new Date(2026 - 1900, 4, 21, 12, 0);
        Hashtable<String, Integer> howMuch = new Hashtable<>();
        howMuch.put("Shift manager", 1);
        addShift(date, ShiftBL.shiftType.Night, "super1", howMuch, 7);
        tryToAssignWorkerToShift("2", "Shift manager", date, ShiftBL.shiftType.Night, "super1");
        tryToAssignWorkerToShift("3", "storekeeper", date, ShiftBL.shiftType.Night, "super1");
        submit("super1", date, ShiftBL.shiftType.Night);
    }
    public void CreateEmptyShiftSuper1() {
        Date date = new Date(2026 - 1900, 4, 30, 12, 0);
        Hashtable<String, Integer> howMuch = new Hashtable<>();
        howMuch.put("Shift manager", 1);
        addShift(date, ShiftBL.shiftType.Day, "super1", howMuch, 7);
        submit("super1", date, ShiftBL.shiftType.Day);
    }
    public void CreateEmptyShiftSuper2() {
        Date date = new Date(2026 - 1900, 4, 30, 12, 0);
        Hashtable<String, Integer> howMuch = new Hashtable<>();
        howMuch.put("Shift manager", 1);
        addShift(date, ShiftBL.shiftType.Day, "super2", howMuch, 7);
        submit("super2", date, ShiftBL.shiftType.Day);
    }

    public  boolean isSameDay(Date d1, Date d2) {
        Calendar c1 = Calendar.getInstance();
        c1.setTime(d1);
        Calendar c2 = Calendar.getInstance();
        c2.setTime(d2);

        return c1.get(Calendar.YEAR) == c2.get(Calendar.YEAR) &&
                c1.get(Calendar.MONTH) == c2.get(Calendar.MONTH) &&
                c1.get(Calendar.DAY_OF_MONTH) == c2.get(Calendar.DAY_OF_MONTH);
    }
    public void submit(String branch, Date date, ShiftBL.shiftType shiftType){
        BranchBL currBranch = branchFacade.getBranch(branch);
        ShiftBL shiftBL = searchForShifts(currBranch, date, shiftType);
//        if(shiftBL.getISSubmit()){
//            throw new RuntimeException("you can only submit shift that no submit");
//        }
//        shiftBL.setSubmit(true);
    }
    public boolean isSubmit(String branch, Date date, ShiftBL.shiftType shiftType){
        BranchBL currBranch = branchFacade.getBranch(branch);

        ShiftBL shiftBL = searchForShifts(currBranch, date, shiftType);
        return shiftBL.isShiftEmpty();
    }
    public List<Worker> getAllthePosibleWorker(String branch, Date date, ShiftBL.shiftType shiftType){
        BranchBL branchBL=branchFacade.getBranch(branch);
        ShiftBL shiftBL=searchForShifts(branchBL,date,shiftType);
        List<String> wor=shiftBL.getPotentialWorkers();
        List<Worker> PotentialWorkers=new ArrayList<>();
        for (String id:wor){
            Worker w=workerFacade.getWorker(id);
            if(!shiftBL.isWorkerInShift(w)&&  !w.isFire()){
                PotentialWorkers.add(w);
            }
        }
        return  PotentialWorkers;
    }
    public List<Worker> getAllTheWorkerOfTheBranchWhoDidnotSubmitInlay(String branch, Date date, ShiftBL.shiftType shiftType){
        BranchBL branchBL=branchFacade.getBranch(branch);
        ShiftBL shiftBL=searchForShifts(branchBL,date,shiftType);
        List<String> wor=shiftBL.getPotentialWorkers();
        List<Worker> allTheWorkers=workerFacade.getAllWorkers();
        List<Worker> theWorkers=new ArrayList<>();
        for(Worker w:allTheWorkers){
            boolean isFound=false;
            if (w.getBranch().getName().equals(branch)){
                for (String s:wor){
                    if(s.equals(w.getId())){
                        isFound=true;
                    }
                }
                if(!isFound){
                    if(!shiftBL.isWorkerInShift(w)&& !w.isFire()){
                        theWorkers.add(w);
                    }
                }
            }

        }
        return  theWorkers;
    }
    public void addRolesNumber(String role, int howMuch,ShiftBL.shiftType shiftType,String branch,Date date){
        BranchBL branchBL=branchFacade.getBranch(branch);
        ShiftBL shiftBL=searchForShifts(branchBL,date,shiftType);
        roleFacade.getRole(role);
        shiftBL.AddRolesNumber(role,howMuch);
    }
    public boolean isThereIsStoreKeeper(String branch,Date date,ShiftBL.shiftType type){
        BranchBL branchBL=branchFacade.getBranch(branch);
        ShiftBL shiftBL=searchForShifts(branchBL,date,type);
        return shiftBL.ContainStoreKeeper();
    }

    public boolean inTheShiftAsDriver(String worker,BranchBL branchBL,Date date,ShiftBL.shiftType type){
        ShiftBL shiftBL=searchForShifts(branchBL,date,type);
        return  shiftBL.ContainDriver(worker);
    }
    public int CountStoreKeeper(String branch, Date date, ShiftBL.shiftType shiftType){
        BranchBL branchBL=branchFacade.getBranch(branch);
        ShiftBL shiftBL=searchForShifts(branchBL,date,shiftType);
        return shiftBL.HowMuchFromTheRole("storekeeper");
    }
    public boolean isStorekeeperWithid(String id,String branch, Date date, ShiftBL.shiftType shiftType){
        BranchBL branchBL=branchFacade.getBranch(branch);
        ShiftBL shiftBL=searchForShifts(branchBL,date,shiftType);
        return shiftBL.isTheStorekeeper(id);
    }
    public Map<BranchBL, List<ShiftBL>> getAllShiftsAsMap() {
        Map<BranchBL, List<ShiftBL>> result = new HashMap<>();
        for (Enumeration<BranchBL> keys = shiftList.keys(); keys.hasMoreElements(); ) {
            BranchBL key = keys.nextElement();
            result.put(key, shiftList.get(key));
        }
        return result;
    }

    public void loadData(){
        List<ShiftDTO> shifts1=RepositoryImp.getInstance().getAllShifts();
        List<ShiftWorkerDTO> workerShifts=RepositoryImp.getInstance().getAllWorkerShifts();
        List<ShiftRoleDTO> roleShifts=RepositoryImp.getInstance().getAllRoleShifts();
        List<potentialWorkersDTO> potentialWorkersS=RepositoryImp.getInstance().getAllPotentialWorkers();
        for(ShiftDTO shift:shifts1){
            BranchBL branchBL=branchFacade.getBranch(shift.ShiftBranch());
            ShiftBL shiftBL=new ShiftBL(shift,branchBL);
            for(ShiftWorkerDTO workerShift:workerShifts){
                if(shift.whichShift().equals(workerShift.whichShift()) &&
                        shift.ShiftBranch().equals(workerShift.ShiftBranch())
                        && shift.ShiftDate().equals(workerShift.ShiftDate())){
                    shiftBL.putWorkerInShift(workerShift);
                }
            }
            for(ShiftRoleDTO roleShift:roleShifts){
                if(shift.whichShift().equals(roleShift.whichShift()) &&
                        shift.ShiftBranch().equals(roleShift.ShiftBranch())
                        && shift.ShiftDate().equals(roleShift.ShiftDate())){
                    shiftBL.putRoleInShift(roleShift);
                }
            }
            for(potentialWorkersDTO potentialWorkers:potentialWorkersS){
                if(shift.whichShift().equals(potentialWorkers.whichShift()) &&
                        shift.ShiftBranch().equals(potentialWorkers.ShiftBranch())
                        && shift.ShiftDate().equals(potentialWorkers.ShiftDate())){
                    shiftBL.putPotentialWorkers(potentialWorkers);
                }
            }
            if(shiftList.get(branchBL)==null) {
                List<ShiftBL> shifts = new LinkedList<>();
                shiftList.put(branchBL, shifts);
            }
            List<ShiftBL> shifts=shiftList.get(branchBL);
            shifts.add(shiftBL);
        }
    }
    public void DeleteAllTheData(){
        RepositoryImp.getInstance().deleteAllFromTable(ShiftDAL.TABLE_NAME_WORKER_SHIFT);
        RepositoryImp.getInstance().deleteAllFromTable(ShiftDAL.TABLE_NAME_POTENTIAL_WORKERS);
        RepositoryImp.getInstance().deleteAllFromTable(ShiftDAL.TABLE_NAME_ROLE_SHIFT);
        RepositoryImp.getInstance().deleteAllFromTable(ShiftDAL.TABLE_NAME);
        shiftList=new Hashtable<>();
    }



}
