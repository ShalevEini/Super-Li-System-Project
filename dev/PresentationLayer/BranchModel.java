package PresentationLayer;

import Service.BranchSL;

public class BranchModel {
    private String branchName;
    private String Address;
    public BranchModel(String branchName, String Address) {
        this.branchName = branchName;
        this.Address = Address;
    }
    public BranchModel(BranchSL branchSL) {
        this.branchName=branchSL.getName();
        this.Address=branchSL.getAddress();
    }
    public String getBranchName() {
        return branchName;
    }
    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }
    public String getAddress() {
        return Address;
    }
    public void setAddress(String address) {
        Address = address;
    }
    public String toString(){
        return "BranchName: "+branchName+"\n"+"Address: "+Address;

    }
}
