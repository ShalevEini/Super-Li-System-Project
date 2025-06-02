package DataAccessLayer.Suppliers.API;
import DTO.Suppliers.SupplierContactDTO;
import DTO.Suppliers.SupplierDTO;

import java.sql.SQLException;
import java.util.List;

public interface SupplierDAO {
    SupplierDTO save(SupplierDTO s)                              throws SQLException;
    SupplierDTO find(int id)                                     throws SQLException;
    List<SupplierDTO>        findAll()                           throws SQLException;
    void                     delete(int id)                      throws SQLException;
    void                     addContact(SupplierContactDTO c)    throws SQLException;
    List<SupplierContactDTO> findContacts(int supplierId)        throws SQLException;
}