package DataAccessLayer.Suppliers.DAO;

import DTO.Suppliers.ItemDTO;
import DataAccessLayer.Suppliers.API.ItemDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ItemDAOImpl implements ItemDAO {
    private final Connection conn;

    public ItemDAOImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public ItemDTO save(ItemDTO i) throws SQLException {
        String sql = """
        INSERT INTO items(supplier_id, supplier_catalog_number, name, price)
        VALUES(?,?,?,?)
        ON CONFLICT(supplier_id, supplier_catalog_number)
        DO UPDATE SET name = excluded.name,
                      price = excluded.price
        """;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt   (1, i.supplierId());
            ps.setInt   (2, i.supplierCatalogNumber());
            ps.setString(3, i.itemName());
            ps.setDouble(4, i.price());
            ps.executeUpdate();
            return i;
        }
    }

    @Override
    public ItemDTO find(int supplierId, int catalogNumber) throws SQLException {
        String sql = """
        SELECT * FROM items
        WHERE supplier_id = ? AND supplier_catalog_number = ?
        """;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, supplierId);
            ps.setInt(2, catalogNumber);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    @Override
    public List<ItemDTO> findAllBySupplier(int supplierId) throws SQLException {
        String sql = "SELECT * FROM items WHERE supplier_id = ?";
        List<ItemDTO> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, supplierId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        }
        return list;
    }

    @Override
    public void delete(int supplierId, int catalogNumber) throws SQLException {
        deleteDiscounts(supplierId, catalogNumber);   // קודם מחיקת הנחות
        try (PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM items WHERE supplier_id = ? AND supplier_catalog_number = ?")) {
            ps.setInt(1, supplierId);
            ps.setInt(2, catalogNumber);
            ps.executeUpdate();
        }
    }

    @Override
    public void addDiscount(int supplierId, int catalogNumber, int quantity, double discount) throws SQLException {
        String sql = """
        INSERT INTO item_discounts(supplier_id, supplier_catalog_number, quantity, discount)
        VALUES(?,?,?,?)
        """;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt   (1, supplierId);
            ps.setInt   (2, catalogNumber);
            ps.setInt   (3, quantity);
            ps.setDouble(4, discount);
            ps.executeUpdate();
        }
    }

    @Override
    public Map<Integer, Double> findDiscounts(int supplierId, int catalogNumber) throws SQLException {
        String sql = """
        SELECT quantity, discount FROM item_discounts
        WHERE supplier_id = ? AND supplier_catalog_number = ?
        ORDER BY quantity
        """;
        Map<Integer, Double> map = new LinkedHashMap<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, supplierId);
            ps.setInt(2, catalogNumber);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) map.put(rs.getInt("quantity"), rs.getDouble("discount"));
            }
        }
        return map;
    }

    @Override
    public void deleteDiscounts(int supplierId, int catalogNumber) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM item_discounts WHERE supplier_id = ? AND supplier_catalog_number = ?")) {
            ps.setInt(1, supplierId);
            ps.setInt(2, catalogNumber);
            ps.executeUpdate();
        }
    }

    private ItemDTO map(ResultSet rs) throws SQLException {
        return new ItemDTO(
                rs.getInt("supplier_id"),
                rs.getInt("supplier_catalog_number"),
                rs.getString("name"),
                rs.getDouble("price"));
    }
    public void deleteAllBySupplier(int supplierId) throws SQLException {
        try (PreparedStatement ps1 = conn.prepareStatement(
                "DELETE FROM item_discounts WHERE supplier_id = ?")) {
            ps1.setInt(1, supplierId);
            ps1.executeUpdate();
        }

        try (PreparedStatement ps2 = conn.prepareStatement(
                "DELETE FROM items WHERE supplier_id = ?")) {
            ps2.setInt(1, supplierId);
            ps2.executeUpdate();
        }
    }
}
