package PresentationLayer.Screens;

import BuisnessLayer.Inventory.DefectItem;
import BuisnessLayer.Suppliers.ItemBL;
import BuisnessLayer.Suppliers.OrderBL;
import BuisnessLayer.Suppliers.SupplierBL;
import DomainLayer.Shift.ShiftBL;
import General.GlobalContext;
import PresentationLayer.Inventory.CategoryController;
import PresentationLayer.Inventory.CategoryPL;
import PresentationLayer.Inventory.ItemController;
import PresentationLayer.Inventory.ReportController;
import PresentationLayer.Suppliers.ItemPL;
import PresentationLayer.Suppliers.OrderPL;
import PresentationLayer.Suppliers.SupplierPL;
import PresentationLayer.TransportMoulde.*;
import PresentationLayer.WorkerMoudle.*;
import Service.ServiceFactory;
import ServiceLayer.Suppliers.ItemSL;
import ServiceLayer.Suppliers.OrderSL;
import ServiceLayer.Suppliers.SupplierSL;
import Ui.ViewModel.GetTextOfThePdf;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

import javax.swing.*;
import java.io.File;
import java.io.FileOutputStream;
public class ManagerScreen {
    private BackendControllerTransport backendControllerTransport;
    private BackendController backendController;
    private final PresentationLayer.Suppliers.BackendController controller = new PresentationLayer.Suppliers.BackendController();
    private  CategoryController categoryController;
    private  ItemController itemController;
    private  ReportController reportController;

    public ManagerScreen() {
        this.backendControllerTransport = BackendControllerTransport.getInstance();
        this.backendController=BackendController.getInstance();
        this.categoryController = new CategoryController();
        this.itemController = new ItemController();
        this.reportController = new ReportController();
        ServiceFactory.getInstance().LoadData();
    }
    public void show() {
        Scanner reader = new Scanner(System.in);
        while (true) {
            displayOptions();
            String answer = reader.nextLine();
            boolean logout =processSelection(answer);
            if(logout){
                break;
            }
        }
    }


