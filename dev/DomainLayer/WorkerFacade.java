package DomainLayer;

import java.util.ArrayList;
import java.util.Dictionary;
import java.util.Hashtable;
import java.util.List;

public class WorkerFacade {
    private Dictionary<String,Worker> workers;
    private BranchFacade  branchFacade;
    public WorkerFacade(BranchFacade facade) {
        workers = new Hashtable<String,Worker>();
        branchFacade = facade;
    }
    public boolean addWorker(String id,String name,String branch,String bank_Name,String bank_Branch,
                     String bank_Number,double salary,String terms_of_employment,List<String> roles){



    }
    public boolean removeWorker(String id){

    }
    public boolean seeWorkersDetails(){

    }
    public boolean login(String id,String password){

    }
    public boolean logout(String id){

    }


}
