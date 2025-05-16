package PresentationLayer;

import General.LicenseType;
import Service.BranchSL;
import Service.RoleSL;
import Service.WorkerSL;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class WorkerModel {
    private String id;
    private String name;
    private BranchModel branch;
    private double salary;
    private String termsOfEmployment;
    private Date dealStartDate;
    private List<RoleModel> roles;
    public List<LicenseType> licenseTypes;

    public WorkerModel(WorkerSL w) {
        this.id = w.getId();
        this.name = w.getName();
        this.branch=new BranchModel(w.getBranch());
        this.salary=w.getSalary();
        this.termsOfEmployment=w.getTermsOfEmployment();
        this.dealStartDate=w.getDealStartDate();
        this.roles=new ArrayList<RoleModel>();
        this.licenseTypes=w.getLicenseTypes();
        for (RoleSL role : w.getRoles()) {
            this.roles.add(new RoleModel(role));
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
    public BranchModel getBranch() {
        return branch;
    }
    public void setBranch(BranchModel branch) {
        this.branch = branch;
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
    public List<RoleModel> getRoles() {
        return roles;
    }
    public void setRoles(List<RoleModel> roles) {
        this.roles = roles;
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Worker Information:\n");
        sb.append("ID: ").append(id).append("\n");
        sb.append("Name: ").append(name).append("\n");
        sb.append("Branch: ").append(branch).append("\n");
        sb.append("Salary: ").append(salary).append("\n");
        sb.append("Terms of Employment: ").append(termsOfEmployment).append("\n");
        sb.append("Deal Start Date: ").append(dealStartDate).append("\n");

        if (roles != null && !roles.isEmpty()) {
            sb.append("Roles:\n");
            for (RoleModel role : roles) {
                sb.append("  - ").append(role).append("\n");
            }
        }

        if (licenseTypes != null && !licenseTypes.isEmpty()) {
            sb.append("License Types:\n");
            for (LicenseType license : licenseTypes) {
                sb.append("  - ").append(license).append("\n");
            }
        }

        return sb.toString();
    }

    public boolean isDriver(){
        for(RoleModel roleModel:roles){
            if(roleModel.getRoleName().equals("Transport worker"));
            {
                return  true;
            }
        }
        return false;
    }

}
