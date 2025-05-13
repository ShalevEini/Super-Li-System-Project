package PresentationLayer;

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
    public WorkerModel(WorkerSL w) {
        this.id = w.getId();
        this.name = w.getName();
        this.branch=new BranchModel(w.getBranch());
        this.salary=w.getSalary();
        this.termsOfEmployment=w.getTermsOfEmployment();
        this.dealStartDate=w.getDealStartDate();
        this.roles=new ArrayList<RoleModel>();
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
    public String toString(){

        String withoutRole= "id: "+id+"\n"+
                "name: "+name+"\n"+
                branch.toString()+"\n"+
                "salary: "+salary+"\n"+
                "terms of employment: "+termsOfEmployment+"\n"+
                "deal start date: "+dealStartDate.toString()+"\n";
        String Roles="role: ";
        for(RoleModel roleModel:roles){
            Roles=Roles+roleModel.toString();
        }
        return withoutRole+Roles;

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
