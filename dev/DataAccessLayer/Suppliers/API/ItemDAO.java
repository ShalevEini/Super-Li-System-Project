package DataAccessLayer.Suppliers.API;

import DTO.Suppliers.ItemDTO;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public interface ItemDAO {
    ItemDTO save(ItemDTO item) throws SQLException;
    ItemDTO find(int supplierId, int catalogNumber) throws SQLException;
    List<ItemDTO> findAllBySupplier(int supplierId) throws SQLException;
    void delete(int supplierId, int catalogNumber) throws SQLException;
    void addDiscount(int supplierId, int catalogNumber, int minQty, double discount) throws SQLException;
    Map<Integer, Double> findDiscounts(int supplierId, int catalogNumber) throws SQLException;
    void deleteDiscounts(int supplierId, int catalogNumber) throws SQLException;
    public void deleteAllBySupplier(int supplierId) throws SQLException;
}