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
    public OrderPL createOrder(int orderId, int supplierId, LocalDate orderDate, DeliveryMethod deliveryMethod){
        Response<OrderPL> response=controller.createOrder(orderId, supplierId,  orderDate, deliveryMethod);
        if(response.getErrorMessage()==null){
            return response.getData();
        }
        else {
            return null;
        }
    }
    public boolean AddItemToOrder(int orderId, int supplierId, int catalogNumber, int quantity,LocalDate date){
        Response<Boolean> response=controller.addItemToOrder(orderId, supplierId, catalogNumber, quantity,date);
        if(response.getErrorMessage()==null){
            return true;
        }
        return false;
    }
    public OrderPL getOrder(int orderId,int supplier,LocalDate date){
        Response<OrderPL> response=controller.getOrder(orderId,supplier,date);
        if(response.getErrorMessage()==null){
            return response.getData();
        }
        return null;
    }
    public OrderPL markOrderAsDelivered(int orderId, LocalDate deliveryDate,int supplier){
        Response<OrderPL> response=controller.markOrderAsDelivered(orderId, deliveryDate,supplier);
        if(response.getErrorMessage()==null){
            return response.getData();
        }
        return null;
    }
}
