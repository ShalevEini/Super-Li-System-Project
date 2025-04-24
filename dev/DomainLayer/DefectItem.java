package DomainLayer;

import java.util.Date;

public class DefectItem {

    private String name;
    private Date date;
    private int amount;

    public DefectItem(String name, Date date, int amount) {
        this.name = name;
        this.date = date;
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
