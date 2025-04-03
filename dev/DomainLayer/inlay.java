package DomainLayer;

import java.util.Date;

public class inlay {
    private Date date;
    private int whichShift;

    public inlay(Date date, int whichShift) {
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
}
