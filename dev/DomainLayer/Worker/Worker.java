package DomainLayer.Worker;

import DataAccessLayer.WorkerDAOMoudle.LicenseDAO;
import DataAccessLayer.WorkerDAOMoudle.WorkerDAO;
import DomainLayer.Branch.BranchBL;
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
    private WorkerDAO dao;
    private List<LicenseDAO> licenseDAOS=new ArrayList<>();
    // Constructor
    public Worker(String id, String name, BranchBL branch, String bankName, String bankBranch,
                  String bankNumber, double salary, String termsOfEmployment,
                  Date dealStartDate, List<RoleBL> roles,String password) {

        SetAuthority(roles);
        dao=new WorkerDAO(id,name,bankName,bankBranch,bankNumber,salary,termsOfEmployment,dealStartDate,password,branch.getName(),isFire);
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
            dao.persist(roles);
        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
    }
    public Worker(WorkerDAO workerDAO,BranchBL b){
        this.id=workerDAO.getId();
        this.name=workerDAO.getName();
        this.branch=b;
        this.bankName = workerDAO.getBankName();
        this.bankBranch = workerDAO.getBankBranch();
        this.bankNumber = workerDAO.getBankNumber();
        this.salary = workerDAO.getSalary();
        this.termsOfEmployment = workerDAO.getTermsOfEmployment();
        this.dealStartDate = workerDAO.getDealStartDate();
        this.roles=new ArrayList<>();
        this.isFire = workerDAO.isFire();
        this.password = workerDAO.getPassword();
        dao=workerDAO;
        dao.persistAfterLoad();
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
        dao.setName(name);
    }

    public BranchBL getBranch() {
        return branch;
    }

    public void setBranch(BranchBL branch) {
        this.branch = branch;
        dao.setBranchName(branch.getName());
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
        dao.setBankName(bankName);
    }

    public String getBankBranch() {
        return bankBranch;
    }

    public void setBankBranch(String bankBranch) {
        this.bankBranch = bankBranch;
        dao.setBankBranch(bankBranch);
    }

    public String getBankNumber() {
        return bankNumber;
    }

    public void setBankNumber(String bankNumber) {
        this.bankNumber = bankNumber;
        dao.setBankNumber(bankNumber);
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
        dao.setSalary(salary);
    }

    public String getTermsOfEmployment() {
        return termsOfEmployment;
    }

    public void setTermsOfEmployment(String termsOfEmployment) {
        this.termsOfEmployment = termsOfEmployment;
        dao.setTermsOfEmployment(termsOfEmployment);
    }

    public Date getDealStartDate() {
        return dealStartDate;
    }

    public void setDealStartDate(Date dealStartDate) {
        this.dealStartDate = dealStartDate;
        dao.setDealStartDate(dealStartDate);
    }

    public List<RoleBL> getRoles() {
        return roles;
    }

    public void setRoles(List<RoleBL> roles) {
        this.roles = roles;
        List<String> s=new ArrayList<>();
        for(RoleBL r:roles){
            s.add(r.getName());
        }
        dao.setRoles(s);

    }
    public void setRoles1(List<RoleBL> roles) {
        this.roles = roles;
    }


    public void addRole(RoleBL role) {
        roles.add(role);
        dao.addRole(role.getName());

    }

    public boolean isFire() {
        return isFire;
    }

    public void setFire(boolean fire) {
        isFire = fire;
        dao.setFire(fire);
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
        dao.setPassword(password);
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
        for(LicenseType licenseType:licenseTypes){
            this.licenseDAOS.add(new LicenseDAO(licenseType,id));
        }
        for(LicenseDAO licenseDAO :this.licenseDAOS){
            try {
                licenseDAO.persist();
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
    public void addLicence(List<LicenseDAO> list){
        for(LicenseDAO licenseDAO:list){
            licenseDAO.AfterPersist();
            this.licenseDAOS.add(licenseDAO);
            this.licenseTypes.add(licenseDAO.getLicenseType());
        }
    }

}
