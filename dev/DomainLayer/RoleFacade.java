package DomainLayer;

import javax.management.relation.Role;
import java.util.Dictionary;
import java.util.Hashtable;

public class RoleFacade {
    private Dictionary<String, role> roles;
    private WorkerFacade workerFacade;
    public RoleFacade(WorkerFacade workerFacade) {
        roles = new Hashtable<String,role>();
        this.workerFacade = workerFacade;
        addRole("storekeeper");
        addRole("cashier");
        addRole("Transport worker");
        roles.put("Shift manager",new role("Shift manager"));
        roles.put("HR",new role("HR"));
    }
    public boolean addRole(String role) {
        if(roles.get(role) != null) {
            return false;
        }
        roles.put(role,new role(role));
        return true;
    }


    public boolean addWorkerRole(String role, String workerID) {
        if(workerFacade.getWorker(workerID)==null){
            return false;
        }
        if(roles.get(role) == null) {
            return false;
        }
        Worker worker = workerFacade.getWorker(workerID);
        role roleToAdd = roles.get(role);
        if(role.equals("HR")){
            worker.setAuthority(Authority.HR);
        }
        if(role.equals("ShiftManager")){
            if(worker.getAuthority()!=Authority.HR) {
                worker.setAuthority(Authority.ShiftManager);
            }
        }else {
            if(worker.getAuthority()!=Authority.HR || worker.getAuthority()==Authority.ShiftManager) {
                worker.setAuthority(Authority.Worker);
            }
        }
        worker.addRole(roleToAdd);
        return true;

    }

}
