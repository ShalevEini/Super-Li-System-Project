package DomainLayer;

import java.util.Date;
import java.util.List;

public class Worker {
    private String id;
    private String name;
    private BranchBL branch;
    private String bankName;
    private String bankBranch;
    private String bankNumber;
    private double salary;
    private String termsOfEmployment;
    private Date dealStartDate;
    private List<RoleBL> roles;
    private boolean isFire;
    private Authority authority;
    private String password;
    private boolean isLoggedIn = false;
    // Constructor
    public Worker(String id, String name, BranchBL branch, String bankName, String bankBranch,
                  String bankNumber, double salary, String termsOfEmployment,
                  Date dealStartDate, List<RoleBL> roles,String password) {
        this.id = id;
        this.name = name;
        this.branch = branch;
        this.bankName = bankName;
        this.bankBranch = bankBranch;
        this.bankNumber = bankNumber;
        this.salary = salary;
        this.termsOfEmployment = termsOfEmployment;
        this.dealStartDate = dealStartDate;
        this.roles = roles;
        this.isFire = false;
        this.password = password;
        SetAuthority(roles);

    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BranchBL getBranch() {
        return branch;
    }

    public void setBranch(BranchBL branch) {
        this.branch = branch;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getBankBranch() {
        return bankBranch;
    }

    public void setBankBranch(String bankBranch) {
        this.bankBranch = bankBranch;
    }

    public String getBankNumber() {
        return bankNumber;
    }

    public void setBankNumber(String bankNumber) {
        this.bankNumber = bankNumber;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getTermsOfEmployment() {
        return termsOfEmployment;
    }

    public void setTermsOfEmployment(String termsOfEmployment) {
        this.termsOfEmployment = termsOfEmployment;
    }

    public Date getDealStartDate() {
        return dealStartDate;
    }

    public void setDealStartDate(Date dealStartDate) {
        this.dealStartDate = dealStartDate;
    }

    public List<RoleBL> getRoles() {
        return roles;
    }

    public void setRoles(List<RoleBL> roles) {
        this.roles = roles;
    }
    public void addRole(RoleBL role) {
        roles.add(role);
    }

    public boolean isFire() {
        return isFire;
    }

    public void setFire(boolean fire) {
        isFire = fire;
    }
    public Authority getAuthority() {
        return authority;
    }
    public void setAuthority(Authority authority) {
        this.authority = authority;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public  boolean isLoggedIn() {
        return isLoggedIn;
    }
    public void setLoggedIn(boolean loggedIn) {
        isLoggedIn = loggedIn;
    }
    public void SetAuthority(List<RoleBL> roles1) {
        boolean isJob=false;

        for (RoleBL role : roles1) {
            if(role.getName().equals("Shift manager")) {
                authority=Authority.ShiftManager;
                isJob=true;
                break;
            }
            if(role.getName().equals("HR")) {
                authority=Authority.HR;
                isJob=true;
                break;
            }
        }
        if(!isJob) {
            authority=Authority.Worker;

        }
    }
}
