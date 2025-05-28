package DataAccessLayer.Branch;

public class BranchDAO {
    private String name;
    private String Address;
    private boolean isPersist=false;
    public static final String CN_Branch_NAME = "name";
    public static final String CN_Address_NAME = "Address";
    public BranchController controller;

    public BranchDAO(String name,String Address){
        this.Address=Address;
        this.name=name;
        controller=new BranchController();
    }
    public String getName() {
        return name;
    }
    public String getAddress() {
        return Address;
    }
    public void persist() throws Exception {
        controller.addBranch(this);
        isPersist=true;
    }
    public void persistAfterLoad(){
        isPersist=true;
    }
}
