package presentationLayer;

import BuisnessLayer.*;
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

    public Response<Void> addAgreement(Agreement agreement) {
        try {
            serviceFactory.getSupplierService().addAgreement(agreement);
            return new Response<>((Void) null);
        } catch (Exception e) {
            return new Response<>(e.getMessage());
        }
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
        return serviceFactory.getOrderService().addItemToOrder(orderId, supplierId, catalogNumber, quantity);
    }


    public Response<Void> refreshOrders(int supplierId, int catalogNumber) {
        return serviceFactory.getOrderService().refreshOrders(supplierId, catalogNumber);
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

    public Response<Void> addDiscountToItem(int supplierId, int catalogNumber, int quantity, double discount) {
        var response = serviceFactory.getItemService().addDiscountToItem(supplierId, catalogNumber, quantity, discount);
        var refreshResponse = refreshOrders(supplierId, catalogNumber);
        if (refreshResponse.getErrorMessage() != null) {
            System.out.println("Orders were not refreshed properly: " + refreshResponse.getErrorMessage());
        }
        return response;
    }



}
