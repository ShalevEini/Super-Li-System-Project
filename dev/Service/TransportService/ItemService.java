package Service.TransportService;

import DomainLayer.ShipmentsBL.ItemBL;
import DomainLayer.ShipmentsBL.ItemFacade;
import Service.Result;

public class ItemService {
    private ItemFacade itemFacade;
    public  ItemService(ItemFacade itemFacade){
        this.itemFacade=itemFacade;
    }
    public Result<ItemSL> addItem(String name,double weight){
        try {
            ItemBL itemBL=itemFacade.addItem(name,weight);
            ItemSL itemSL=new ItemSL(itemBL);
            return new Result<>(itemSL);
        }catch (Exception e){
            Result<ItemSL> result=new Result<>(e.getMessage());
            return  result;
        }
    }
    public Result<ItemSL> removeItem(String name){
        try {
            ItemBL itemBL=itemFacade.removeItem(name);
            ItemSL itemSL=new ItemSL(itemBL);
            return new Result<>(itemSL);
        }catch (Exception e){
            Result<ItemSL> result=new Result<>(e.getMessage());
            return  result;
        }
    }
    public Result<ItemSL> getItem(String name){
        try {
            ItemBL itemBL=itemFacade.getItem(name);
            ItemSL itemSL=new ItemSL(itemBL);
            return new Result<>(itemSL);
        }catch (Exception e){
            Result<ItemSL> result=new Result<>(e.getMessage());
            return  result;
        }
    }

}
