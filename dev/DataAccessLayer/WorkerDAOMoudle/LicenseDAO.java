package DataAccessLayer.WorkerDAOMoudle;

import General.LicenseType;

public class LicenseDAO {
    private LicenseType licenseType;
    private String workerId;
    public static final String CN_LICENSE_TYPE = "license";
    public static final String CN_WORKER_ID = "workerId";
    public boolean isPersist=false;
    public LicenseController controller;
    public LicenseDAO(LicenseType licenseType,String workerId){
        this.licenseType=licenseType;
        this.workerId=workerId;
        controller=new LicenseController();
    }

    public LicenseType getLicenseType(){
        return licenseType;
    }
    public String getWorkerId(){
        return  workerId;
    }
    public void persist() throws Exception {
        controller.addLicense(this);
        isPersist=true;
    }
    public void AfterPersist(){
        isPersist=true;
    }

}
