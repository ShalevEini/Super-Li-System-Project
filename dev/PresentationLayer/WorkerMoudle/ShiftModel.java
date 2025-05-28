package PresentationLayer.WorkerMoudle;

import DomainLayer.Shift.ShiftBL;
import Service.WorkerMoudle.ShiftSL;

import java.util.Date;
import java.util.Dictionary;
import java.util.Enumeration;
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
    private double time;

    public ShiftModel(ShiftSL shiftSL) {

        this.workers = shiftSL.getWorkers();
        this.date = shiftSL.getDate();
        this.whichShift = shiftSL.getWhichShift();
        this.branch = new BranchModel(shiftSL.getBranch());
        System.out.println(shiftSL.getHowMuchWorkerYouNeed().size());
        this.howMuchWorkerYouNeed = shiftSL.getHowMuchWorkerYouNeed();
//        System.out.println(howMuchWorkerYouNeed.size());

        this.time = shiftSL.getTime();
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
    public double getTime() {
        return time;
    }
    public void setTime(double time) {
        this.time = time;
    }
//    @Override
@Override
public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("======= Shift Details =======\n");
    sb.append(String.format(" Date         : %s\n", date));
    sb.append(String.format(" Shift Type   : %s\n", whichShift));
    sb.append(String.format(" Duration     : %.1f hours\n", time)); // אם time הוא Double
    sb.append(String.format(" Branch       : %s\n", branch));

    sb.append("\n Assigned Workers:\n");
    if (workers != null && !workers.isEmpty()) {
        for (Enumeration<String> e = workers.keys(); e.hasMoreElements(); ) {
            String role = e.nextElement();
            sb.append(String.format("  • %-15s : %s\n", role, workers.get(role)));
        }
    } else {
        sb.append("  No workers assigned.\n");
    }

    sb.append("=============================\n");
    return sb.toString();
}


    public String howMuchWorkerYouNeed(){
        StringBuilder sb = new StringBuilder();
        sb.append("Required Workers:\n");
        for (Enumeration<String> e = howMuchWorkerYouNeed.keys(); e.hasMoreElements(); ) {
            String role = e.nextElement();
            sb.append("  ").append(role).append(": ").append(howMuchWorkerYouNeed.get(role)).append("\n");
        }

        return sb.toString();
    }


}
