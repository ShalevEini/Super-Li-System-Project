package DomainLayer.Shift;

import DataAccessLayer.Shift.RoleShiftDAO;
import DataAccessLayer.Shift.ShiftDAO;
import DataAccessLayer.Shift.WorkerShiftDAO;
import DataAccessLayer.Shift.potentialWorkersDAO;
import DomainLayer.Worker.Worker;
import DomainLayer.Branch.BranchBL;
import DomainLayer.Role.RoleBL;

import java.util.*;

public class ShiftBL {
    private List<String> potentialWorkers;
    private Dictionary<String, List<String>> workers;
    private Date date;
    public enum shiftType {
        Day,
        Night
    }
    private shiftType whichShift;
    private BranchBL branch;
    private Dictionary<String, Integer> howMuchWorkerYouNeed;
    private double HowMuchTimeTheShift;
//    private  boolean isSubmit=false;
    private ShiftDAO dao;
    // Constructor
    public ShiftBL(Dictionary<String, List<String>>  workers, Date date, shiftType whichShift,
                 BranchBL branch, Dictionary<String, Integer> howMuchWorkerYouNeed,double HowMuchTimeTheShift) {
        this.dao=new ShiftDAO(date,branch.getName(),whichShift,HowMuchTimeTheShift);
        this.workers = workers;
        this.date = date;
        this.whichShift = whichShift;
        this.branch = branch;
        this.howMuchWorkerYouNeed = howMuchWorkerYouNeed;
        this.potentialWorkers = new LinkedList<>();
        this.HowMuchTimeTheShift = HowMuchTimeTheShift;
        try {
            dao.Persist(howMuchWorkerYouNeed);
        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
    }
    public ShiftBL(ShiftDAO dao,BranchBL branch) {
        this.dao=dao;
        this.branch=branch;
        this.howMuchWorkerYouNeed = new Hashtable<>();
        this.potentialWorkers = new LinkedList<>();
        this.workers= new Hashtable<>();
        this.whichShift = dao.getWhichShift();
        this.date = dao.getShiftDate();
        this.HowMuchTimeTheShift=dao.getHowMuchTimeTheShift();


    }
    public void putWorkerInShift(WorkerShiftDAO workerShiftDAO){
        List<String> workers = this.workers.get(workerShiftDAO.getRole());
        if(workers==null) {
            workers = new LinkedList<>();
            this.workers.put(workerShiftDAO.getRole(),workers);
        }
        workers = this.workers.get(workerShiftDAO.getRole());
        workers.add(workerShiftDAO.getWorkerId());
    }
    // Getters and Setters
    public Dictionary<String, List<String>>  getWorkers() {
        return workers;
    }
    public void putRoleInShift(RoleShiftDAO roleShiftDAO){
        if(howMuchWorkerYouNeed.get(roleShiftDAO.getRole())==null){
            howMuchWorkerYouNeed.put(roleShiftDAO.getRole(),roleShiftDAO.getHowMuch());
        }
        else {
            howMuchWorkerYouNeed.put(roleShiftDAO.getRole(),roleShiftDAO.getHowMuch());
        }
    }
    public void putPotentialWorkers(potentialWorkersDAO potentialWorkers) {
        if(this.potentialWorkers==null) {
            this.potentialWorkers=new LinkedList<>();
        }
        this.potentialWorkers.add(potentialWorkers.getWorkerId());
    }
    public void setWorkers(Dictionary<String, List<String>>  workers) {
        this.workers = workers;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public shiftType getWhichShift() {
        return whichShift;
    }

    public void setWhichShift(shiftType whichShift) {
        this.whichShift = whichShift;
    }

    public BranchBL getBranch() {
        return branch;
    }
    public List<String> getPotentialWorkers(){
        return potentialWorkers;
    }
    public void AddRolesNumber(String role,int number){
        if(howMuchWorkerYouNeed.get(role)!=null){
            throw new RuntimeException("the Role is Already exist");
        }
        howMuchWorkerYouNeed.put(role,number);
    }

    public void setBranch(BranchBL branch) {
        this.branch = branch;
    }

    public Dictionary<String, Integer> getHowMuchWorkerYouNeed() {
        return howMuchWorkerYouNeed;
    }

    public void setHowMuchWorkerYouNeed(Dictionary<String, Integer> howMuchWorkerYouNeed) {
        this.howMuchWorkerYouNeed = howMuchWorkerYouNeed;
    }
    public boolean WasTheShiftSubmitted(){
        return !workers.isEmpty();
    }
    public boolean existsInShift(Worker worker){
        Enumeration<String> workerTypes = workers.keys();
        while(workerTypes.hasMoreElements()){
            List<String> workersOfRole = workers.get(workerTypes.nextElement());
            for(String id: workersOfRole) {
                if (id.equals(worker.getId())) {
                    return true;
                }
            }
        }
        return false;
    }
    private boolean isRoleInRoles(String roleName, List<RoleBL> roles){
        boolean found = false;
        for(RoleBL curr: roles){
//            System.out.println(curr.getName()+" "+roleName);
            if(curr.getName().equals(roleName)){
//                System.out.println(curr.getName());
                found = true;
                break;
            }
        }
        return found;
    }
    private boolean submittedInlay(Worker worker){
        for (String id: potentialWorkers){
            if ((id.equals(worker.getId())))
                return true;
        }
        return false;
    }
    public void addPotentialWorker(Worker worker){
        if(submittedInlay(worker)){
            throw new RuntimeException("worker: "+worker.getId()+" cannot add another inlay to shift in: "+branch.getName()+" "+date+" "+whichShift);
        }
        if(worker.getBranch() != branch)
            throw new RuntimeException("worker is not in the same branch as the shift");
        dao.AddPotentialWorker(worker.getId());
        potentialWorkers.add(worker.getId());
    }
    public void addWorker(Worker worker, String role){
        if(existsInShift(worker)){
            throw new RuntimeException("worker: "+worker.getId()+" cannot be added to shift in: "+branch.getName()+" "+date+" "+whichShift+" since he is already in it");
        }
        if(!isRoleInRoles(role, worker.getRoles())){
            throw new RuntimeException("worker: "+worker.getId()+" doesnt have the role required");
        }
        if(worker.getBranch() != branch)
            throw new RuntimeException("worker is not in the same branch as the shift");
        List<String> possibleWorkersOfRole = workers.get(role);
        if(workers.get(role) == null){
                workers.put(role, new LinkedList<>());
        }
        dao.AddWorker(worker.getId(),role);
        workers.get(role).add(worker.getId());
    }


//    public void AddWorkerToShift(Worker worker,String role){
//        if(existsInShift(worker)){
//            throw new RuntimeException("worker: "+worker.getId()+" cannot be added to shift in: "+branch.getName()+" "+date+" "+whichShift+" since he is already in it");
//        }
//        if(!isRoleInRoles(role, worker.getRoles())){
//            throw new RuntimeException("worker: "+worker.getId()+" doesnt have the role required");
//        }
//        if(worker.getBranch() != branch)
//            throw new RuntimeException("worker is not in the same branch as the shift");
//
//    }


    public void removeWorker(Worker worker){
        if(!existsInShift(worker)){
            throw new RuntimeException("worker: "+worker.getId()+" cannot be removed from shift in: "+branch.getName()+" "+date+" "+whichShift+" since he isn't in it");
        }
        Enumeration<String> workerTypes = workers.keys();
        while(workerTypes.hasMoreElements()){
            String role = workerTypes.nextElement();
            List<String> workersOfRole = workers.get(role);
            for(String id: workersOfRole){
                if(id.equals(worker.getId())){
                    if(howMuchWorkerYouNeed.get(role) != null){//might not be required role - need to check if so
                        if(howMuchWorkerYouNeed.get(role) > workersOfRole.size() - 1)
                            throw new RuntimeException("you cannot remove the worker since without him there won't be enough mandatory workers of role: "+role);
                    }

                    workersOfRole.remove(worker.getId());
                    if(workersOfRole.size() == 0)
                    {
                        workers.remove(role);
                    }
                    break;//can only be assigned once to shift
                }
            }
        }
        dao.deleteWorkerFromShift(worker.getId());

    }
    public void removeWorkerForSwitch(Worker worker){
        if(!existsInShift(worker)){
            throw new RuntimeException("worker: "+worker.getId()+" cannot be removed from shift in: "+branch.getName()+" "+date+" "+whichShift+" since he isn't in it");
        }
        Enumeration<String> workerTypes = workers.keys();
        while(workerTypes.hasMoreElements()){
            String role = workerTypes.nextElement();
            List<String> workersOfRole = workers.get(role);
            for(String id: workersOfRole){
                if(id.equals(worker.getId())){
                    workersOfRole.remove(worker.getId());
                    break;//can only be assigned once to shift
                }
            }
        }
    }
    public double getHowMuchTimeTheShift(){
        return HowMuchTimeTheShift;
    }
    public void SethowMuchTimeTheShift(double HowMuchTimeTheShift){
        this.HowMuchTimeTheShift = HowMuchTimeTheShift;
    }
    private boolean idInIdList(String id, List<String> idList){
        for(String curr: idList){
            if(curr.equals(id)){
                return true;
            }
        }
        return false;
    }
    public List<String> getUniqueWorkers(){
        List<String> workerIdList = new LinkedList<>();
        Enumeration<String> workerTypes = workers.keys();
        while(workerTypes.hasMoreElements()) {
            List<String> workersOfRole = workers.get(workerTypes.nextElement());
            for (String id : workersOfRole) {
                if (!idInIdList(id,workerIdList)) {
                    workerIdList.add(id);
                }
            }
        }
        return workerIdList;
    }
    public String getWorkerRoleInShift(Worker worker){//this method assumes submitted shift so only 1 role
        Enumeration<String> workerTypes = workers.keys();
        String currId = worker.getId();
        while(workerTypes.hasMoreElements()) {
            String currRole = workerTypes.nextElement();
            List<String> workersOfRole = workers.get(currRole);
            for (String id : workersOfRole) {
//                System.out.println(id+" "+currId+" "+currRole);
                if(id.equals(currId)) {
//                    System.out.println(id+" "+currId+" "+currRole);

                    return currRole;
                }
            }
        }
        throw new RuntimeException("worker has no role in the shift");
    }
    public boolean isShiftEmpty(){
        boolean empty = false;
        Enumeration<String> workerTypes = workers.keys();
        while(workerTypes.hasMoreElements() & !empty) {
            List<String> workersOfRole = workers.get(workerTypes.nextElement());
            empty = !workersOfRole.isEmpty();
        }
        return empty;
    }
    public boolean isShiftMeetingCriteria(){
        Enumeration<String> requiredRoles = howMuchWorkerYouNeed.keys();
        while (requiredRoles.hasMoreElements()){
            String role = requiredRoles.nextElement();
            if(workers.get(role) == null) {
//                System.out.println("1");
                return false;
            }
            if(workers.get(role).size() < howMuchWorkerYouNeed.get(role)) {
//                System.out.println("2"+"role"+workers.get(role).size());
                return false;

            }

        }
        return true;
    }
    public void deleteWorkersOfShift(){

        for (Enumeration<String> keys = workers.keys(); keys.hasMoreElements(); ) {
            String key = keys.nextElement();
            List<String> value = workers.get(key);
            for(String id: value){
                dao.deleteWorkerFromShift(id);
            }
        }
        this.workers = new Hashtable<>();
    }

    public boolean didWorkerAddInlay(String id){
        for(String idCurr: potentialWorkers){
            if(id.equals(idCurr))
                return  true;
        }
        return false;
    }
    public boolean isWorkerInShift(Worker worker){
        return existsInShift(worker);
    }
//    public void  setSubmit(boolean submit){
//        this.isSubmit=submit;
//    }
//    public boolean getISSubmit(){
//        return isSubmit;
//    }
    public boolean ContainStoreKeeper(){
        if(!isShiftEmpty()){
            return  false;
        }
        else {
            List<String> workers1=workers.get("storekeeper");
            if(workers1==null){
                return  false;
            }
            if(workers1.size()==0){
                return  false;
            }
            return  true;
        }
    }
    public boolean isTheStorekeeper(String id){
        List<String> workersOfRole =workers.get("storekeeper");
        return workersOfRole.contains(id);
    }
    public boolean ContainDriver(String id){
        if(!isShiftEmpty()){
            return  false;
        }
        else {
            List<String> workers1=workers.get("Transport worker");
            if(workers1==null){
                return  false;
            }
            if(workers1.size()==0){
                return  false;
            }
            for (String w:workers1){
                if(w.equals(id)){
                    return  true;
                }
            }
            return  false;
        }
    }
    public void deleteTheShift(){
        try {
            dao.deleteData();
        }catch (Exception e){
            throw  new RuntimeException(e.getMessage());
        }
    }
    public int HowMuchFromTheRole(String role){
        if(workers.get(role)==null){
            return 0;
        }
        return workers.get(role).size();
    }


}

