package DomainLayer;

import java.util.ArrayList;
import java.util.Dictionary;
import java.util.Hashtable;
import java.util.List;

public class WorkerFacade {
    private Dictionary<String,Worker> workers;
    private BranchFacade  branchFacade;
    private RoleFacade roleFacade;
    public WorkerFacade(BranchFacade branchFacade, RoleFacade roleFacade) {
        workers = new Hashtable<String,Worker>();
        this.branchFacade = branchFacade;
        this.roleFacade = roleFacade;
    }
    public Worker getWorker(String id) {
        return workers.get(id);
    }

    public boolean addWorker(String id,String name,String branch,String bank_Name,String bank_Branch,
                     String bank_Number,double salary,String terms_of_employment,List<String> roles,String password){

    }
    public boolean removeWorker(String id){

    }
    public boolean seeWorkersDetails(){

    }
    public boolean login(String id,String password){

    }
    public boolean logout(String id){

    }
    public boolean addWorkerRole(String role, String workerID) {
    }

}
