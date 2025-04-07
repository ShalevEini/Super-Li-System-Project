package DomainLayer;

import javax.management.relation.Role;
import java.time.LocalDateTime;
import java.util.*;

public class WorkerFacade {
    private Map<String, Worker> workers ;
    private BranchFacade  branchFacade;
    private RoleFacade roleFacade;
    public WorkerFacade(BranchFacade branchFacade, RoleFacade roleFacade) {
        workers  = new HashMap<>();
        this.branchFacade = branchFacade;
        this.roleFacade = roleFacade;
        List<String> s=new LinkedList<>();
        s.add("cashier");
        addWorker("21","roi","super","treasure solider","Gedera","21",1000,"Fuck you",s,"levi");
    }
    public Worker getWorker(String id) {
        if(workers.get(id) == null)
            throw new RuntimeException("non-existing worker: "+id);
        return workers.get(id);
    }

    public Worker addWorker(String id,String name,String branch,String bank_Name,String bank_Branch,
                     String bank_Number,double salary,String terms_of_employment,List<String> roles,String password){
        if(workers.get(id)!=null &&  !workers.get(id).isFire()){
            throw new RuntimeException("Worker already exists");
        }

        if(branchFacade.getBranch(branch)==null){
            throw new RuntimeException("Branch not found");
        }
        if(roles.size()==0){
            throw new RuntimeException("Roles list is empty");
        }
        if(password.length()==0){
            throw new RuntimeException("Password is empty");
        }

        BranchBL b = branchFacade.getBranch(branch);
        LocalDateTime now = LocalDateTime.now();
        List<RoleBL> WorkerRoles=new ArrayList<>();
        for(String role : roles){
            RoleBL r = roleFacade.getRole(role);
            if(r==null){
                throw new RuntimeException("Role not found");
            }
            WorkerRoles.add(r);
        }
        if(workers.get(id)!=null &&  workers.get(id).isFire()){//ask roei
            Worker w = workers.get(id);
            w.setName(name);
            w.setBranch(b);
            w.setSalary(salary);
            w.setPassword(password);
            w.setBankBranch(bank_Branch);
            w.setBankNumber(bank_Number);
            w.setBankName(bank_Name);
            w.setRoles(WorkerRoles);
            w.SetAuthority(WorkerRoles);
            w.setTermsOfEmployment(terms_of_employment);
            w.setDealStartDate(new Date());
            return w;
        }else {
            Worker worker=new Worker(id,name,b,bank_Name,bank_Branch,bank_Number,salary,terms_of_employment, new Date(),WorkerRoles,password);
            workers.put(id,worker);
            return  worker;
        }
    }
    public Worker removeWorker(String id){

        Worker w = workers.get(id);
        if(w==null){
            throw new RuntimeException("Worker not found");
        }
        w.setFire(true);
        return w;

    }
    public List<Worker> seeWorkersDetails(){
        Worker w=null;
        for(Map.Entry<String,Worker> entry:workers.entrySet()){
            if(entry.getValue().isLoggedIn()){
                w=entry.getValue();
                break;
            }
        }
        if(w==null){
            throw new RuntimeException("Worker not found");
        }
        if(w.getAuthority().equals(Authority.Worker)){
            throw new RuntimeException("you do not have authority");
        }

        if(w.getAuthority().equals(Authority.ShiftManager)){
            List<Worker> WorkersDetails=new ArrayList<>();
            BranchBL b=w.getBranch();
            for(Map.Entry<String,Worker> entry:workers.entrySet()){
                if(entry.getValue().getBranch().equals(b)){
                    WorkersDetails.add(entry.getValue());
                }
            }
            return WorkersDetails;
        }
        if(w.getAuthority().equals(Authority.HR)){
            return new ArrayList<>(workers.values());
        }
        return new ArrayList<>();


    }
    public Authority login(String id,String password){
        Worker w = workers.get(id);
        if(w==null){
            throw new RuntimeException("Worker not found");
        }
        for(Map.Entry<String,Worker> entry:workers.entrySet()){
            if(entry.getValue().isLoggedIn()&& entry.getValue().getId().equals(id)){
                throw new RuntimeException("you are already a logged in");
            } else if (entry.getValue().isLoggedIn()) {
                throw new RuntimeException("somebody logged in");
            }
        }
        if(!w.getPassword().equals(password)){
            throw new RuntimeException("somebody doesn't match password");
        }
        w.setLoggedIn(true);
        return w.getAuthority();

    }
    public Worker logout(String id){
        Worker w = workers.get(id);
        if(w==null){
            throw new RuntimeException("Worker not found");
        }
        w.setLoggedIn(false);
        return w;

    }
    public Worker addWorkerRole(String role, String workerID) {
        if(roleFacade.getRole(role)==null){
            throw new RuntimeException("Role not found");
        }
        Worker w = workers.get(role);
        if(w==null){
            throw new RuntimeException("Worker not found");
        }
        if(role.equals("HR")){
            w.setAuthority(Authority.HR);
        }
        if(role.equals("ShiftManager")){
            if(!w.getAuthority().equals(Authority.HR)){
                w.setAuthority(Authority.ShiftManager);
            }
        }
        RoleBL r=roleFacade.getRole(role);
        w.addRole(r);
        return w;
    }
    public boolean isLoggedIn(String id){
        Worker curr = getWorker(id);
        return curr.isLoggedIn();
    }
    public BranchBL getBranch(String id){
        Worker curr = getWorker(id);
        return curr.getBranch();
    }
    public BranchFacade getBranchFacade(){
        return branchFacade;
    }
    public RoleFacade getRoleFacade(){
        return roleFacade;
    }

}
