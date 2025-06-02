package presentationLayer.Suppliers;

import BuisnessLayer.Suppliers.Agreement;
import ServiceLayer.Inventory.Response;
import Utils.Suppliers.Day;
import Utils.Suppliers.DeliveryMethod;
import ServiceLayer.ServiceFactory;
import java.time.LocalDate;
import java.util.Map;

import BuisnessLayer.Suppliers.*;

public class BackendController {
    private final ServiceFactory serviceFactory;

    public BackendController() {
        this.serviceFactory = ServiceFactory.getInstance();
    }


    // Supplier
    public ServiceLayer.Suppliers.Response<SupplierPL> addSupplier(int id, String name, String bankAccount, DeliveryMethod deliveryMethod) {
        var response = serviceFactory.getSupplierService().addSupplier(id, name, bankAccount, deliveryMethod);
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

    public ServiceLayer.Suppliers.Response<Void> addAgreement(Agreement agreement) {
        try {
            serviceFactory.getSupplierService().addAgreement(agreement);
            return new ServiceLayer.Suppliers.Response<>((Void) null);
        } catch (Exception e) {
            return new ServiceLayer.Suppliers.Response<>(e.getMessage());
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
    public ServiceLayer.Suppliers.Response<OrderPL> createOrder(int orderId, int supplierId, String supplierName, String contactName, String contactPhone, String contactEmail, LocalDate orderDate, DeliveryMethod deliveryMethod) {
        var response = serviceFactory.getOrderService().createOrder(orderId, supplierId, supplierName, contactName, contactPhone, contactEmail, orderDate, deliveryMethod);
        return response.getErrorMessage() == null ?
                new ServiceLayer.Suppliers.Response<>(new OrderPL(response.getData())) :
                new ServiceLayer.Suppliers.Response<>(response.getErrorMessage());
    }

    public ServiceLayer.Suppliers.Response<OrderPL> markOrderAsDelivered(int orderId, LocalDate deliveryDate) {
        var response = serviceFactory.getOrderService().markOrderAsDelivered(orderId, deliveryDate);
        return response.getErrorMessage() == null ?
                new ServiceLayer.Suppliers.Response<>(new OrderPL(response.getData())) :
                new ServiceLayer.Suppliers.Response<>(response.getErrorMessage());
    }

    public ServiceLayer.Suppliers.Response<OrderPL> getOrder(int orderId) {
        var response = serviceFactory.getOrderService().getOrder(orderId);
        return response.getErrorMessage() == null ?
                new ServiceLayer.Suppliers.Response<>(new OrderPL(response.getData())) :
                new ServiceLayer.Suppliers.Response<>(response.getErrorMessage());
    }

    public ServiceLayer.Suppliers.Response<OrderPL> updateTotalCost(int orderId) {
        var response = serviceFactory.getOrderService().updateTotalCost(orderId);
        return response.getErrorMessage() == null ?
                new ServiceLayer.Suppliers.Response<>(new OrderPL(response.getData())) :
                new ServiceLayer.Suppliers.Response<>(response.getErrorMessage());
    }

    public ServiceLayer.Suppliers.Response<Void> addItemToOrder(int orderId, int supplierId, int catalogNumber, int quantity) {
        return serviceFactory.getOrderService().addItemToOrder(orderId, supplierId, catalogNumber, quantity);
    }


    public ServiceLayer.Suppliers.Response<Void> refreshOrders(int supplierId, int catalogNumber) {
        return serviceFactory.getOrderService().refreshOrders(supplierId, catalogNumber);
    }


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
        var refreshResponse = refreshOrders(supplierId, catalogNumber);
        if (refreshResponse.getErrorMessage() != null) {
            System.out.println("Orders were not refreshed properly: " + refreshResponse.getErrorMessage());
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
}

