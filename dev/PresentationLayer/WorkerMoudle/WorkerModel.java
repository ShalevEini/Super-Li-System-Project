package PresentationLayer.WorkerMoudle;

import General.LicenseType;
import Service.WorkerMoudle.RoleSL;
import Service.WorkerMoudle.WorkerSL;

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

        sb.append("Worker Profile\n");
        sb.append("──────────────────────────────\n");
        sb.append(String.format(" ID                  : %s\n", id));
        sb.append(String.format(" Name                : %s\n", name));
        sb.append(String.format(" Branch              : %s\n", branch));
        sb.append(String.format(" Salary              : %.2f\n", salary));
        sb.append(String.format(" Employment Terms    : %s\n", termsOfEmployment));
        sb.append(String.format(" Deal Start Date     : %s\n", dealStartDate));

        if (roles != null && !roles.isEmpty()) {
            sb.append("\n Roles:\n");
            for (RoleModel role : roles) {
                sb.append(String.format("   • %s\n", role));
            }
        }

        if (licenseTypes != null && !licenseTypes.isEmpty()) {
            sb.append("\n License Types:\n");
            for (LicenseType license : licenseTypes) {
                sb.append(String.format("   • %s\n", license));
            }
        }

        sb.append("──────────────────────────────\n");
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
