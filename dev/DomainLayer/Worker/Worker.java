package DomainLayer.Worker;

import DTO.LicenceWorkerDTO;
import DTO.WorkerDTO;
import DomainLayer.Branch.BranchBL;
import DomainLayer.RepositoryImp;
import DomainLayer.Role.RoleBL;
import General.LicenseType;

import java.util.ArrayList;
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
    private List<LicenseType> licenseTypes=new ArrayList<>();
    private boolean isPersist =false;
    // Constructor
    public Worker(String id, String name, BranchBL branch, String bankName, String bankBranch,
                  String bankNumber, double salary, String termsOfEmployment,
                  Date dealStartDate, List<RoleBL> roles,String password) {

        SetAuthority(roles);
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
        try {
            WorkerDTO dto=new WorkerDTO(id,name,bankName,bankBranch,bankNumber,salary,termsOfEmployment,dealStartDate,isFire,password,branch.getName());
            RepositoryImp.getInstance().addWorker(dto);
            isPersist=true;
        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
    }
    public Worker(WorkerDTO dto,BranchBL b){
        this.id=dto.id();
        this.name=dto.name();
        this.branch=b;
        this.bankName = dto.bankName();
        this.bankBranch = dto.bankBranch();
        this.bankNumber = dto.bankNumber();
        this.salary = dto.salary();
        this.termsOfEmployment = dto.termsOfEmployment();
        this.dealStartDate = dto.dealStartDate();
        this.roles=new ArrayList<>();
        this.licenseTypes=new ArrayList<>();
        this.isFire = dto.isFire();
        this.password = dto.password();
        isPersist=true;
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
        if(isPersist){

            RepositoryImp.getInstance().updateWorkerDetail(WorkerNames.CN_NAME, id, name);
            this.name = name;

        }
    }

    public BranchBL getBranch() {
        return branch;
    }

    public void setBranch(BranchBL branch) {
        if(isPersist){

            RepositoryImp.getInstance().updateWorkerDetail(WorkerNames.CN_BRANCH_NAME, id, branch.getName());
            this.branch = branch;

        }
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        if(isPersist){

            RepositoryImp.getInstance().updateWorkerDetail(WorkerNames.CN_BANK_NAME, id, bankName);
            this.bankName = bankName;

        }
    }

    public String getBankBranch() {
        return bankBranch;
    }

    public void setBankBranch(String bankBranch) {
        if(isPersist){

            RepositoryImp.getInstance().updateWorkerDetail(WorkerNames.CN_BANK_BRANCH,id,bankBranch);
            this.bankBranch = bankBranch;

        }
    }

    public String getBankNumber() {
        return bankNumber;
    }

    public void setBankNumber(String bankNumber) {
        if(isPersist){

            RepositoryImp.getInstance().updateWorkerDetail(WorkerNames.CN_BANK_NUMBER,id,bankNumber);
            this.bankNumber = bankNumber;

        }
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if(isPersist){

            RepositoryImp.getInstance().updateWorkerDetail(WorkerNames.CN_SALARY,id,String.valueOf(salary));
            this.salary = salary;

        }
    }

    public String getTermsOfEmployment() {
        return termsOfEmployment;
    }

    public void setTermsOfEmployment(String termsOfEmployment) {
        if(isPersist){

            RepositoryImp.getInstance().updateWorkerDetail(WorkerNames.CN_TERMS_OF_EMPLOYMENT,id,termsOfEmployment);
            this.termsOfEmployment = termsOfEmployment;

        }
    }

    public Date getDealStartDate() {
        return dealStartDate;
    }

    public void setDealStartDate(Date dealStartDate) {
        if(isPersist){


            RepositoryImp.getInstance().updateWorkerDetail(WorkerNames.CN_DEAL_START_DATE, id, String.valueOf(dealStartDate.getTime()));
            this.dealStartDate = dealStartDate;

        }

    }

    public List<RoleBL> getRoles() {
        return roles;
    }

    public void setRoles(List<RoleBL> roles) {

        if(isPersist){
            this.roles = roles;
            List<String> s=new ArrayList<>();
            for(RoleBL r:roles){
                s.add(r.getName());
            }            RepositoryImp.getInstance().deleteWorkerRole(id);
            for (String r:s){
                try {
                    RepositoryImp.getInstance().addWorkerRole(id,r);
                }catch (Exception e){
                    throw new RuntimeException(e.getMessage());
                }
            }
        }
    }
    public void setRoles1(List<RoleBL> roles) {
        this.roles = roles;
    }


    public void addRole(RoleBL role) {
        if (isPersist){
            roles.add(role);
            try {
                RepositoryImp.getInstance().addWorkerRole(id,role.getName());
            }catch (Exception e){
                throw new RuntimeException(e.getMessage());

            }
        }


    }

    public boolean isFire() {
        return isFire;
    }

    public void setFire(boolean fire) {
        if(isPersist){
            RepositoryImp.getInstance().updateWorkerDetail(WorkerNames.CN_IS_FIRE, id, String.valueOf(fire));
            isFire = fire;

        }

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
        if(isPersist){
            RepositoryImp.getInstance().updateWorkerDetail(WorkerNames.CN_DEAL_START_DATE,id,password);
            this.password = password;
        }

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
//            System.out.println(role.getName()+","+id);
            if(role.getName().equals("Shift manager")) {
                if (authority != null) {

                    if(authority.equals(Authority.Driver)){
                        authority=Authority.DriverAndShiftManager;
                    }else {
                        authority=Authority.ShiftManager;
                    }
                }

                else {
                    authority=Authority.ShiftManager;
                }
                isJob=true;
            }
            if(role.getName().equals("Transport worker"))
            {
                if(authority!=null){
                    if(authority.equals(Authority.ShiftManager)){
                        authority=Authority.DriverAndShiftManager;
                    }else {
                        authority=Authority.Driver;

                    }
                }

                else {
                    authority=Authority.Driver;
                }
                isJob=true;
            }
            if(role.getName().equals("HR")) {
                authority=Authority.HR;
                isJob=true;
                break;
            }
            if(role.getName().equals("ShipmentManager")){
                System.out.println(role.getName()+","+id);

                authority=Authority.ShipmentManager;
                isJob=true;
                break;
            }
        }
        if(!isJob) {
            authority=Authority.Worker;

        }
    }
    public void setLicenseTypes(List<LicenseType> licenseTypes) {

        for(LicenseType license :this.licenseTypes){
            try {
                RepositoryImp.getInstance().addLicense(new LicenceWorkerDTO(license,id));
            }catch (Exception E){
                throw new RuntimeException(E.getMessage());
            }
        }
        this.licenseTypes=licenseTypes;


    }
    public List<LicenseType> getLicenseTypes() {

        return licenseTypes;
    }
    public boolean isDriver(){
        if(authority.equals(Authority.Driver)|| authority.equals(Authority.DriverAndShiftManager))
        {
            return  true;
        }
        return false;
    }
    public boolean isStorekeeper(){
        for(RoleBL role:roles){
            if(role.getName().equals("storekeeper")){
                return true;
            }
        }
        return false;
    }
    public  boolean isBranch(String branch){
        return branch.equals(this.branch.getName());
    }
    public void addLicense(List<LicenseType> types){
        this.licenseTypes=types;
    }


}
