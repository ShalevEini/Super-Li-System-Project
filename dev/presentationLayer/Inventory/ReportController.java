package presentationLayer.Inventory;

import java.util.Date;
import BuisnessLayer.Inventory.ItemFacade;
import ServiceLayer.ServiceFactory;

public class ReportController {
    private final ItemFacade itemFacade;

    public ReportController() {
        this.itemFacade = ItemFacade.getInstance();
    }

    /**
     * Generate a report for all items that have stock below their minimum threshold
     * 
     * @return Report containing items that need to be restocked
     */
    public Report generateShortageReport() {
        // The Report constructor without parameters creates a shortage report
        return new Report();
    }

    /**
     * Generate a report for items in specific categories
     * 
     * @param categories Array of category names
     * @return Report containing items from the specified categories
     */
    public Report generateCategoryReport(String[] categories) {
        return new Report(categories);
    }

    /**
     * Generate a report for defective items within a specific date range
     * 
     * @param startDate Start date for the report
     * @param endDate   End date for the report
     * @return DefectReport containing defective items in the specified date range
     */
    public DefectReport generateDefectReport(Date startDate, Date endDate) {
        return new DefectReport(startDate, endDate);
    }
}
