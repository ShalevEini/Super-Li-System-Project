package DataAccessLayer.Transport;

import DomainLayer.Shift.ShiftBL;
import java.time.LocalDateTime;

public class DocumentItemDAO {
    private String driverName;
    private String truck;
    private LocalDateTime dateTime;
    private ShiftBL.shiftType whichShift;
    private String item;
    private int quantity;
    private String branch;
    private boolean isPersist = false;
    private DocumentItemController controller = new DocumentItemController();

    public static final String CN_DRIVER = "driver";
    public static final String CN_ITEM = "item";
    public static final String CN_QUANTITY = "quantity";
    public static final String CN_TRUCK = "truck";
    public static final String CN_WHICH_SHIFT = "whichShift";
    public static final String CN_DATE = "dateTime";
    public static final String CN_BRANCH = "branch";

    public DocumentItemDAO(String driverName, String truck, LocalDateTime dateTime,
                           ShiftBL.shiftType whichShift, String item, int quantity, String branch) {
        this.driverName = driverName;
        this.truck = truck;
        this.dateTime = dateTime;
        this.whichShift = whichShift;
        this.item = item;
        this.quantity = quantity;
        this.branch = branch;
    }

    public void persist() {
        if (!isPersist) {
            try {
                controller.addDocumentItem(this);
                isPersist = true;
            } catch (Exception e) {
                throw new RuntimeException("Failed to persist DocumentItemDAO: " + e.getMessage(), e);
            }
        }
    }

    public void AfterPersist() {
        isPersist=true;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        try {
            controller.updateDocumentItemField(this,CN_DRIVER,driverName);

        }catch (Exception e){
            throw  new RuntimeException(e.getMessage());
        }
        this.driverName = driverName;
    }

    public String getTruck() {
        return truck;
    }

    public void setTruck(String truck) {
        try {
            controller.updateDocumentItemField(this,CN_TRUCK,truck);

        }catch (Exception e){
            throw  new RuntimeException(e.getMessage());
        }
        this.truck = truck;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public ShiftBL.shiftType getWhichShift() {
        return whichShift;
    }

    public void setWhichShift(ShiftBL.shiftType whichShift) {
        this.whichShift = whichShift;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
        try {
            if(isPersist){

                controller.updateDocumentItemQuantity(this);
            }
        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }
    public void delete(){
        try {
            controller.deleteDocumentItem(this);

        }catch (Exception e){
            throw  new RuntimeException(e.getMessage());
        }
    }
}
