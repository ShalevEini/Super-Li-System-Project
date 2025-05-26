package DataAccessLayer.DAO;

import BuisnessLayer.SupplierBL;
import BuisnessLayer.SupplierContact;
import DTO.SupplierContactDTO;
import DTO.SupplierDTO;
import DataAccessLayer.API.SupplierDAO;
import DataAccessLayer.Database;
import Utils.DeliveryMethod;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SupplierDAOImpl implements SupplierDAO {

    private final Connection conn;
    public SupplierDAOImpl(Connection conn) { this.conn = conn; }

    @Override
    public SupplierDTO save(SupplierDTO s) throws SQLException {
        String upd = """
        UPDATE suppliers
           SET name = ?, bank_account = ?, delivery_method = ?
         WHERE id  = ?
        """;
        try (PreparedStatement ps = conn.prepareStatement(upd)) {
            ps.setString(1, s.name());
            ps.setString(2, s.bankAccount());
            ps.setString(3, s.deliveryMethod().name());
            ps.setInt   (4, s.id());
            int affected = ps.executeUpdate();
            if (affected > 0) return s;
        }

        String ins = """
        INSERT INTO suppliers(id, name, bank_account, delivery_method)
        VALUES(?,?,?,?)
        """;
        try (PreparedStatement ps = conn.prepareStatement(ins)) {
            ps.setInt   (1, s.id());
            ps.setString(2, s.name());
            ps.setString(3, s.bankAccount());
            ps.setString(4, s.deliveryMethod().name());
            ps.executeUpdate();
            return s;
        }
    }


    @Override
    public SupplierDTO find(int id) throws SQLException {
        String sql = "SELECT * FROM suppliers WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    @Override
    public List<SupplierDTO> findAll() throws SQLException {
        String sql = "SELECT * FROM suppliers";
        List<SupplierDTO> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(map(rs));
        }
        return list;
    }


    @Override
    public void delete(int id) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM suppliers WHERE id = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }


    @Override
    public void addContact(SupplierContactDTO c) throws SQLException {
        String sql = """
            INSERT INTO supplier_contacts(supplier_id, name, email, phone)
            VALUES (?,?,?,?)
            """;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt   (1, c.supplierId());
            ps.setString(2, c.name());
            ps.setString(3, c.email());
            ps.setString(4, c.phone());
            ps.executeUpdate();
        }
    }

    @Override
    public List<SupplierContactDTO> findContacts(int supplierId) throws SQLException {
        String sql = "SELECT * FROM supplier_contacts WHERE supplier_id = ?";
        List<SupplierContactDTO> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, supplierId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new SupplierContactDTO(
                            rs.getInt("supplier_id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("phone")));
                }
            }
        }
        return list;
    }


    private SupplierDTO map(ResultSet rs) throws SQLException {
        return new SupplierDTO(
                rs.getInt   ("id"),
                rs.getString("name"),
                rs.getString("bank_account"),
                DeliveryMethod.valueOf(rs.getString("delivery_method"))
        );
    }
}
