package DataAccessLayer;

import DomainLayer.Authority;
import DomainLayer.BranchBL;
import DomainLayer.RoleBL;
import DomainLayer.Worker;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class WorkerDAO {
    private String id;
    private String name;
    private String bankName;
    private String bankBranch;
    private String bankNumber;
    private double salary;
    private String termsOfEmployment;
    private Date dealStartDate;
    private boolean isFire;
    private String password;
    private String BranchName;
    private List<RoleDAO> roles = new ArrayList<>();
    private boolean isPersist=false;
    private  WorkerController controller;
    public static final String CN_ID = "id";
    public static final String CN_NAME = "name";
    public static final String CN_BANK_NAME = "bankName";
    public static final String CN_BANK_BRANCH = "bankBranch";
    public static final String CN_BANK_NUMBER = "bankNumber";
    public static final String CN_SALARY = "salary";
    public static final String CN_TERMS_OF_EMPLOYMENT = "termsofEmployment";
    public static final String CN_DEAL_START_DATE = "dealStartDate";
    public static final String CN_IS_FIRE = "isFire";
    public static final String CN_AUTHORITY = "authority";
    public static final String CN_PASSWORD = "password";
    public static final String CN_BRANCH_NAME = "Branch";

    public WorkerDAO(String id, String name, String bankName, String bankBranch,
                     String bankNumber, double salary, String termsOfEmployment,
                     Date dealStartDate, String password, String BranchName,boolean isFire) {
        this.id = id;
        this.name = name;
        this.bankName = bankName;
        this.bankBranch = bankBranch;
        this.bankNumber = bankNumber;
        this.salary = salary;
        this.termsOfEmployment = termsOfEmployment;
        this.dealStartDate = dealStartDate;
        this.isFire = isFire;
        this.password = password;
        this.BranchName = BranchName;
        this.roles = new ArrayList<>();
        this.controller=new WorkerController();
    }
    public void persist(List<RoleBL> list) throws Exception {
        controller.addWorker(this);
        for(RoleBL w:list){
            controller.addWorkerRole(id,w.getName());
        }
        isPersist=true;
    }
    public void persistAfterLoad(){
        isPersist=true;
    }
    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getBankName() {
        return bankName;
    }
    public String getBankBranch() {
        return bankBranch;
    }
    public String getBankNumber() {
        return bankNumber;
    }
    public double getSalary() {
        return salary;
    }
    public String getTermsOfEmployment() {
        return termsOfEmployment;
    }
    public Date getDealStartDate() {
        return dealStartDate;
    }
    public boolean isFire() {
        return isFire;
    }

    public String getPassword() {
        return password;
    }
    public String getBranchName() {
        return BranchName;
    }
    public List<RoleDAO> getRoles() {
        return roles;
    }
    public void setFire(boolean fire) {
        this.isFire = fire;
        if (isPersist) {
            controller.updateWorkerDetail(CN_IS_FIRE, id, String.valueOf(fire));
        }
    }

    public void setName(String name){
        this.name = name;
        if (isPersist) {
            controller.updateWorkerDetail(CN_NAME, id, name);
        }
    }
    public void setBranchName(String branchName){
        this.BranchName = branchName;
        if (isPersist) {
            controller.updateWorkerDetail(CN_BRANCH_NAME, id, branchName);
        }
    }
    public void setBankName(String bankName){
        this.bankName = bankName;
        if (isPersist) {
            controller.updateWorkerDetail(CN_BANK_NAME, id, bankName);
        }
    }
    public void setBankBranch(String BankBranch){
        this.bankBranch=BankBranch;
        if(isPersist){
            controller.updateWorkerDetail(CN_BANK_BRANCH,id,BankBranch);
        }
    }
    public void setBankNumber(String bankNumber){
        this.bankNumber=bankNumber;
        if(isPersist){
            controller.updateWorkerDetail(CN_BANK_NUMBER,id,bankNumber);
        }
    }
    public void setSalary(double salary){
        this.salary=salary;
        if(isPersist){
            controller.updateWorkerDetail(CN_SALARY,id,String.valueOf(salary));
        }
    }
    public void setTermsOfEmployment(String termsOfEmployment){
        this.termsOfEmployment=termsOfEmployment;
        if(isPersist){
            controller.updateWorkerDetail(CN_TERMS_OF_EMPLOYMENT,id,termsOfEmployment);
        }
    }
    public void setDealStartDate(Date dealStartDate){
        this.dealStartDate=dealStartDate;
        if(isPersist){
            controller.updateWorkerDetail(CN_DEAL_START_DATE, id, String.valueOf(dealStartDate.getTime()));
        }
    }
    public void setPassword(String password){
        this.password=password;
        if(isPersist){
            controller.updateWorkerDetail(CN_DEAL_START_DATE,id,password);
        }
    }
    public void setRoles(List<String> roles){
        if(isPersist){
            controller.deleteWorkerRole(id);
            for (String r:roles){
                try {
                    controller.addWorkerRole(id,r);
                }catch (Exception e){
                    throw new RuntimeException(e.getMessage());
                }
            }
        }
    }
    public void addRole(String role){
        if(isPersist){
            try {
                controller.addWorkerRole(id,role);
            }catch (Exception e){
                throw new RuntimeException(e.getMessage());

            }
        }
    }



}
