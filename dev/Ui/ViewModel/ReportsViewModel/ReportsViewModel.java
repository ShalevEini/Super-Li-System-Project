package Ui.ViewModel.ReportsViewModel;

import PresentationLayer.Inventory.*;

import java.util.Date;
import java.util.List;

public class ReportsViewModel {
    private CategoryController categoryController=new CategoryController();

    private ReportController controller=new ReportController();
    public ReportsViewModel(){

    }
    public Report generateShortageReport(){
        Report report = controller.generateShortageReport();

        return report;
    }
    public Report generateCategoryReport(String[] categories){
        Report report = controller.generateCategoryReport(categories);

        return report;
    }
    public DefectReport generateDefectReport(Date startDate, Date endDate){
        DefectReport report = controller.generateDefectReport(startDate, endDate);

        return report;
    }
    public List<CategoryPL> getAllCateogory(){
        return categoryController.getAllCategories();
    }

}
