package ServiceLayer;

import BuisnessLayer.ItemFacade;
import BuisnessLayer.OrderFacade;
import BuisnessLayer.SupplierFacade;

import java.sql.Connection;

public class ServiceFactory {
    private static ServiceFactory instance;
    SupplierService supplierService;
    OrderService orderService;
    ItemService itemService;

    private ServiceFactory() {
        OrderFacade orderFacade = OrderFacade.getInstance();
        ItemFacade itemFacade = ItemFacade.getInstance();
        SupplierFacade supplierFacade = SupplierFacade.getInstance();
        this.orderService = new OrderService(orderFacade);
        this.itemService = new ItemService(itemFacade);
        this.supplierService = new SupplierService(supplierFacade);
    }

    public static ServiceFactory getInstance() {
        if (instance == null)
            instance = new ServiceFactory();
        return instance;
    }

    public SupplierService getSupplierService() {
        return supplierService;
    }

    public OrderService getOrderService() {
        return orderService;
    }

    public ItemService getItemService() {
        return itemService;
    }

}
