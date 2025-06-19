package PresentationLayer.Suppliers;

import BuisnessLayer.Suppliers.Agreement;
import ServiceLayer.Suppliers.Response;
import Utils.Suppliers.Day;
import Utils.Suppliers.DeliveryMethod;
import ServiceLayer.ServiceFactory;
import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import BuisnessLayer.Suppliers.*;

public class BackendController {
    private final ServiceFactory serviceFactory;

    public BackendController() {
        this.serviceFactory = ServiceFactory.getInstance();
    }


    // Supplier
    public ServiceLayer.Suppliers.Response<SupplierPL> addSupplier(int id, String name, String bankAccount, DeliveryMethod deliveryMethod,String phone,String email) {
        var response = serviceFactory.getSupplierService().addSupplier(id, name, bankAccount, deliveryMethod,phone,email);
        return response.getErrorMessage() == null ?
                new ServiceLayer.Suppliers.Response<>(new SupplierPL(response.getData())) :
                new ServiceLayer.Suppliers.Response<>(response.getErrorMessage());
    }

    public ServiceLayer.Suppliers.Response<SupplierPL> removeSupplier(int id) {
        var response = serviceFactory.getSupplierService().removeSupplier(id);
        return response.getErrorMessage() == null ?
                new ServiceLayer.Suppliers.Response<>(new SupplierPL(response.getData())) :
                new ServiceLayer.Suppliers.Response<>(response.getErrorMessage());
    }

    public ServiceLayer.Suppliers.Response<SupplierPL> getSupplier(int id) {
        var response = serviceFactory.getSupplierService().getSupplier(id);
        return response.getErrorMessage() == null ?
                new ServiceLayer.Suppliers.Response<>(new SupplierPL(response.getData())) :
                new ServiceLayer.Suppliers.Response<>(response.getErrorMessage());
    }

    public ServiceLayer.Suppliers.Response<Boolean> addAgreement(Agreement agreement) {
        try {
            serviceFactory.getSupplierService().addAgreement(agreement);
            return new ServiceLayer.Suppliers.Response<>( true);
        } catch (Exception e) {
            return new ServiceLayer.Suppliers.Response<Boolean>(e.getMessage());
        }
    }

    public ServiceLayer.Suppliers.Response<Void> addItemToAgreement(int supplierId, int agreementId, int catalogNumber) {
        try {
            serviceFactory.getSupplierService().addItemToAgreement(supplierId, agreementId, catalogNumber);
            return new ServiceLayer.Suppliers.Response<>((Void) null);
        } catch (Exception e) {
            return new ServiceLayer.Suppliers.Response<>(e.getMessage());
        }
    }

    public ServiceLayer.Suppliers.Response<Void> clearDatabase() {
        serviceFactory.getOrderService().clearAllData();
        serviceFactory.getItemServiceSU().clearAllData();
        return serviceFactory.getSupplierService().clearAllData();
    }


    // Order
    public ServiceLayer.Suppliers.Response<OrderPL> createOrder(int orderId, int supplierId, LocalDate orderDate, DeliveryMethod deliveryMethod) {
        var response = serviceFactory.getOrderService().createOrder(orderId, supplierId, orderDate, deliveryMethod);
        return response.getErrorMessage() == null ?
                new ServiceLayer.Suppliers.Response<>(new OrderPL(response.getData())) :
                new ServiceLayer.Suppliers.Response<>(response.getErrorMessage());
    }

    public ServiceLayer.Suppliers.Response<OrderPL> markOrderAsDelivered(int orderId, LocalDate deliveryDate,int s) {
        var response = serviceFactory.getOrderService().markOrderAsDelivered(orderId, deliveryDate,s);
        return response.getErrorMessage() == null ?
                new ServiceLayer.Suppliers.Response<>(new OrderPL(response.getData())) :
                new ServiceLayer.Suppliers.Response<>(response.getErrorMessage());
    }

