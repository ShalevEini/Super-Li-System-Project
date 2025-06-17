package Service.WorkerMoudle;

import DomainLayer.Branch.BranchBL;

public class BranchSL {
    private String name;
    private String Address;
    public BranchSL(String name, String Address) {
        this.name = name;
        this.Address = Address;
    }
    public BranchSL(BranchBL b) {
        this.name = b.getName();
        this.Address = b.getAddress();
    }
    public String getName() {
        return name;
    }
    public String getAddress() {
        return Address;
    }
    public void setAddress(String Address) {
        this.Address = Address;
    }
    public void setName(String name) {
        this.name = name;
    }
}
