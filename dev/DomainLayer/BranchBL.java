package DomainLayer;

public class BranchBL {
    private String name;
    private String Address;
    public BranchBL(String name, String Address) {
        this.name = name;
        this.Address = Address;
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