    public ServiceLayer.Suppliers.Response<OrderPL> getOrder(int orderId,int s,LocalDate date) {
        var response = serviceFactory.getOrderService().getOrder(orderId,s,date);
        return response.getErrorMessage() == null ?
                new ServiceLayer.Suppliers.Response<>(new OrderPL(response.getData())) :
                new ServiceLayer.Suppliers.Response<>(response.getErrorMessage());
    }

//    public ServiceLayer.Suppliers.Response<OrderPL> updateTotalCost(int orderId) {
//        var response = serviceFactory.getOrderService().updateTotalCost(orderId);
//        return response.getErrorMessage() == null ?
//                new ServiceLayer.Suppliers.Response<>(new OrderPL(response.getData())) :
//                new ServiceLayer.Suppliers.Response<>(response.getErrorMessage());
//    }

    public ServiceLayer.Suppliers.Response<Boolean> addItemToOrder(int orderId, int supplierId, int catalogNumber, int quantity,LocalDate date) {
        return serviceFactory.getOrderService().addItemToOrder(orderId, supplierId, catalogNumber, quantity,date);
    }

//
//    public ServiceLayer.Suppliers.Response<Void> refreshOrders(int supplierId, int catalogNumber,LocalDate date) {
//        return serviceFactory.getOrderService().refreshOrders(supplierId, catalogNumber,date);
//    }


    // Item
    public ServiceLayer.Suppliers.Response<ItemPL> addItem(String name, int supplierCatalogNumber, int supplierId, double price) {
        var response = serviceFactory.getItemServiceSU().addItem(name, supplierId, supplierCatalogNumber, price);
        return response.getErrorMessage() == null ?
                new ServiceLayer.Suppliers.Response<>(new ItemPL(response.getData())) :
                new ServiceLayer.Suppliers.Response<>(response.getErrorMessage());
    }

    public ServiceLayer.Suppliers.Response<ItemPL> getItem(int supplierId, int catalogNumber) {
        var response = serviceFactory.getItemServiceSU().getItem(supplierId, catalogNumber);
        return response.getErrorMessage() == null ?
                new ServiceLayer.Suppliers.Response<>(new ItemPL(response.getData())) :
                new ServiceLayer.Suppliers.Response<>(response.getErrorMessage());
    }

    public ServiceLayer.Suppliers.Response<ItemPL> removeItem(int supplierId, int catalogNumber) {
        var response = serviceFactory.getItemServiceSU().removeItem(supplierId, catalogNumber);
        return response.getErrorMessage() == null ?
                new ServiceLayer.Suppliers.Response<>(new ItemPL(response.getData())) :
                new ServiceLayer.Suppliers.Response<>(response.getErrorMessage());
    }

    public ServiceLayer.Suppliers.Response<Void> addDiscountToItem(int supplierId, int catalogNumber, int quantity, double discount) {
        var response = serviceFactory.getItemServiceSU().addDiscountToItem(supplierId, catalogNumber, quantity, discount);
//        var refreshResponse = refreshOrders(supplierId, catalogNumber);
        if (response.getErrorMessage() != null) {
            System.out.println("Orders were not refreshed properly: " + response.getErrorMessage());
        }
        return response;
    }

    public ServiceLayer.Suppliers.Response<Integer> createPeriodicOrdersIfNeeded() {
        var response = serviceFactory.getOrderService().createPeriodicOrdersIfNeeded();
        if (response.getErrorMessage() != null) {
            System.out.println(response.getErrorMessage());
        }
        return response;

    }
    public Map<Integer,SupplierBL> getAllTheSupplier(){
        return serviceFactory.getSupplierService().getAllTheSupplier().getData();
    }
    public Map<Integer, List<ItemBL>> getAllTheItem(){
        return serviceFactory.getItemServiceSU().getAllTheItem().getData();
    }
    public Collection<OrderBL> getAllTheOrder(){
        return serviceFactory.getOrderService().getAllTheOrder().getData();
    }
}

