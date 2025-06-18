package DataAccessLayer.Suppliers.API;

import DTO.Suppliers.AgreementDTO;
import DTO.Suppliers.ItemDTO;
import Utils.Suppliers.Day;

import java.sql.SQLException;
import java.util.List;

public interface AgreementDAO {
    AgreementDTO save(AgreementDTO a) throws SQLException;
    AgreementDTO find(int id) throws SQLException;                     // null-if-absent
    List<AgreementDTO> findBySupplier(int supplierId) throws SQLException;
    void delete(int id) throws SQLException;

    void addDeliveryDay(int agreementId, Day day,int supplier) throws SQLException;
    List<Day> findDeliveryDays(int agreementId,int supplier) throws SQLException;
    void deleteDeliveryDays(int agreementId) throws SQLException;
    void addItem(int agreementId, int supplierId, int catalog) throws SQLException;
    List<ItemDTO> findItems(int agreementId)                     throws SQLException;
}
