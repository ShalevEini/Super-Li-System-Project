package DomainLayer;

import java.util.Dictionary;
import java.util.Hashtable;
import java.util.List;

public class BranchFacade {
    private Dictionary<String, Branch> branches;
    public BranchFacade() {
        branches = new Hashtable<String, Branch>();
    }
    public Branch getBranch(String branchName) {
        return branches.get(branchName);
    }
    public boolean addBranch(String name,String Address){
        if(branches.get(name)!=null){
            return  false ;
        }
        Branch branch=new Branch(name,Address);
        branches.put(name, branch);
        return true ;
    }
}
