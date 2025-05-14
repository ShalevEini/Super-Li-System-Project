package DataAccessLayer.Transport;

import General.LicenseType;

public class LicenseTruckDAO {
    private LicenseType licenseType;
    private String truck;
    public static final String CN_LICENSE_TYPE = "License";
    public static final String CN_TRUCK = "Truck";
    public boolean isPersist=false;
    public LicenseTruckController controller;
    public LicenseTruckDAO(LicenseType licenseType,String truck){
        this.licenseType=licenseType;
        this.truck=truck;
        controller=new LicenseTruckController();
    }

    public LicenseType getLicenseType(){
        return licenseType;
    }
    public String getTruck(){
        return  truck;
    }
//    public void persist() throws Exception {
//        controller.addLicense(this);
//        isPersist=true;
//    }
//    public void AfterPersist(){
//        isPersist=true;
//    }

}

