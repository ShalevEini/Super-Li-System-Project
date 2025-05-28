package DomainLayer.Branch;

import DataAccessLayer.Branch.BranchDAO;

public class BranchBL {
    private String name;
    private String Address;
    ///new
    private BranchDAO dao;
    ///new
    public BranchBL(String name, String Address)  {
        dao=new BranchDAO(name,Address);
        this.name = name;
        this.Address = Address;
        ///new
        try {
            dao.persist();
        }
        catch(Exception e) {
            throw  new RuntimeException(e.getMessage());
        }
        ///new
    }
    public BranchBL(BranchDAO branchDAO){
        this.dao=branchDAO;
        this.name=branchDAO.getName();
        this.Address=branchDAO.getAddress();
        branchDAO.persistAfterLoad();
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
