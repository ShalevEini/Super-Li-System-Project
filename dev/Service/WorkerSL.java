package Service;

import DomainLayer.BranchBL;
import DomainLayer.Worker;
import DomainLayer.RoleBL;
import General.LicenseType;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class WorkerSL {
    private String id;
    private String name;
    private BranchSL branch;
    private double salary;
    private String termsOfEmployment;
    private Date dealStartDate;
    private List<RoleSL> roles;
    public List<LicenseType> licenseTypes;
    public WorkerSL(Worker w) {
        this.id = w.getId();
        this.name = w.getName();
        this.branch=new BranchSL(w.getBranch());
        this.salary=w.getSalary();
        this.termsOfEmployment=w.getTermsOfEmployment();
        this.dealStartDate=w.getDealStartDate();
        this.roles=new ArrayList<RoleSL>();
        List<RoleBL> roleList=w.getRoles();
        this.licenseTypes=w.getLicenseTypes();
        for(RoleBL r:roleList) {
            this.roles.add(new RoleSL(r));
        }
    }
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
    public BranchSL getBranch() {
        return branch;
    }
    public void setBranch(BranchSL branch) {
        this.branch = branch;
    }
    public double getSalary() {
        return salary;
    }
    public List<LicenseType> getLicenseTypes(){
        return licenseTypes;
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
    public List<RoleSL> getRoles() {
        return roles;
    }
    public void setRoles(List<RoleSL> roles) {
        this.roles = roles;
    }
}

