package DomainLayer;

import java.util.Date;
import java.util.Dictionary;
import java.util.List;

public class Shift {
    private Dictionary<String, List<String>> workers;
    private Date date;
    private int whichShift;
    private BranchBL branch;
    private Dictionary<String, String> howMuchWorkerYouNeed;

    // Constructor
    public Shift(Dictionary<String, List<String>>  workers, Date date, int whichShift,
                 BranchBL branch, Dictionary<String, String> howMuchWorkerYouNeed) {
        this.workers = workers;
        this.date = date;
        this.whichShift = whichShift;
        this.branch = branch;
        this.howMuchWorkerYouNeed = howMuchWorkerYouNeed;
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

    public int getWhichShift() {
        return whichShift;
    }

    public void setWhichShift(int whichShift) {
        this.whichShift = whichShift;
    }

    public BranchBL getBranch() {
        return branch;
    }

    public void setBranch(BranchBL branch) {
        this.branch = branch;
    }

    public Dictionary<String, String> getHowMuchWorkerYouNeed() {
        return howMuchWorkerYouNeed;
    }

    public void setHowMuchWorkerYouNeed(Dictionary<String, String> howMuchWorkerYouNeed) {
        this.howMuchWorkerYouNeed = howMuchWorkerYouNeed;
    }
}

