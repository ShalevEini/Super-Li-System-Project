package DomainLayer.Branch;

import DataAccessLayer.Branch.BranchController;
import DataAccessLayer.Branch.BranchDAO;

import java.util.*;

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
    public BranchBL DeleteBranch(String branch){
        if(branches.get(branch)==null){
            throw new RuntimeException("the branch is not Exist");
        }
        BranchBL branchBL=branches.get(branch);
        branches.remove(branch);
        branchController.deleteByBranchName(branch);
        return branchBL;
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
        branches=new Hashtable<>();
        branchController.deleteAllFromTable();
    }
    public String getBranchByAddress(String address){
        Enumeration<String> keys = branches.keys();
        while (keys.hasMoreElements()) {
            String key = keys.nextElement();
            BranchBL value = branches.get(key);
            if(value.getAddress().equals(address)){
                return value.getName();
            }
        }
        return  null;
    }
    public void removeBranch(String branch){
        branches.remove(branch);
        branchController.deleteByBranchName(branch);
    }
    public List<BranchBL> getBranch() {
        List<BranchBL> list = new ArrayList<>();
        Enumeration<BranchBL> elements = branches.elements();
        while (elements.hasMoreElements()) {
            list.add(elements.nextElement());
        }
        return list;
    }

}
