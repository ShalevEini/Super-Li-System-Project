package Ui.ViewModel.Supplier;

import BuisnessLayer.Suppliers.Agreement;
import DomainLayer.Repository;
import PresentationLayer.Suppliers.AgreementPL;
import PresentationLayer.Suppliers.BackendController;
import PresentationLayer.Suppliers.SupplierPL;
import ServiceLayer.Suppliers.Response;
import Utils.Suppliers.Day;
import Utils.Suppliers.DeliveryMethod;
import Utils.Suppliers.PaymentTerm;

import java.util.List;

public class SupplierViewModel {
    private final BackendController controller = new BackendController();
    public SupplierViewModel() {

    }
    public SupplierPL AddSupplier(int id, String name, String bankAccount, DeliveryMethod deliveryMethod,String phone,String email){
            Response<SupplierPL> supplierPL=controller.addSupplier(id, name, bankAccount, deliveryMethod,phone,email);
            if(supplierPL.getErrorMessage()==null){
                return supplierPL.getData();
            }
            else {
                return null;
            }
    }
    public SupplierPL RemoveSupplier(int id){
        Response<SupplierPL> supplierPL=controller.removeSupplier(id);
        if(supplierPL.getErrorMessage()==null){
            return supplierPL.getData();
        }
        else {
            return null;
        }
    }
    public SupplierPL ViewSupplier(int id){
        Response<SupplierPL> supplierPL=controller.getSupplier(id);
        if(supplierPL.getErrorMessage()==null){
            return supplierPL.getData();
        }
        else {
            return null;
        }
    }
    public boolean AddAgreement(int agreementId, int supplierId, PaymentTerm paymentTerm, List<Day> deliveryDays){;
        Agreement agreement = new Agreement(agreementId, supplierId, paymentTerm, deliveryDays);
        Response<Boolean> response = controller.addAgreement(agreement);
        System.out.println(response.getErrorMessage());
        System.out.println(response.getData());
        return response.getErrorMessage()==null;
    }
    public boolean AddItemToAgreement(int supplierId, int agreementId, int catalogNumber){
        Response<Void> response=controller.addItemToAgreement(supplierId, agreementId, catalogNumber);
        if(response.getErrorMessage()==null){
            return true;
        }
        return false;
    }
}
