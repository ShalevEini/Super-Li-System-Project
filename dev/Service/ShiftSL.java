package Service;

import DomainLayer.BranchBL;
import DomainLayer.RoleBL;
import DomainLayer.ShiftBL;
import DomainLayer.Worker;

import java.util.*;

public class ShiftSL {
    private Dictionary<String, List<String>> workers;
    private Date date;
    private ShiftBL.shiftType whichShift;
    private BranchSL branch;
    private Dictionary<String, Integer> howMuchWorkerYouNeed;
    private boolean wasTheShiftSubmitted;//whether the hr finalized the shift

    // Constructor
    public ShiftSL(ShiftBL shiftBL) {
        this.workers = shiftBL.getWorkers();
        this.date = shiftBL.getDate();
        this.whichShift = shiftBL.getWhichShift();
        this.branch = new BranchSL(shiftBL.getBranch());
        this.howMuchWorkerYouNeed = shiftBL.getHowMuchWorkerYouNeed();
        this.wasTheShiftSubmitted=shiftBL.WasTheShiftSubmitted();
    }

    // Getters and Setters
    public Dictionary<String, List<String>>  getWorkers() {
        return workers;
    }

    public void setWorkers(Dictionary<String, List<String>>  workers) {
        this.workers = workers;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public ShiftBL.shiftType getWhichShift() {
        return whichShift;
    }

    public void setWhichShift(ShiftBL.shiftType whichShift) {
        this.whichShift = whichShift;
    }

    public BranchSL getBranch() {
        return branch;
    }

    public void setBranch(BranchSL branch) {
        this.branch = branch;
    }

    public Dictionary<String, Integer> getHowMuchWorkerYouNeed() {
        return howMuchWorkerYouNeed;
    }

    public void setHowMuchWorkerYouNeed(Dictionary<String, Integer> howMuchWorkerYouNeed) {
        this.howMuchWorkerYouNeed = howMuchWorkerYouNeed;
    }
    public boolean WasTheShiftSubmitted(){
        return wasTheShiftSubmitted;
    }
}
