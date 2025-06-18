package DataAccessLayer.Suppliers.API;

import DTO.Suppliers.OrderDTO;
import DTO.Suppliers.OrderItemDTO;

import java.sql.SQLException;
import java.util.List;

public interface OrderDAO {
    OrderDTO save(OrderDTO o) throws SQLException;
    OrderDTO find(int id) throws SQLException;
    List<OrderDTO> findBySupplier(int supplierId) throws SQLException;
    void delete(int id) throws SQLException;

    void addItem(OrderItemDTO item) throws SQLException;
    List<OrderItemDTO> findItems(int orderId) throws SQLException;
    void deleteItems(int orderId) throws SQLException;
    OrderDTO Update(OrderDTO o) throws SQLException;

}