package DomainLayer.Shift;

import DTO.ShiftDTO;
import DTO.ShiftRoleDTO;
import DTO.ShiftWorkerDTO;
import DTO.potentialWorkersDTO;

import DomainLayer.RepositoryImp;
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
    private boolean isPersist=false;
    // Constructor
    public ShiftBL(Dictionary<String, List<String>>  workers, Date date, shiftType whichShift,
                 BranchBL branch, Dictionary<String, Integer> howMuchWorkerYouNeed,double HowMuchTimeTheShift) {
        this.workers = workers;
        this.date = date;
        this.whichShift = whichShift;
        this.branch = branch;
        this.howMuchWorkerYouNeed = howMuchWorkerYouNeed;
        this.potentialWorkers = new LinkedList<>();
        this.HowMuchTimeTheShift = HowMuchTimeTheShift;
        try {
            ShiftDTO shiftDTO=new ShiftDTO(date,branch.getName(),whichShift,HowMuchTimeTheShift);
            RepositoryImp.getInstance().AddShift(shiftDTO);
            Enumeration<String> keys = howMuchWorkerYouNeed.keys();
            while (keys.hasMoreElements()) {
                String role = keys.nextElement();
                Integer howManyNeeded = howMuchWorkerYouNeed.get(role);
                RepositoryImp.getInstance().AddRoleToShift(shiftDTO,role,howManyNeeded);
            }
            isPersist=true;
        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
    }
    public ShiftBL(ShiftDTO dto,BranchBL branch) {
        this.branch=branch;
        this.howMuchWorkerYouNeed = new Hashtable<>();
        this.potentialWorkers = new LinkedList<>();
        this.workers= new Hashtable<>();
        this.whichShift = dto.whichShift();
        this.date = dto.ShiftDate();
        this.HowMuchTimeTheShift=dto.HowMuchTimeTheShift();
        isPersist=true;

    }
    public void putWorkerInShift(ShiftWorkerDTO workerShift){
        List<String> workers = this.workers.get(workerShift.Role());
        if(workers==null) {
            workers = new LinkedList<>();
            this.workers.put(workerShift.Role(),workers);
        }
        workers = this.workers.get(workerShift.Role());
        workers.add(workerShift.WorkerId());
    }
    // Getters and Setters
    public Dictionary<String, List<String>>  getWorkers() {
        return workers;
    }
    public void putRoleInShift(ShiftRoleDTO roleShift){
        if(howMuchWorkerYouNeed.get(roleShift.Role())==null){
            howMuchWorkerYouNeed.put(roleShift.Role(),roleShift.howMuch());
        }
        else {
            howMuchWorkerYouNeed.put(roleShift.Role(),roleShift.howMuch());
        }
    }
    public void putPotentialWorkers(potentialWorkersDTO potentialWorkers) {
        if(this.potentialWorkers==null) {
            this.potentialWorkers=new LinkedList<>();
        }
        this.potentialWorkers.add(potentialWorkers.WorkerId());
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
        if(isPersist){
            ShiftDTO shiftDTO=new ShiftDTO(date,branch.getName(),whichShift,HowMuchTimeTheShift);
            try {
                RepositoryImp.getInstance().AddPotentialWorkers(worker.getId(),shiftDTO);
                potentialWorkers.add(worker.getId());
            }catch (Exception e){
                throw new RuntimeException(e.getMessage());
            }
        }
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
        ShiftDTO shiftDTO=new ShiftDTO(date,branch.getName(),whichShift,HowMuchTimeTheShift);
        try {
            if(isPersist){
                RepositoryImp.getInstance().AddWorkerToShift(worker.getId(),shiftDTO,role);
                workers.get(role).add(worker.getId());
            }

        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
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
                    if(isPersist){
                        workersOfRole.remove(worker.getId());
                    }
                    if(workersOfRole.size() == 0)
                    {
                        workers.remove(role);
                    }
                    break;//can only be assigned once to shift
                }
            }
        }
        ShiftDTO shiftDTO=new ShiftDTO(date,branch.getName(),whichShift,HowMuchTimeTheShift);
        try {
            if(isPersist){
                RepositoryImp.getInstance().deleteWorkerFromShift(shiftDTO,worker.getId());

            }

        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }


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
        ShiftDTO shiftDTO=new ShiftDTO(date,branch.getName(),whichShift,HowMuchTimeTheShift);
        try {
            if(isPersist){
                RepositoryImp.getInstance().deleteWorkerFromShift(shiftDTO,worker.getId());

            }

        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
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
                try {
                    RepositoryImp.getInstance().deleteWorkerFromShift(new ShiftDTO(date, branch.getName(),whichShift,HowMuchTimeTheShift),id);
                }catch (Exception e){
                    throw new RuntimeException(e);
                }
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
            ShiftDTO shiftDTO=new ShiftDTO(date,branch.getName(),whichShift,HowMuchTimeTheShift);
            RepositoryImp.getInstance().deleteShiftFromTable("ShiftDAO",shiftDTO);
            RepositoryImp.getInstance().deleteShiftFromTable("RoleShift",shiftDTO);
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

