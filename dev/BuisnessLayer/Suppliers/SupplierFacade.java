package BuisnessLayer.Suppliers;

import DTO.Suppliers.SupplierContactDTO;
import DTO.Suppliers.SupplierDTO;
import DTO.Suppliers.AgreementDTO;
import DataAccessLayer.Suppliers.Repository;
import Utils.Suppliers.DeliveryMethod;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class SupplierFacade {
    private static SupplierFacade instance;
    private final Repository repo;
    private final Map<Integer, SupplierBL> suppliers = new HashMap<>();

    public static SupplierFacade getInstance() {
        if (instance == null) instance = new SupplierFacade();
        return instance;
    }

    private SupplierFacade() {
        try {
            repo = Repository.getInstance();
            loadData();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private void loadData() {
        for (SupplierDTO sDto : repo.getAllSuppliers()) {
            SupplierBL s = new SupplierBL(sDto);
            suppliers.put(s.getId(), s);

            /* contacts */
//            repo.getSupplierContacts(s.getId())
//                    .forEach(c -> s.getContacts().add(new SupplierContact(c)));

            /* agreements */
            for (AgreementDTO aDto : repo.getAgreementsBySupplier(s.getId())) {
                Agreement ag = new Agreement(aDto);

                /* days */
                ag.getDeliveryDays().addAll(repo.getAgreementDeliveryDays(ag.getAgreementId(),s.getId()));

                /* items */
                repo.getAgreementItems(ag.getAgreementId())
                        .forEach(itDto -> ag.getItems().add(new ItemBL(itDto)));

                s.addAgreement(ag);
            }
        }
    }
    public void CreateDate(){
        addSupplier(1,"1","1",DeliveryMethod.DIRECT_TO_BRANCH,"1","1");
        addSupplier(2,"2","2",DeliveryMethod.DIRECT_TO_BRANCH,"2","2");
    }

    public SupplierBL addSupplier(int id, String name, String bank, DeliveryMethod m,String phone,String email) {
        if (suppliers.containsKey(id))
            throw new RuntimeException("Supplier already exists");

        suppliers.putIfAbsent(id, new SupplierBL(id, name, bank, m,email,phone));

        repo.saveSupplier(new SupplierDTO(id, name, bank, m,phone,email));
        return suppliers.get(id);
    }

    public SupplierBL removeSupplier(int id) {
        SupplierBL removed = suppliers.remove(id);
        if (removed == null) throw new RuntimeException("Supplier does not exist");
        repo.deleteSupplier(id);
        return removed;
    }

    public SupplierBL getSupplier(int id) {
        SupplierBL s = suppliers.get(id);
        if (s == null) throw new RuntimeException("Supplier does not exist");
        return s;
    }

    public void addAgreement(Agreement ag) {
        SupplierBL s = getSupplier(ag.getSupplierId());
        System.out.println(ag.getSupplierId());
        if (!s.getAgreement(ag.getAgreementId())){
            throw new RuntimeException("Agreement already exists");

        }

        s.addAgreement(ag);
        repo.saveAgreement(ag.toDTO());

        for (ItemBL it : ag.getItems())
            repo.addAgreementItem(ag.getAgreementId(),
                    it.getSupplierId(),
                    it.getSupplierCatalogNumber());
    }


    public void addItemToAgreement(int supplierId, int agreementId, int catalog) {
        SupplierBL s = getSupplier(supplierId);
        Agreement ag = s.getAgrreement(agreementId);
        if (ag == null) throw new RuntimeException("Agreement not found");

        ItemBL it = ItemFacade.getInstance().getItem(supplierId, catalog);
        if (it == null) throw new RuntimeException("Item not found");

        ag.getItems().add(it);
        repo.addAgreementItem(agreementId, supplierId, catalog);
    }


    public Map<Integer, SupplierBL> getSuppliers() { return suppliers; }

    public void clearAllData() {
        repo.clearAllData();
        suppliers.clear();
    }


}
