package DomainLayer;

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
    private Dictionary<String, String> howMuchWorkerYouNeed;

    // Constructor
    public ShiftBL(Dictionary<String, List<String>>  workers, Date date, shiftType whichShift,
                 BranchBL branch, Dictionary<String, String> howMuchWorkerYouNeed) {
        this.workers = workers;
        this.date = date;
        this.whichShift = whichShift;
        this.branch = branch;
        this.howMuchWorkerYouNeed = howMuchWorkerYouNeed;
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

    public Dictionary<String, String> getHowMuchWorkerYouNeed() {
        return howMuchWorkerYouNeed;
    }

    public void setHowMuchWorkerYouNeed(Dictionary<String, String> howMuchWorkerYouNeed) {
        this.howMuchWorkerYouNeed = howMuchWorkerYouNeed;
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
            throw new RuntimeException("worker: "+worker.getId()+" cannot be removed from shift in: "+branch.getName()+" "+date+" "+whichShift+" since he didn't request to be in it");
        }
        Enumeration<String> workerTypes = workers.keys();
        while(workerTypes.hasMoreElements()){
            List<String> workersOfRole = workers.get(workerTypes.nextElement());
            for(String id: workersOfRole){
                if(id.equals(worker.getId())){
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
}

