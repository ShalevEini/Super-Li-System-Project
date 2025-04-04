package DomainLayer;

public class Branch {
    private String name;
    private String Address;
    public Branch(String name, String Address) {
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
    public boolean equals(Branch branch) {
        return name.equals(branch.getName()) && Address.equals(branch.getAddress());
    }
}