    private void displayOptions() {
        System.out.println("\n*** Shipment Manager Menu ***");


        System.out.println("1. View Shipments Completed");
        System.out.println("2. Find Transport");
        System.out.println("3. View Shipments Not Completed");
        System.out.println("4. Get All Trucks");
        System.out.println("5. Get All Sites");
        System.out.println("6. Get All Items");
        System.out.println("7. Get All Drivers");
        System.out.println("8. Show All Shifts");
        System.out.println("9. Show All Branches");
        System.out.println("10. Show All Roles");
        System.out.println("11. See Worker Details");
        System.out.println("12. Create pdf of data");
        System.out.println("13. Show Supplier");
        System.out.println("14. Show All Orders");
        System.out.println("15. Show All Items");
        System.out.println("16. Show All The Items");
        System.out.println("17. Show All The Categories");
        System.out.println("18. Show All The Defected items");
        if(GlobalContext.isLogin){
            System.out.println("19. logout");
        }
        System.out.print("Your choice: ");
    }
    private boolean processSelection(String selection) {
        switch (selection) {
            case "1" -> {
                getTransportMapComplited();
                return  false;
            }
            case "2" -> {
                findTransport();
                return  false;
            }
            case "3" -> {
                getTransportMapNotComplited();
                return  false;
            }
            case "4" -> {
                printTruck();
                return  false;
            }
            case "5" -> {
                printSite();
                return  false;
            }
            case "6" -> {
                printItem();
                return  false;
            }
            case "7" -> {
                printDriver();
                return  false;
            }
            case "8" -> {
                printAllTheShift();
                return  false;
            }
            case "9" -> {
                printAllTheBranches();
                return  false;
            }
            case "10" -> {
                printAllTheRoles();
                return  false;
            }
            case "11" -> {
                try {
                    List<WorkerModel> workerModels=backendController.seeWorkersDetails();
                    for(WorkerModel w:workerModels){
                        System.out.println(w.toString());
                    }
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }
                return  false;
            }
            case "12" -> {
                createPdfFromText();
                return  false;
            }
            case "13" -> {
                Map<Integer, SupplierBL> supplierPLS=controller.getAllTheSupplier();
                System.out.println("the suppliers");
                for(Map.Entry<Integer,SupplierBL> entry:supplierPLS.entrySet()){
                    SupplierSL supplierSL=new SupplierSL(entry.getValue());
                    SupplierPL supplierPL=new SupplierPL(supplierSL);
                    System.out.println(supplierPL.toString());
                }
                return  false;

            }
            case "14" -> {
                Collection<OrderBL> orderPLS=controller.getAllTheOrder();
                System.out.println("orders");
                for(OrderBL orderBL:orderPLS){
                    OrderSL orderSL=new OrderSL(orderBL);
                    OrderPL orderPL=new OrderPL(orderSL);
                    System.out.println(orderPL.toString());
                }
                return  false;

            }
            case "15" -> {
                Map<Integer, List<ItemBL>> orderPLS=controller.getAllTheItem();
                for(Map.Entry<Integer, List<ItemBL>> entry:orderPLS.entrySet()){
                    System.out.println("the supplier: "+entry.getKey());
                    for (ItemBL itemBL: entry.getValue()){
                        ItemSL itemSL=new ItemSL(itemBL);
                        ItemPL itemPL=new ItemPL(itemSL);
                        System.out.println(itemPL.toString());
                    }
                }
                return  false;


            }
            case "16" -> {
                showAllTheItem();
                return  false;

            }
            case "18" -> {
                showAllTheDefectedItem();
                return  false;
            }
            case "17" -> {
                List<CategoryPL> categoryPLS=categoryController.getAllCategories();
                for(CategoryPL categoryPL:categoryPLS){
                    System.out.println(categoryPL);
                }
                return  false;
            }
            case "19" -> {
                if(GlobalContext.isLogin){
                    BackendController.getInstance().logout("1");
                }
                return GlobalContext.isLogin;
            }
            default -> System.out.println("Unexpected value: " + selection);
        };
        return false;
    }
    public void getTransportMapComplited(){
        try {
            List<TransportModel> transportModelList=backendControllerTransport.getTransportMap();
            System.out.println("the transports");
            for (TransportModel transportModel:transportModelList){
                if(transportModel.getDateTime().isBefore(LocalDateTime.now())){
                    System.out.println(transportModel.toString());
                }
            }
        }catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    public void findTransport(){
        try {
            Scanner scanner=new Scanner(System.in);

            System.out.println("enter a date");
            LocalDateTime dateTime = getDate();
            if (dateTime == null) {
                return;
            }
            System.out.println("whichShift?\n1 - day shift\n2- night shift");

            ShiftBL.shiftType type1 = parseShiftType(scanner.nextLine());
            if (type1 == null) {
                System.out.println("illegal choice");
                return;
            }
            System.out.println("enter a workerId");
            String workerId= scanner.nextLine();
            System.out.println("enter a Truck");
            String TruckId= scanner.nextLine();
            TransportModel transportModel=backendControllerTransport.findTransport(workerId,dateTime,TruckId,type1);
            System.out.println(transportModel.toString());
        }catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    public void getTransportMapNotComplited(){
        try {
            List<TransportModel> transportModelList=backendControllerTransport.getTransportMap();
            System.out.println("the transports");
            for (TransportModel transportModel:transportModelList){
                if(transportModel.getDateTime().isAfter(LocalDateTime.now())){
                    System.out.println(transportModel.toString());
                }
            }
        }catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    public void printTruck(){
        List<TruckModel> truckModels=backendControllerTransport.getAllTruck();
        System.out.println("the truck");
        for(TruckModel truckModel:truckModels){
            System.out.println(truckModel.toString());
        }
    }
    public void printSite(){
        List<SiteModel> siteModels=backendControllerTransport.getAllSites();
        System.out.println("the sites");
        for(SiteModel siteModel:siteModels){
            System.out.println(siteModel.toString());
        }
    }
    public void printItem(){
        List<ItemModel> itemModels=backendControllerTransport.getAllItems();
        System.out.println("the items");
        for(ItemModel itemModel:itemModels){
            System.out.println(itemModel.toString());
        }
    }
    public void printDriver(){
        List<WorkerModel> workerModels=backendController.getAllDriver();
        System.out.println("the drivers");
        for(WorkerModel workerModel:workerModels){
            System.out.println(workerModel.toString());
        }
    }
    public void printAllTheShift() {
        Map<BranchModel, List<ShiftModel>> shifts = backendController.getAllShifts();

        System.out.println("\n All Scheduled Shifts by Branch");
        System.out.println("====================================\n");

        if (shifts.isEmpty()) {
            System.out.println("No shifts found.\n");
            return;
        }

        for (Map.Entry<BranchModel, List<ShiftModel>> entry : shifts.entrySet()) {
            BranchModel branch = entry.getKey();
            List<ShiftModel> shiftList = entry.getValue();

            System.out.println(branch);  // משתמש ב־toString() המעוצב של BranchModel

            if (shiftList.isEmpty()) {
                System.out.println("  No shifts scheduled for this branch.\n");
            } else {
                for (ShiftModel shift : shiftList) {
                    System.out.println(shift);  // משתמש ב־toString() המעוצב של ShiftModel
                }
            }

            System.out.println("------------------------------------\n");
        }
    }
    public void printAllTheBranches() {
        List<BranchModel> branchModels = backendController.getAllBranches();

        System.out.println("\n All Branches");
        System.out.println("==========================\n");

        if (branchModels == null || branchModels.isEmpty()) {
            System.out.println("No branches available.\n");
            return;
        }

        for (BranchModel branch : branchModels) {
            System.out.println(branch);  // מניח ש־toString של BranchModel מעוצב
            System.out.println("--------------------------\n");
        }
    }
    public void printAllTheRoles() {
        List<RoleModel> allRoles = backendController.getAllRoles();  // מניח שזו רשימה של RoleModel

        System.out.println("\n All Defined Roles");
        System.out.println("========================\n");

        if (allRoles == null || allRoles.isEmpty()) {
            System.out.println("No roles defined.\n");
            return;
        }

        int index = 1;
        for (RoleModel role : allRoles) {
            System.out.println(index++ + ". " + role);  // משתמש ב־toString() של RoleModel
        }

        System.out.println("\n========================");
    }

        public void createPdfFromText() {
            try {
                GetTextOfThePdf getTextOfThePdf=new GetTextOfThePdf();
                String text=getTextOfThePdf.buildPdfText();
                JFileChooser fileChooser = new JFileChooser();
                fileChooser.setDialogTitle("Save PDF");
                fileChooser.setSelectedFile(new File("SwingDocumentOverview.pdf"));

                int userSelection = fileChooser.showSaveDialog(null);
                if (userSelection != JFileChooser.APPROVE_OPTION) return;

                File fileToSave = fileChooser.getSelectedFile();

                Document pdfDoc = new Document();
                PdfWriter.getInstance(pdfDoc, new FileOutputStream(fileToSave));
                pdfDoc.open();

                // Split long text into lines to keep formatting
                for (String line : text.split("\n")) {
                    pdfDoc.add(new Paragraph(line));
                }

                pdfDoc.close();

                JOptionPane.showMessageDialog(null, "PDF created:\n" + fileToSave.getAbsolutePath());
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error while creating PDF:\n" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }


    private ShiftBL.shiftType parseShiftType(String type) {
        if (type.equals("1"))
            return ShiftBL.shiftType.Day;
        else if (type.equals("2"))
            return ShiftBL.shiftType.Night;
        else
            return null;
    }
    public static LocalDateTime getDate() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter date and time (format: dd/MM/yyyy HH:mm): ");
        String input = scanner.nextLine();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        try {
            return LocalDateTime.parse(input, formatter);
        } catch (Exception e) {
            System.out.println("Invalid format. Please use dd/MM/yyyy HH:mm");
            return null;
        }
    }
    public void showAllTheItem(){
        Map<String, PresentationLayer.Inventory.ItemPL> itemPLMap=itemController.getAllItems();
        for(Map.Entry<String, PresentationLayer.Inventory.ItemPL> entry:itemPLMap.entrySet()){
            System.out.println(entry.getValue().toString());
        }

    }
    public void showAllTheDefectedItem(){
        List<DefectItem> itemPLMap=itemController.getAllTheDefectedItems();
        for(DefectItem defectItem: itemPLMap){
            System.out.println(defectItem.toString());
        }

    }
}
