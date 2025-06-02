package presentationLayer.Inventory;

import java.util.Date;
import java.util.List;
import java.util.ArrayList;

import BuisnessLayer.Inventory.DefectItem;
import BuisnessLayer.Inventory.ItemFacade;

public class DefectReport {
    private List<DefectItem> defectItems;
    private Date startDate;
    private Date endDate;

    public DefectReport(Date startDate, Date endDate) {
        this.defectItems = new ArrayList<>();
        this.startDate = startDate;
        this.endDate = endDate;
        ItemFacade IF = ItemFacade.getInstance();
        for (DefectItem item : IF.getDefectItems()) {
            if (item.getDate().before(startDate) || item.getDate().after(endDate)) {
                continue;
            }
            this.defectItems.add(item);
        }
    }

    public List<DefectItem> getDefectItems() {
        return new ArrayList<>(defectItems);
    }

    public Date getStartDate() {
        return startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Defect Report from ").append(startDate).append(" to ").append(endDate).append("\n");
        sb.append(String.format("%-20s %-10s %-15s %-10s\n", "Item", "Amount", "Date", "Defect Type"));
        sb.append("---------------------------------------------------------\n");
        for (DefectItem item : defectItems) {
            sb.append(String.format("%-20s %-10d %-15s %-10s\n",
                    item.getName(),
                    item.getAmount(),
                    item.getDate().toString(),
                    item.getDefectType().toString()));
        }
        return sb.toString();
    }
}
