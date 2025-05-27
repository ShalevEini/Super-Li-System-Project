package DataAccessLayer.Shift;

import DataAccessLayer.Shift.ShiftDAO;
import DomainLayer.ShiftBL;

import java.util.Date;

public class RoleShiftDAO {
    private String Role;
    private Date ShiftDate;
    private String ShiftBranch;

    private ShiftBL.shiftType whichShift;
    private Integer howMuch;
    public static final String CN_ROLE = "Role";
    public static final String CN_SHIFT_DATE = "ShiftDate";
    public static final String CN_SHIFT_BRANCH = "ShiftBranch";
    public static final String CN_SHIFT_TYPE = "ShiftWhichShift";
    public static final String CN_HOW_MUCH = "HowMuch";


    public RoleShiftDAO(String Role, Date ShiftDate, String shiftBranch, ShiftBL.shiftType whichShift, Integer howMuch){
        this.Role=Role;
        this.ShiftBranch=shiftBranch;
        this.ShiftDate=ShiftDate;
        this.whichShift=whichShift;
        this.howMuch=howMuch;
    }
    public String getRole() {
        return Role;
    }
    public void setRole(String Role) {
        this.Role = Role;
    }
    public Date getShiftDate() {
        return ShiftDate;
    }
    public void setShiftDate(Date ShiftDate) {
        this.ShiftDate = ShiftDate;
    }
    public String getShiftBranch() {
        return ShiftBranch;
    }

    public void setShiftBranch(String ShiftBranch) {
        this.ShiftBranch = ShiftBranch;
    }
    public ShiftBL.shiftType getWhichShift() {
        return whichShift;
    }
    public void setWhichShift(ShiftBL.shiftType whichShift) {
        this.whichShift = whichShift;
    }
    public Integer getHowMuch(){
        return howMuch;
    }

}
