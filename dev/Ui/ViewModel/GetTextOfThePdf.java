package Ui.ViewModel;

import BuisnessLayer.Inventory.DefectItem;
import BuisnessLayer.Suppliers.ItemBL;
import BuisnessLayer.Suppliers.OrderBL;
import BuisnessLayer.Suppliers.SupplierBL;
import PresentationLayer.Inventory.CategoryController;
import PresentationLayer.Inventory.CategoryPL;
import PresentationLayer.Inventory.ItemController;
import PresentationLayer.Suppliers.ItemPL;
import PresentationLayer.Suppliers.OrderPL;
import PresentationLayer.Suppliers.SupplierPL;
import PresentationLayer.TransportMoulde.*;
import PresentationLayer.WorkerMoudle.*;
import ServiceLayer.Suppliers.ItemSL;
import ServiceLayer.Suppliers.OrderSL;
import ServiceLayer.Suppliers.SupplierSL;

import java.time.LocalDateTime;
import java.util.*;

public class GetTextOfThePdf {
    private BackendController controller;
    private BackendControllerTransport controllerTransport;
    private  PresentationLayer.Suppliers.BackendController backendController=new PresentationLayer.Suppliers.BackendController();
    private ItemController Itemcontroller=new ItemController();
    private CategoryController categoryController=new CategoryController();
    public GetTextOfThePdf() {
        controller=BackendController.getInstance();
        controllerTransport=BackendControllerTransport.getInstance();
    }
    public Map<String, PresentationLayer.Inventory.ItemPL> getAllItems(){
        Map<String, PresentationLayer.Inventory.ItemPL> items = Itemcontroller.getAllItems();
        return items;
    }
    public List<CategoryPL> getAllCateogory(){
        return categoryController.getAllCategories();
    }
    public List<DefectItem> getAllTheDefectedItems(){
        return Itemcontroller.getAllTheDefectedItems();
    }

