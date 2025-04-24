package DomainLayer;

import java.util.Date;

public class DefectItem {

    private String name;
    private Date date;
    private int amount;

    public DefectItem(String name, Date date, int amount) {
        this.name = name;
        //date rounding to the nearest day
        this.date = new Date(date.getTime() / (1000 * 60 * 60 * 24) * (1000 * 60 * 60 * 24));
        this.amount = amount;
    }

    public String getName() {
        return name;
    }
    public Date getDate() {
        return date;
    }
    public int getAmount() {
        return amount;
    }
    public void increaseAmount(int amount) {
        this.amount += amount;
    }
}
