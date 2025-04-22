package presentationLayer;

import BuisnessLayer.ItemBL;
import BuisnessLayer.ItemFacade;
import BuisnessLayer.OrderBL;
import BuisnessLayer.SupplierBL;
import ServiceLayer.*;
import Utils.DeliveryMethod;

import java.util.Date;

public class BackendController {
    private final ServiceFactory serviceFactory;

    public BackendController() {
        this.serviceFactory = ServiceFactory.getInstance();
    }


    // Supplier
    public Response<SupplierPL> addSupplier(int id, String name, String bankAccount, DeliveryMethod deliveryMethod){
        var response = serviceFactory.getSupplierService().addSupplier(id, name, bankAccount, deliveryMethod);
        return response.getErrorMessage() == null ?
                new Response<>(new SupplierPL(response.getData())) :
                new Response<>(response.getErrorMessage());
    }

    public Response<SupplierPL> removeSupplier(int id){
        var response = serviceFactory.getSupplierService().removeSupplier(id);
        return response.getErrorMessage() == null ?
                new Response<>(new SupplierPL(response.getData())) :
                new Response<>(response.getErrorMessage());
    }

    public Response<SupplierPL> getSupplier(int id){
        var response = serviceFactory.getSupplierService().getSupplier(id);
        return response.getErrorMessage() == null ?
                new Response<>(new SupplierPL(response.getData())) :
                new Response<>(response.getErrorMessage());
    }

    // Order
    public Response<OrderPL> createOrder(int orderId, int supplierId, String supplierName, String contactName, String contactPhone, String contactEmail, Date orderDate, DeliveryMethod deliveryMethod) {
        var response = serviceFactory.getOrderService().createOrder(orderId, supplierId, supplierName, contactName, contactPhone, contactEmail, orderDate, deliveryMethod);
        return response.getErrorMessage() == null ?
                new Response<>(new OrderPL(response.getData())) :
                new Response<>(response.getErrorMessage());
    }

    public Response<OrderPL> markOrderAsDelivered(int orderId, Date deliveryDate) {
        var response = serviceFactory.getOrderService().markOrderAsDelivered(orderId, deliveryDate);
        return response.getErrorMessage() == null ?
                new Response<>(new OrderPL(response.getData())) :
                new Response<>(response.getErrorMessage());
    }

    public Response<OrderPL> getOrder(int orderId) {
        var response = serviceFactory.getOrderService().getOrder(orderId);
        return response.getErrorMessage() == null ?
                new Response<>(new OrderPL(response.getData())) :
                new Response<>(response.getErrorMessage());
    }

    public Response<OrderPL> updateTotalCost(int orderId){
        var response = serviceFactory.getOrderService().updateTotalCost(orderId);
        return response.getErrorMessage() == null ?
                new Response<>(new OrderPL(response.getData())) :
                new Response<>(response.getErrorMessage());
    }

    public Response<Void> addItemToOrder(int orderId, int supplierId, int catalogNumber, int quantity) {
        var itemResponse = getItem(supplierId, catalogNumber);
        if (itemResponse.getErrorMessage() != null) {
            return new Response<>(itemResponse.getErrorMessage());
        }

        ItemPL item = itemResponse.getData();
        ItemSL itemSL = new ItemSL(item.getItemName(), item.getSupplierId(), item.getSupplierCatalogNumber(), item.getPrice());

        var response = serviceFactory.getOrderService().addItemToOrder(orderId, itemSL, quantity);
        if (response.getErrorMessage() != null) {
            return new Response<>(response.getErrorMessage());
        }

        return new Response<>((Void) null);
    }


    // Item
    public Response<ItemPL> addItem(String name, int supplierCatalogNumber, int supplierId, double price){
        var response = serviceFactory.getItemService().addItem(name, supplierId, supplierCatalogNumber, price);
        return response.getErrorMessage() == null ?
                new Response<>(new ItemPL(response.getData())) :
                new Response<>(response.getErrorMessage());
    }

    public Response<ItemPL> getItem(int supplierId, int catalogNumber){
        var response = serviceFactory.getItemService().getItem(supplierId, catalogNumber);
        return response.getErrorMessage() == null ?
                new Response<>(new ItemPL(response.getData())) :
                new Response<>(response.getErrorMessage());
    }

    public Response<ItemPL> removeItem(int supplierId, int catalogNumber){
        var response = serviceFactory.getItemService().removeItem(supplierId, catalogNumber);
        return response.getErrorMessage() == null ?
                new Response<>(new ItemPL(response.getData())) :
                new Response<>(response.getErrorMessage());
    }

}
