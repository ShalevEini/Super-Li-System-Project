package DomainLayer.Branch;

import DTO.BranchDTO;
import DomainLayer.RepositoryImp;

public class BranchBL {
    private String name;
    private String Address;
    ///new
    private boolean isPersist=false;
    ///new
    public BranchBL(String name, String Address)  {
        this.name = name;
        this.Address = Address;
        ///new
        try {
            RepositoryImp.getInstance().addBranch(new BranchDTO(name,Address));
            isPersist  =true;
        }
        catch(Exception e) {
            throw  new RuntimeException(e.getMessage());
        }
    }
    public BranchBL(BranchDTO branchDTO){
        this.isPersist=true;
        this.name=branchDTO.name();
        this.Address=branchDTO.address();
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
    public String toString() {
        return name + " " + Address;
    }
    public boolean equals(BranchBL branch) {
        return name.equals(branch.getName()) && Address.equals(branch.getAddress());
    }
}
