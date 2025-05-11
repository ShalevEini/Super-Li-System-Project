package DomainLayer;

import DataAccessLayer.BranchController;
import DataAccessLayer.BranchDAO;

import java.util.Dictionary;
import java.util.Hashtable;
import java.util.List;

public class BranchFacade {
    private Dictionary<String, BranchBL> branches;
    private BranchController branchController;

    public BranchFacade() {
        branches = new Hashtable<String, BranchBL>();
        branchController=new BranchController();
    }
    public BranchBL getBranch(String branchName) {
        BranchBL b=branches.get(branchName);
        if(b==null){
            throw new RuntimeException("Branch does'not exists");
        }
        return b;
    }
    public BranchBL addBranch(String name,String Address){
        if(branches.get(name)!=null){
            throw  new RuntimeException("Branch already exists");
        }
        BranchBL branch=new BranchBL(name,Address);
        branches.put(name, branch);
        return branch ;
    }
    public void CreateBranch(){
        addBranch("super1","1");
        addBranch("super2","2");
        addBranch("super3","3");
        addBranch("super4","4");
        addBranch("super5","5");
        addBranch("super6","6");
    }
    public void  LoadDataBranch(){
        try {
            List<BranchDAO> branchDAOS=branchController.getAllBranches();
            for (BranchDAO branchDAO :branchDAOS){
                branches.put(branchDAO.getName(),new BranchBL(branchDAO));
            }
        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
    }
    public void DeleteAllTheDate(){
        branchController.deleteAllFromTable();
    }
}
