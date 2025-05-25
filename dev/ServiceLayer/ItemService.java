package ServiceLayer;

import DomainLayer.ItemFacade;
import java.util.Map;
import java.util.HashMap;
import DomainLayer.ItemBL;
import java.util.Date;
import DomainLayer.DefectItem;

public class ItemService {

    private ItemFacade itemFacade = ItemFacade.getInstance();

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
        ItemBL item = itemFacade.getItem(itemName);
        if (item == null) {
            return Response.failure("Item not found");
        }
        return Response.success(new ItemSL(item));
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
        return reportDefectItem(itemName, count, DomainLayer.DefectItem.DefectType.DAMAGED);
    }

    public Response<Void> reportDefectItem(String itemName, int count, DomainLayer.DefectItem.DefectType defectType) {
        try {
            DefectItem defectItem = itemFacade.getDefectItem(itemName, new Date(), defectType);
            if (defectItem != null) {
                defectItem.increaseAmount(count);
            } else {
                DefectItem newDefect = new DefectItem(itemName, new Date(), count, defectType);
                itemFacade.addDefectItem(newDefect);
            }
            itemFacade.removeFromShelf(itemName, count);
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
}
