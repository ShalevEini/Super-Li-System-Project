package ServiceLayer;

import BuisnessLayer.Inventory.CategoryFacade;
import BuisnessLayer.Suppliers.ItemFacade;
import BuisnessLayer.Suppliers.OrderFacade;
import BuisnessLayer.Suppliers.SupplierFacade;
import ServiceLayer.Inventory.CategoryService;
import ServiceLayer.Suppliers.ItemService;
import ServiceLayer.Suppliers.OrderService;
import ServiceLayer.Suppliers.SupplierService;

public class ServiceFactory {
    private static ServiceFactory instance;
    ServiceLayer.Suppliers.SupplierService supplierService;
    ServiceLayer.Suppliers.OrderService orderService;
    ServiceLayer.Suppliers.ItemService itemServiceSU;
    ServiceLayer.Inventory.ItemService itemServiceIU;
    CategoryService categoryService;

    private ServiceFactory() {
        OrderFacade orderFacade = OrderFacade.getInstance();
        ItemFacade itemFacadeSU = ItemFacade.getInstance();
        CategoryFacade categoryFacadeIU = CategoryFacade.getInstance();
        BuisnessLayer.Inventory.ItemFacade itemFacadeIU = BuisnessLayer.Inventory.ItemFacade.getInstance();
        SupplierFacade supplierFacade = SupplierFacade.getInstance();
        this.orderService = new ServiceLayer.Suppliers.OrderService(orderFacade);
        this.itemServiceSU = new ServiceLayer.Suppliers.ItemService(itemFacadeSU);
        this.supplierService = new ServiceLayer.Suppliers.SupplierService(supplierFacade);
        this.itemServiceIU = new ServiceLayer.Inventory.ItemService(itemFacadeIU);
        this.categoryService = CategoryService.getInstance(categoryFacadeIU);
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

    public ItemService getItemServiceSU() {
        return itemServiceSU;
    }

    public CategoryService getCategoryService() {
        return categoryService;
    }

    public ServiceLayer.Inventory.ItemService getItemServiceIU() {
        return itemServiceIU;
    }


}
