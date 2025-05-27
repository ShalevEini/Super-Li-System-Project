package DataAccessLayer.Shift;

import DataAccessLayer.Shift.ShiftDAO;
import DomainLayer.ShiftBL;

import java.util.Date;

public class WorkerShiftDAO {
    private String WorkerId;
    private Date ShiftDate;
    private String ShiftBranch;
    private String Role;
    private ShiftBL.shiftType whichShift;

    public static final String CN_WORKER_ID = "WorkerId";
    public static final String CN_SHIFT_DATE = "ShiftDate";
    public static final String CN_SHIFT_BRANCH = "ShiftBranch";
    public static final String CN_SHIFT_TYPE = "ShiftWhichShift";
    public static final String CN_ROLE = "Role";

    public WorkerShiftDAO(String workerId,Date ShiftDate,String shiftBranch, ShiftBL.shiftType whichShift,String Role){
        this.WorkerId=workerId;
        this.ShiftBranch=shiftBranch;
        this.ShiftDate=ShiftDate;
        this.whichShift=whichShift;
        this.Role=Role;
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
    public String getRole(){
        return Role;
    }
    public String getWorkerId(){
        return WorkerId;
    }

}
