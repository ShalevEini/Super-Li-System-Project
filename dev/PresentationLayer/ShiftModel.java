package PresentationLayer;

import DomainLayer.BranchBL;
import DomainLayer.ShiftBL;
import Service.ShiftSL;

import java.util.Date;
import java.util.Dictionary;
import java.util.List;

public class ShiftModel {
    private Dictionary<String, List<String>> workers;
    private Date date;
    public enum shiftType {
        Day,
        Night
    }
    private ShiftBL.shiftType whichShift;
    private BranchModel branch;
    private Dictionary<String, Integer> howMuchWorkerYouNeed;
    private boolean wasTheShiftSubmitted;

    public ShiftModel(ShiftSL shiftSL) {
        this.workers = shiftSL.getWorkers();
        this.date = shiftSL.getDate();
        this.whichShift = shiftSL.getWhichShift();
        this.branch = new BranchModel(shiftSL.getBranch());
        this.howMuchWorkerYouNeed = shiftSL.getHowMuchWorkerYouNeed();
        this.wasTheShiftSubmitted = shiftSL.WasTheShiftSubmitted();
    }

    public Dictionary<String, List<String>> getWorkers() {
        return workers;
    }

    public void setWorkers(Dictionary<String, List<String>> workers) {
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

    public BranchModel getBranch() {
        return branch;
    }

    public void setBranch(BranchModel branch) {
        this.branch = branch;
    }

    public Dictionary<String, Integer> getHowMuchWorkerYouNeed() {
        return howMuchWorkerYouNeed;
    }

    public void setHowMuchWorkerYouNeed(Dictionary<String, Integer> howMuchWorkerYouNeed) {
        this.howMuchWorkerYouNeed = howMuchWorkerYouNeed;
    }

    public boolean isWasTheShiftSubmitted() {
        return wasTheShiftSubmitted;
    }

    public void setWasTheShiftSubmitted(boolean wasTheShiftSubmitted) {
        this.wasTheShiftSubmitted = wasTheShiftSubmitted;
    }
}
