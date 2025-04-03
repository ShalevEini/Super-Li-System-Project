package DomainLayer;

import java.util.Date;

public class inlay {
    private Date date;
    private int whichShift;
    private String id;

    public inlay(Date date, int whichShift, String id) {
        this.date = date;
        this.whichShift = whichShift;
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
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
}
