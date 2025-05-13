package DataAccessLayer.Transport;

import General.LicenseType;

public class LicenseDAO {
    private LicenseType licenseType;
    private String workerId;
    public static final String CN_LICENSE_TYPE = "license";
    public static final String CN_WORKER_ID = "workerId";
    public boolean isPersist=false;
    public LicenseDAO(LicenseType licenseType,String workerId){
        this.licenseType=licenseType;
        this.workerId=workerId;
    }

}
