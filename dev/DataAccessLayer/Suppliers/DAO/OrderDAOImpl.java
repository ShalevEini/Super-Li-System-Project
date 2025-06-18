package DataAccessLayer.Suppliers.DAO;

import DTO.Suppliers.OrderDTO;
import DTO.Suppliers.OrderItemDTO;
import DTO.Suppliers.SupplierContactDTO;
import DataAccessLayer.Suppliers.API.OrderDAO;
import Utils.Suppliers.DeliveryMethod;
import Utils.Suppliers.OrderStatus;

import java.sql.*;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class OrderDAOImpl implements OrderDAO {
    private final Connection conn;

    public OrderDAOImpl(Connection conn) {
        this.conn = conn;
    }
    public OrderDTO Update(OrderDTO o) throws SQLException {
        final String upd = """
        UPDATE orders
           SET supplier_name          = ? ,
               contact_name           = ? ,
               contact_email          = ? ,
               contact_phone          = ? ,
               expected_delivery_date = ? ,
               delivery_method        = ? ,
               status                 = ? ,
               total_cost             = ?
         WHERE order_id = ?
        """;
        try (PreparedStatement ps = conn.prepareStatement(upd)) {
            ps.setString(1,  o.supplierName());
            ps.setString(2,  o.contact().name());
            ps.setString(3,  o.contact().email());
            ps.setString(4,  o.contact().phone());

            if (o.expectedDeliveryDate() == null)
                ps.setNull(5, Types.BIGINT);
            else
                ps.setDate(5, java.sql.Date.valueOf(o.expectedDeliveryDate()));

            //ps.setLong(5, o.expectedDeliveryDate().getTime());   // millis-since-epoch

            ps.setString(6, o.deliveryMethod().name());
            ps.setString(7, o.status().name());
            ps.setDouble(8, o.totalCost());
            ps.setInt   (9, o.id());

            if (ps.executeUpdate() > 0)            // row existed → update succeeded
                return o;
        }
        return o;
    }
    @Override
    public OrderDTO save(OrderDTO o) throws SQLException {

        /* ---------- UPDATE (try first) -------------------------------- */
//        final String upd = """
//        UPDATE orders
//           SET supplier_name          = ? ,
//               contact_name           = ? ,
//               contact_email          = ? ,
//               contact_phone          = ? ,
//               expected_delivery_date = ? ,
//               delivery_method        = ? ,
//               status                 = ? ,
//               total_cost             = ?
//         WHERE order_id = ?
//        """;
//        try (PreparedStatement ps = conn.prepareStatement(upd)) {
//            ps.setString(1,  o.supplierName());
//            ps.setString(2,  o.contact().name());
//            ps.setString(3,  o.contact().email());
//            ps.setString(4,  o.contact().phone());
//
//            if (o.expectedDeliveryDate() == null)
//                ps.setNull(5, Types.BIGINT);
//            else
//                ps.setDate(5, java.sql.Date.valueOf(o.expectedDeliveryDate()));
//
//            //ps.setLong(5, o.expectedDeliveryDate().getTime());   // millis-since-epoch
//
//            ps.setString(6, o.deliveryMethod().name());
//            ps.setString(7, o.status().name());
//            ps.setDouble(8, o.totalCost());
//            ps.setInt   (9, o.id());
//
//            if (ps.executeUpdate() > 0)            // row existed → update succeeded
//                return o;
//        }

        /* ---------- INSERT (row does not exist) ----------------------- */
        final String ins = """
        INSERT INTO orders(
            order_id,
            supplier_id,
            supplier_name,
            contact_name,
            contact_email,
            contact_phone,
            order_date,
            expected_delivery_date,
            delivery_method,
            status,
            total_cost)
        VALUES(?,?,?,?,?,?,?,?,?,?,?)
        """;
        try (PreparedStatement ps = conn.prepareStatement(ins)) {
            ps.setInt   (1, o.id());
            ps.setInt   (2, o.supplierId());
            ps.setString(3, o.supplierName());
            ps.setString(4, o.contact().name());
            ps.setString(5, o.contact().email());
            ps.setString(6, o.contact().phone());
            ps.setLong(7, o.orderDate()
                    .atStartOfDay(java.time.ZoneId.systemDefault())
                    .toInstant()
                    .toEpochMilli());

            if (o.expectedDeliveryDate() == null)
                ps.setNull(8, Types.BIGINT);
            else
                ps.setLong(8, o.expectedDeliveryDate()
                        .atStartOfDay(java.time.ZoneId.systemDefault())
                        .toInstant()
                        .toEpochMilli());

            ps.setString(9,  o.deliveryMethod().name());
            ps.setString(10, o.status().name());
            ps.setDouble(11, o.totalCost());
            ps.executeUpdate();
        }

        return o;
    }



    @Override
    public List<OrderDTO> findBySupplier(int supplierId) throws SQLException {
        String sql = "SELECT * FROM orders WHERE supplier_id = ?";
        List<OrderDTO> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            System.out.println(supplierId);

            ps.setInt(1, supplierId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    System.out.println(supplierId);

                    list.add(map(rs));
                }
            }
        }
        return list;
    }

    @Override
    public void delete(int id) throws SQLException {
        deleteItems(id);
        try (PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM orders WHERE order_id = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    @Override
    public void addItem(OrderItemDTO it) throws SQLException {
        String sql = """
        INSERT INTO order_items(order_id,supplier_id,supplier_catalog_number,quantity,price,date)
        VALUES(?,?,?,?,?,?)
        """;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt   (1, it.orderId());
            ps.setInt   (2, it.supplierId());
            ps.setInt   (3, it.catalogNumber());
            ps.setInt   (4, it.quantity());
            ps.setDouble(5, it.price());
            ps.setLong(6, it.orderDate().atStartOfDay(java.time.ZoneId.systemDefault())
                    .toInstant()
                    .toEpochMilli());

            ps.executeUpdate();
        }
    }

    @Override
    public List<OrderItemDTO> findItems(int orderId) throws SQLException {
        String sql = "SELECT * FROM order_items WHERE order_id = ?";
        List<OrderItemDTO> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    long orderMillis = rs.getLong("date");
                    LocalDate orderDate = Instant.ofEpochMilli(orderMillis)
                            .atZone(ZoneId.systemDefault())
                            .toLocalDate();
                    list.add(new OrderItemDTO(
                            rs.getInt("order_id"),
                            rs.getInt("supplier_id"),
                            rs.getInt("supplier_catalog_number"),
                            rs.getInt("quantity"),
                            rs.getDouble("price"),orderDate)

                    );
                }
            }
        }
        return list;
    }

    @Override
    public void deleteItems(int orderId) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM order_items WHERE order_id = ?")) {
            ps.setInt(1, orderId);
            ps.executeUpdate();
        }
    }

    private OrderDTO map(ResultSet rs) throws SQLException {
        // Convert order_date from millis to LocalDate
        System.out.println("here");
        long orderMillis = rs.getLong("order_date");
        LocalDate orderDate = Instant.ofEpochMilli(orderMillis)
                .atZone(ZoneId.systemDefault())
                .toLocalDate();

        // Convert expected_delivery_date from millis to LocalDate (nullable)
        long expMillis = rs.getLong("expected_delivery_date");
        LocalDate expected = rs.wasNull() ? null :
                Instant.ofEpochMilli(expMillis)
                        .atZone(ZoneId.systemDefault())
                        .toLocalDate();

        return new OrderDTO(
                rs.getInt("order_id"),
                rs.getInt("supplier_id"),
                rs.getString("supplier_name"),
                new SupplierContactDTO(
                        rs.getInt("supplier_id"),
                        rs.getString("contact_name"),
                        rs.getString("contact_email"),
                        rs.getString("contact_phone")),
                orderDate,
                expected,
                DeliveryMethod.valueOf(rs.getString("delivery_method")),
                OrderStatus.valueOf(rs.getString("status")),
                rs.getDouble("total_cost"));
    }

    @Override
    public OrderDTO find(int id) throws SQLException {
        String sql = "SELECT * FROM orders WHERE order_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

}
