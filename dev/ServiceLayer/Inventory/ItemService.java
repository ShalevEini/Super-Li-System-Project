package ServiceLayer.Inventory;

import BuisnessLayer.Inventory.ItemFacade;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import BuisnessLayer.Inventory.ItemBL;
import java.util.Date;
import BuisnessLayer.Inventory.DefectItem;

public class ItemService {

    private ItemFacade itemFacade = ItemFacade.getInstance();

    public ItemService(BuisnessLayer.Inventory.ItemFacade itemFacade) {
        this.itemFacade = itemFacade;
    }

    public Response<Void> addItem(String name, String location, String manufacturer, float initialPrice,
            String[] categories, int minAmount) {
        try {
            ItemBL item = new ItemBL(name, location, manufacturer, initialPrice, categories, minAmount);
            itemFacade.addItem(item);
            return Response.success(null);
        } catch (Exception e) {
            return Response.failure("Failed to add item: " + e.getMessage());
        }
    }

    public Response<Void> setItemDiscount(String itemName, float discount) {
        try {
            itemFacade.setDiscount(itemName, discount);
            return Response.success(null);
        } catch (Exception e) {
            return Response.failure("Failed to set discount: " + e.getMessage());
        }
    }

    public Response<ItemSL> getItem(String itemName) {
        try {
            ItemBL item = itemFacade.getItem(itemName);
            return Response.success(new ItemSL(item));

        }catch (Exception e){
            return Response.failure("Item not found");
        }

    }

    public Response<Map<String, ItemSL>> getAllItems() {
        Map<String, ItemSL> itemsSL = new HashMap<>();
        Map<String, ItemBL> itemsBL = itemFacade.getItems();
        for (Map.Entry<String, ItemBL> entry : itemsBL.entrySet()) {
            itemsSL.put(entry.getKey(), new ItemSL(entry.getValue()));
        }
        return Response.success(itemsSL);
    }

    public Response<Void> addStock(String itemName, int count) {
        try {
            itemFacade.addToWearehouseCount(itemName, count);
            return Response.success(null);
        } catch (Exception e) {
            return Response.failure("Failed to add stock: " + e.getMessage());
        }
    }

    public Response<Void> moveToShelf(String itemName, int count) {
        try {
            itemFacade.moveToShelf(itemName, count);
            return Response.success(null);
        } catch (Exception e) {
            return Response.failure("Failed to move to shelf: " + e.getMessage());
        }
    }

    public Response<Void> removeFromShelf(String itemName, int count) {
        try {
            itemFacade.removeFromShelf(itemName, count);
            return Response.success(null);
        } catch (Exception e) {
            return Response.failure("Failed to remove from shelf: " + e.getMessage());
        }
    }

    public Response<Void> reportDefectItem(String itemName, int count) {
        return reportDefectItem(itemName, count, BuisnessLayer.Inventory.DefectItem.DefectType.DAMAGED);
    }

    public Response<Void> reportDefectItem(String itemName, int count, BuisnessLayer.Inventory.DefectItem.DefectType defectType) {
        try {
//            DefectItem defectItem = itemFacade.getDefectItem(itemName, new Date(), defectType);
                DefectItem newDefect = new DefectItem(itemName, new Date(), count, defectType);
                itemFacade.addDefectItem(newDefect);
//            itemFacade.removeFromShelf(itemName, count);
            return Response.success(null);
        } catch (Exception e) {
            return Response.failure("Failed to report defect item: " + e.getMessage());
        }
    }

    public Response<Boolean> needsRestock(String itemName) {
        ItemBL item = itemFacade.getItem(itemName);
        if (item == null) {
            return Response.failure("Item not found");
        }
        return Response.success(item.getTotalCount() < item.getMinAmount());
    }
    public Response<List<DefectItem>> getAllTheDefectedItems(){
        try {
            return Response.success(itemFacade.getDefectItems());

        }catch (Exception e){
            return Response.failure(e.getMessage());
        }
    }
}