    public List<ItemModel> getAllTheItems(){
        try {
            return controllerTransport.getAllItems();
        }catch (Exception e){
            return null;
        }
    }
    public List<SiteModel> getAllTheSites(){
        try {
            return controllerTransport.getAllSites();
        }catch (Exception e){
            return null;
        }
    }
    public List<TruckModel> getAllTrucks(){
        try {
            return controllerTransport.getAllTruck();
        }catch (Exception e){
            return null;
        }
    }
    public List<WorkerModel> getAllDriver(){
        try {
            return controller.getAllDriver();
        }catch (Exception e){
            return null;
        }
    }
    public List<TransportModel> getAllTheFutureTransports(){
        try {
            List<TransportModel> transportModels=controllerTransport.getTransportMap();
            List<TransportModel> transportModels1=new ArrayList<>();
            for(TransportModel transportModel:transportModels){
                if(transportModel.getDateTime().isAfter(LocalDateTime.now())){
                    transportModels1.add(transportModel);
                }
            }
            return transportModels1;
        }catch (Exception e){
            return null;
        }
    }
    public List<TransportModel> getAllTheComplitedTransports(){
        try {
            List<TransportModel> transportModels=controllerTransport.getTransportMap();
            List<TransportModel> transportModels1=new ArrayList<>();
            for(TransportModel transportModel:transportModels){
                if(transportModel.getDateTime().isBefore(LocalDateTime.now())){
                    transportModels1.add(transportModel);
                }
            }
            return transportModels1;
        }catch (Exception e){
            return null;
        }
    }
    public Map<BranchModel,List<ShiftModel>> getAllShifts(){
        try {
            Map<BranchModel,List<ShiftModel>> shiftModels=controller.getAllShifts();
            return shiftModels;
        }catch (Exception e){
            return null;
        }
    }
    public List<BranchModel> getAllBranches(){
        try {
            List<BranchModel> branchModels=controller.getAllBranches();
            return branchModels;
        }catch (Exception e){
            return  null;
        }
    }
    public List<RoleModel> getAllRoles(){
        try {
            List<RoleModel> roleModels=controller.getAllRoles();
            return roleModels;
        }catch (Exception e){
            return  null;
        }
    }
    public List<WorkerModel> SeeWorkerDetails() {
        try {
            List<WorkerModel> workerModels=controller.seeWorkersDetails();
            return workerModels;
        }catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
    public Collection<OrderBL> getAllOrders(){
        return backendController.getAllTheOrder();
    }
    public Map<Integer, List<ItemBL>> getAllTheItem(){
        return backendController.getAllTheItem();
    }
    public Map<Integer, SupplierBL> getAllTheSupplier(){
        return backendController.getAllTheSupplier();
    }
    public String buildPdfText() {
        StringBuilder sb = new StringBuilder();
        sb.append("==================== SYSTEM SUMMARY REPORT ====================\n\n");

        // ITEMS
        sb.append("📦 ITEMS\n---------------------------------------------------------------\n");
        for (ItemModel item : getAllTheItems()) {
            sb.append(String.format("• Name   : %-20s Weight: %.2f kg\n", item.getName(), item.getWeight()));
        }

        // SITES
        sb.append("\n🏭 SITES\n---------------------------------------------------------------\n");
        for (SiteModel site : getAllTheSites()) {
            sb.append(String.format("• Address       : %s\n", site.getAddress()));
            sb.append(String.format("  Contact Person: %s\n", site.getContactPerson()));
            sb.append(String.format("  Phone Number  : %s\n", site.getPhoneNumber()));
            sb.append("---------------------------------------------------------------\n");
        }

        // TRUCKS
        sb.append("\n🚚 TRUCKS\n---------------------------------------------------------------\n");
        for (TruckModel truck : getAllTrucks()) {
            sb.append(String.format("• License Plate : %s\n", truck.getLicensePlate()));
            sb.append(String.format("  Model         : %s\n", truck.getModel()));
            sb.append(String.format("  Max Weight    : %.1f kg\n", truck.getMaxWeight()));
            sb.append(String.format("  Truck Weight  : %.1f kg\n", truck.getTruckWeight()));
            sb.append(String.format("  Licenses      : %s\n", truck.getLicensePlate()));
            sb.append("---------------------------------------------------------------\n");
        }

        // DRIVERS
        sb.append("\n👷 DRIVERS\n---------------------------------------------------------------\n");
        for (WorkerModel driver : getAllDriver()) {
            sb.append(driver.toString()).append("\n");
            sb.append("---------------------------------------------------------------\n");
        }

        // FUTURE TRANSPORTS
        sb.append("\n📅 FUTURE TRANSPORTS\n---------------------------------------------------------------\n");
        for (TransportModel t : getAllTheFutureTransports()) {
            sb.append(String.format("• Date & Time       : %s\n", t.getDateTime()));
            sb.append(String.format("  Truck License     : %s\n", t.getTruckLicensePlate()));
            sb.append(String.format("  Driver ID         : %s\n", t.getDriver()));
            sb.append(String.format("  Source Site       : %s\n", t.getSource().getAddress()));
            sb.append(String.format("  Shift Type        : %s\n", t.getShiftType()));
            sb.append(String.format("  Total Weight      : %.1f kg\n", t.getShipmentWeight()));
            sb.append("  Destinations:\n");

            for (TransportDocumentModel doc : t.getDestinations()) {
                sb.append(String.format("    • Branch: %s\n", doc.getDestination().getBranchName()));
                for (Map.Entry<ItemModel, Integer> entry : doc.getItems().entrySet()) {
                    ItemModel item = entry.getKey();
                    int quantity = entry.getValue();
                    double total = item.getWeight() * quantity;
                    sb.append(String.format("      - %s | %.1f kg × %d = %.1f kg\n", item.getName(), item.getWeight(), quantity, total));
                }
                sb.append(String.format("    Total Branch Weight: %.1f kg\n", doc.getItemTotalWeight()));
            }
            sb.append("---------------------------------------------------------------\n");
        }

        // COMPLETED TRANSPORTS
        sb.append("\n✅ COMPLETED TRANSPORTS\n---------------------------------------------------------------\n");
        for (TransportModel t : getAllTheComplitedTransports()) {
            sb.append(t.toString()).append("\n");
            sb.append("---------------------------------------------------------------\n");
        }

        // SHIFTS
        sb.append("\n📋 SHIFTS\n---------------------------------------------------------------\n");
        Map<BranchModel, List<ShiftModel>> shiftMap = getAllShifts();
        if (shiftMap != null) {
            for (Map.Entry<BranchModel, List<ShiftModel>> entry : shiftMap.entrySet()) {
                BranchModel branch = entry.getKey();
                sb.append(String.format("🏪 Branch: %s\n", branch.getBranchName()));
                for (ShiftModel shift : entry.getValue()) {
                    sb.append("  ------------------ Shift ------------------\n");
                    sb.append(String.format("  Date       : %s\n", shift.getDate()));
                    sb.append(String.format("  Type       : %s\n", shift.getWhichShift()));
                    sb.append(String.format("  Duration   : %.1f hours\n", shift.getTime()));
                    sb.append("  Assigned Workers:\n");

                    Dictionary<String, List<String>> workersByRole = shift.getWorkers();
                    Enumeration<String> roles = workersByRole.keys();
                    while (roles.hasMoreElements()) {
                        String role = roles.nextElement();
                        List<String> workerIds = workersByRole.get(role);
                        sb.append(String.format("    • %-18s: %s\n", role, String.join(", ", workerIds)));
                    }
                    sb.append("  -------------------------------------------\n");
                }
                sb.append("---------------------------------------------------------------\n");
            }
        }

        // BRANCHES
        sb.append("\n🏢 BRANCHES\n---------------------------------------------------------------\n");
        for (BranchModel branch : getAllBranches()) {
            sb.append(branch.toString()).append("\n");
        }

        // ROLES
        sb.append("\n💼 ROLES\n---------------------------------------------------------------\n");
        for (RoleModel role : getAllRoles()) {
            sb.append(String.format("• %s\n", role.getRoleName()));
        }

        // WORKERS
        sb.append("\n🧑‍🏭 WORKERS\n---------------------------------------------------------------\n");
        for (WorkerModel worker : SeeWorkerDetails()) {
            sb.append(worker.toString()).append("\n");
            sb.append("---------------------------------------------------------------\n");
        }
// SUPPLIER ITEMS
        sb.append("\n📦 SUPPLIER ITEMS\n---------------------------------------------------------------\n");
        for (Map.Entry<Integer, List<ItemBL>> entry : getAllTheItem().entrySet()) {
            int supplierId = entry.getKey();
            sb.append(String.format("Supplier ID: %d\n", supplierId));
            for (ItemBL item : entry.getValue()) {
                ItemSL itemSL=new ItemSL(item);
                ItemPL itemPL=new ItemPL(itemSL);
                sb.append(String.format("  - %s\n", itemPL.toString()));
            }
            sb.append("---------------------------------------------------------------\n");
        }

// SUPPLIERS
        sb.append("\n🏢 SUPPLIERS\n---------------------------------------------------------------\n");
        for (Map.Entry<Integer, SupplierBL> entry : getAllTheSupplier().entrySet()) {
            SupplierSL supplierSL=new SupplierSL(entry.getValue());
            SupplierPL supplierPL=new SupplierPL(supplierSL);
            sb.append(String.format("%s\n", supplierPL.toString()));
        }
        sb.append("---------------------------------------------------------------\n");

// ORDERS
        sb.append("\n🧾 ORDERS\n---------------------------------------------------------------\n");
        for (OrderBL order : getAllOrders()) {
            OrderSL orderSL=new OrderSL(order);
            OrderPL orderPL=new OrderPL(orderSL);
            sb.append(String.format("%s\n", orderPL.toString()));
        }
        sb.append("---------------------------------------------------------------\n");

        sb.append("\n==================== END OF REPORT ====================\n");

        // CATEGORIES
        sb.append("\n📚 CATEGORIES\n---------------------------------------------------------------\n");
        for (CategoryPL category : getAllCateogory()) {
            sb.append(String.format("• %s\n", category.toString()));
        }

        // INVENTORY ITEMS
        sb.append("\n📦 INVENTORY ITEMS\n---------------------------------------------------------------\n");
        for (Map.Entry<String, PresentationLayer.Inventory.ItemPL> entry : getAllItems().entrySet()) {
            sb.append(entry.getValue().toString()).append("\n\n");
        }

        // DEFECTED ITEMS
        sb.append("\n❌ DEFECTED ITEMS\n---------------------------------------------------------------\n");
        for (DefectItem defect : getAllTheDefectedItems()) {
            sb.append(defect.toString()).append("\n\n");
        }
        return sb.toString();
    }
}
