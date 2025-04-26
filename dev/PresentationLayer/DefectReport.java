package PresentationLayer;

import java.util.Date;
import java.util.Map;

import DomainLayer.DefectItem;
import DomainLayer.ItemFacade;

public class DefectReport {
    private Map<String, DefectItem> items;
    private Date startDate;
    private Date endDate;

    public DefectReport(Date startDate, Date endDate) {
        this.items = new java.util.HashMap<>();
        this.startDate = startDate;
        this.endDate = endDate;
        ItemFacade IF = ItemFacade.getInstance();
        for (DefectItem item : IF.getDefectItems()) {
            if (item.getDate().before(startDate) || item.getDate().after(endDate)) {
                continue;
            }
            this.items.put(item.getName(), item);
        }
    }

    public Map<String, DefectItem> getItems() {
        return Map.copyOf(items);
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
        for (Map.Entry<String, DefectItem> entry : items.entrySet()) {
            sb.append(entry.getKey()).append(": ").append(entry.getValue().getAmount()).append(", ").append(entry.getValue().getDate()).append("\n");
        }
        return sb.toString();
    }
}
