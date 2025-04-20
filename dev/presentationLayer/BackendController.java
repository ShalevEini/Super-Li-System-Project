package presentationLayer;

import BuisnessLayer.ItemBL;
import BuisnessLayer.ItemFacade;
import BuisnessLayer.OrderBL;
import BuisnessLayer.SupplierBL;
import ServiceLayer.ItemSL;
import ServiceLayer.OrderSL;
import ServiceLayer.ServiceFactory;
import ServiceLayer.SupplierSL;
import Utils.DeliveryMethod;

import java.util.Date;

public class BackendController {
    private final ServiceFactory serviceFactory;

    public BackendController() {
        this.serviceFactory = ServiceFactory.getInstance();
    }


    //Supplier
    public SupplierPL addSupplier(int id, String name, String bankAccount, DeliveryMethod deliveryMethod){
        SupplierSL supplierSL = serviceFactory.getSupplierService().addSupplier(id, name, bankAccount, deliveryMethod);
        return new SupplierPL(supplierSL);
    }

    public SupplierPL removeSupplier(int id){
        SupplierSL supplierSL = serviceFactory.getSupplierService().removeSupplier(id);
        return new SupplierPL(supplierSL);
    }

    public SupplierPL getSupplier(int id){
        SupplierSL supplierSL = serviceFactory.getSupplierService().getSupplier(id);
        return new SupplierPL(supplierSL);
    }


    //Order
    public OrderPL createOrder(int orderId, int supplierId, String supplierName, String contactName, String contactPhone, String contactEmail, Date orderDate, DeliveryMethod deliveryMethod) {
        OrderSL orderSL = serviceFactory.getOrderService().createOrder(orderId, supplierId, supplierName, contactName, contactPhone, contactEmail, orderDate, deliveryMethod);
        return new OrderPL(orderSL);
    }

    public OrderPL markOrderAsDelivered(int orderId, Date deliveryDate) {
        OrderSL orderSL = serviceFactory.getOrderService().markOrderAsDelivered(orderId, deliveryDate);
        return new OrderPL(orderSL);

    }

    public OrderPL getOrder(int orderId) {
        OrderSL orderSL = serviceFactory.getOrderService().getOrder(orderId);
        return new OrderPL(orderSL);
    }

    public OrderPL updateTotalCost(int orderId){
        OrderSL orderSL = serviceFactory.getOrderService().updateTotalCost(orderId);
        return new OrderPL(orderSL);
    }


    //Item
    public ItemPL addItem(int itemId, int supplierCatalogNumber, int supplierId, double price){
        ItemSL itemSL = serviceFactory.getItemService().addItem(itemId, supplierCatalogNumber, supplierId, price);
        return new ItemPL(itemSL);
    }

    public ItemPL getItem(int supplierId, int catalogNumber){
        ItemSL itemSL = serviceFactory.getItemService().getItem(supplierId, catalogNumber);
        return new ItemPL(itemSL);
    }

    public ItemPL removeItem(int supplierId, int catalogNumber){
        ItemSL itemSL = serviceFactory.getItemService().removeItem(supplierId, catalogNumber);
        return new ItemPL(itemSL);
    }

    public void addItemToOrder(int orderId, int supplierId, int catalogNumber, int quantity) {
        ItemSL itemSL = serviceFactory.getItemService().getItem(supplierId, catalogNumber);
        serviceFactory.getOrderService().addItemToOrder(orderId, itemSL, quantity);
    }


}
