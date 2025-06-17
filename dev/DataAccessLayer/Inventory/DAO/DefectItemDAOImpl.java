package DataAccessLayer.Inventory.DAO;

import DTO.Inventory.DefectItemDTO;
import DataAccessLayer.Inventory.API.DefectItemDAO;

import java.sql.*;
import java.util.ArrayList;
import java.sql.Date;
import java.util.List;

public class DefectItemDAOImpl implements DefectItemDAO {
    private final Connection conn;

    public DefectItemDAOImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public DefectItemDTO save(DefectItemDTO o) throws SQLException {
        String sql = "INSERT INTO defect_items(name, date, type, amount) VALUES(?,?,?,?) ON CONFLICT(name, date, type) DO UPDATE SET amount = excluded.amount";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, o.name);
            ps.setDate(2, new Date(o.date.getTime()));
            ps.setString(3, o.type);
            ps.setInt(4, o.amount);
            ps.executeUpdate();
            return o;
        }
    }

    @Override
    public DefectItemDTO find(String name, Date date, String type) throws SQLException {
        String sql = "SELECT * FROM defect_items WHERE name = ? AND date = ? AND type = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setDate(2, new Date(date.getTime()));
            ps.setString(3, type);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null; // null-if-absent
            }
        }
    }

    @Override
    public List<DefectItemDTO> findAll() throws SQLException {
        String sql = "SELECT * FROM defect_items";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            List<DefectItemDTO> items = new ArrayList<>();
            while (rs.next()) {
                items.add(map(rs));
            }
            return items; // empty list if none
        }
    }

    @Override
    public void delete(String name, Date date, String type) throws SQLException {
        String sql = "DELETE FROM defect_items WHERE name = ? AND date = ? AND type = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setDate(2, new Date(date.getTime()));
            ps.setString(3, type);
            ps.executeUpdate();
        }
    }

    @Override
    public void deleteAll() throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM defect_items")) {
            ps.executeUpdate();
        }
    }

    @Override
    public void addAmount(String name, Date date, String type, int amount) throws SQLException {
        String sql = "UPDATE defect_items SET amount = amount + ? WHERE name = ? AND date = ? AND type = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, amount);
            ps.setString(2, name);
            ps.setDate(3, new Date(date.getTime()));
            ps.setString(4, type);
            ps.executeUpdate();
        }
    }

    private DefectItemDTO map(ResultSet rs) throws SQLException {
        DefectItemDTO item = new DefectItemDTO();
        item.name = rs.getString("name");
        item.date = rs.getDate("date");
        item.type = rs.getString("type");
        item.amount = rs.getInt("amount");
        return item;
    }
}