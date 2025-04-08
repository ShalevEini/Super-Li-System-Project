package DomainLayer;

import javax.management.relation.Role;
import java.util.*;

public class ShiftBL {
    private Dictionary<String, List<String>> workers;
    private Date date;
    public enum shiftType {
        Day,
        Night
    }
    private shiftType whichShift;
    private BranchBL branch;
    private Dictionary<String, Integer> howMuchWorkerYouNeed;
    private boolean wasTheShiftSubmitted;

    // Constructor
    public ShiftBL(Dictionary<String, List<String>>  workers, Date date, shiftType whichShift,
                 BranchBL branch, Dictionary<String, Integer> howMuchWorkerYouNeed) {
        this.workers = workers;
        this.date = date;
        this.whichShift = whichShift;
        this.branch = branch;
        this.howMuchWorkerYouNeed = howMuchWorkerYouNeed;
        this.wasTheShiftSubmitted=false;
    }

    // Getters and Setters
    public Dictionary<String, List<String>>  getWorkers() {
        return workers;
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
        return wasTheShiftSubmitted;
    }
    public void submitShift(){
        if(wasTheShiftSubmitted)
            throw new RuntimeException("you cannot resubmit a shift, only edit by shift switching after submisson");
        wasTheShiftSubmitted = true;
    }
    private boolean existsInShift(Worker worker){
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
            if(curr.getName().equals(roleName)){
                found = true;
                break;
            }
        }
        return found;
    }
    public void addWorker(Worker worker){
        if(existsInShift(worker)){
            throw new RuntimeException("worker: "+worker.getId()+" cannot be added to shift in: "+branch.getName()+" "+date+" "+whichShift+" since he is already in it");
        }
        Enumeration<String> workerTypes = workers.keys();
        while(workerTypes.hasMoreElements()){
            String currRole = workerTypes.nextElement();
            if(isRoleInRoles(currRole,worker.getRoles())){
                List<String> possibleWorkersOfRole = workers.get(currRole);
                if(possibleWorkersOfRole == null){
                    possibleWorkersOfRole = new LinkedList<>();
                }
                possibleWorkersOfRole.add(worker.getId());
            }
        }

    }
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
                    break;//can only be assigned once to shift
                }
            }
        }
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
                if(id.equals(currId))
                    return currRole;
            }
        }
        throw new RuntimeException("worker has no role in the shift");
    }
    public void  assignWorkers(Dictionary<String, List<String>> InputWorkers){
        workers=InputWorkers;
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
}

