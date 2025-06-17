package Ui.ViewModel.OrderManager;

import PresentationLayer.Suppliers.BackendController;
import PresentationLayer.Suppliers.OrderPL;
import ServiceLayer.Suppliers.Response;
import Utils.Suppliers.DeliveryMethod;

import java.time.LocalDate;

public class OrderViewModel {
    private final BackendController controller = new BackendController();

    public OrderViewModel(){

    }
    public OrderPL createOrder(int orderId, int supplierId, String supplierName, String contactName, String contactPhone, String contactEmail, LocalDate orderDate, DeliveryMethod deliveryMethod){
        Response<OrderPL> response=controller.createOrder(orderId, supplierId, supplierName, contactName, contactPhone, contactEmail, orderDate, deliveryMethod);
        if(response.getErrorMessage()==null){
            return response.getData();
        }
        else {
            return null;
        }
    }
    public boolean AddItemToOrder(int orderId, int supplierId, int catalogNumber, int quantity){
        Response<Void> response=controller.addItemToOrder(orderId, supplierId, catalogNumber, quantity);
        if(response.getErrorMessage()==null){
            return true;
        }
        return false;
    }
    public OrderPL getOrder(int orderId){
        Response<OrderPL> response=controller.getOrder(orderId);
        if(response.getErrorMessage()==null){
            return response.getData();
        }
        return null;
    }
    public OrderPL markOrderAsDelivered(int orderId, LocalDate deliveryDate){
        Response<OrderPL> response=controller.markOrderAsDelivered(orderId, deliveryDate);
        if(response.getErrorMessage()==null){
            return response.getData();
        }
        return null;
    }
}
