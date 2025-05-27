package DataAccessLayer.Shift;


import DataAccessLayer.Shift.ShiftController;
import DomainLayer.ShiftBL;

import java.util.Date;
import java.util.Dictionary;
import java.util.Enumeration;
import java.util.Map;

public class ShiftDAO {
    private Date ShiftDate;
    private String ShiftBranch;

    private ShiftBL.shiftType whichShift;
    private double HowMuchTimeTheShift;
    private boolean isPersist=false;
    private ShiftController controller;
    public static final String CN_HOW_MUCH_TIME_THE_SHIFT = "HowMuchTimeTheShift";
    public static final String CN_SHIFT_DATE = "ShiftDate";
    public static final String CN_SHIFT_BRANCH = "ShiftBranch";
    public static final String CN_SHIFT_TYPE = "ShiftWhichShift";


    public ShiftDAO(Date date,String ShiftBranch,ShiftBL.shiftType whichShift,double HowMuchTimeTheShift){
        this.HowMuchTimeTheShift=HowMuchTimeTheShift;
        this.whichShift=whichShift;
        this.ShiftBranch=ShiftBranch;
        this.ShiftDate=date;
        this.controller=new ShiftController();
    }
    public void Persist(Dictionary<String, Integer> howMuchWorkerYouNeed) throws Exception {
        controller.AddShift(this);
        Enumeration<String> keys = howMuchWorkerYouNeed.keys();
        while (keys.hasMoreElements()) {
            String role = keys.nextElement();
            Integer howManyNeeded = howMuchWorkerYouNeed.get(role);
            controller.AddRoleToShift(this,role,howManyNeeded);
        }
        isPersist = true;
    }

    public Date getShiftDate(){
        return ShiftDate;
    }
    public String getShiftBranch(){
        return  ShiftBranch;
    }
    public ShiftBL.shiftType getWhichShift(){
        return whichShift;
    }
    public double getHowMuchTimeTheShift(){
        return HowMuchTimeTheShift;
    }


    public void AddWorker(String workerId,String role){
        try {
            if(isPersist){
                controller.AddWorkerToShift(workerId,this,role);

            }

        }catch (Exception e){
            throw  new RuntimeException(e.getMessage());
        }
    }

    public void AddPotentialWorker(String workerId){
        try {
            if(isPersist){
                controller.AddPotentialWorkers(workerId,this);

            }

        }catch (Exception e){
            throw  new RuntimeException(e.getMessage());
        }

    }
    public void deleteWorkerFromShift(String workerId){

        try {
            if(isPersist){
                controller.deleteWorkerFromShift(this,workerId);

            }

        }catch (Exception e){
            throw  new RuntimeException(e.getMessage());
        }
    }
    public void persistAfterLoad(){
        isPersist=true;
    }
    public void deleteData() throws Exception {
        controller.deleteShiftFromTable("ShiftDAO",this);
        controller.deleteShiftFromTable("RoleShift",this);

    }



}
