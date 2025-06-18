package DataAccessLayer.Suppliers.DAO;
import DTO.Suppliers.AgreementDTO;
import DTO.Suppliers.ItemDTO;
import Utils.Suppliers.Day;
import Utils.Suppliers.PaymentTerm;
import DataAccessLayer.Suppliers.API.AgreementDAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AgreementDAOImpl implements AgreementDAO {
    private final Connection conn;

    public AgreementDAOImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public AgreementDTO save(AgreementDTO a) throws SQLException {

        /* ======== UPDATE ======== */
//        final String upd = """
//        UPDATE agreements
//           SET payment_term = ?
//         WHERE agreement_id = ?
//        """;
//        try (PreparedStatement ps = conn.prepareStatement(upd)) {
//            ps.setString(1, a.paymentTerm().name());
//            ps.setInt   (2, a.id() == null ? -1 : a.id());
//            if (ps.executeUpdate() > 0) {
//                deleteDeliveryDays(a.id());
//                for (Day d : a.deliveryDays()) addDeliveryDay(a.id(), d);
//                return a;
//            }
//        }

        /* ======== INSERT ======== */
        final String ins = """
        INSERT INTO agreements(supplier_id, payment_term,agreement_id)
        VALUES(?,?,?)
        """;
        try (PreparedStatement ps = conn.prepareStatement(ins,
                Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt   (1, a.supplierId());
            ps.setString(2, a.paymentTerm().name());
            ps.setInt(3, a.id());
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {


                for (Day d : a.deliveryDays())
                    addDeliveryDay(a.id(), d,a.supplierId());

                return new AgreementDTO(a.id(), a.supplierId(),
                        a.paymentTerm(), a.deliveryDays());
            }
        }
    }

    @Override
    public AgreementDTO find(int id) throws SQLException {
        String sql = "SELECT * FROM agreements WHERE agreement_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                return new AgreementDTO(
                        rs.getInt("agreement_id"),
                        rs.getInt("supplier_id"),
                        PaymentTerm.valueOf(rs.getString("payment_term")),
                        findDeliveryDays(id,rs.getInt("supplier_id")));
            }
        }
    }

    @Override
    public List<AgreementDTO> findBySupplier(int supplierId) throws SQLException {
        String sql = "SELECT * FROM agreements WHERE supplier_id = ?";
        List<AgreementDTO> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, supplierId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int id = rs.getInt("agreement_id");
                    list.add(new AgreementDTO(
                            id,
                            supplierId,
                            PaymentTerm.valueOf(rs.getString("payment_term")),
                            findDeliveryDays(id,supplierId)));
                }
            }
        }
        return list;
    }

    @Override
    public void delete(int id) throws SQLException {
        deleteDeliveryDays(id);
        deleteItems(id);
        try (PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM agreements WHERE agreement_id = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    @Override
    public void addDeliveryDay(int agreementId, Day day,int supplier) throws SQLException {
        final String sql = """
        INSERT INTO agreement_delivery_days(agreement_id, delivery_day,supplier_id)
        VALUES(?,?,?)
        """;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt   (1, agreementId);
            ps.setString(2, day.name());
            ps.setInt(3, supplier);
            ps.executeUpdate();
        }
    }

    @Override
    public List<Day> findDeliveryDays(int agreementId,int supplier) throws SQLException {
        final String sql = """
        SELECT delivery_day FROM agreement_delivery_days
        WHERE agreement_id = ? AND supplier_id = ?
    """;
        List<Day> days = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, agreementId);
            ps.setInt(2, supplier);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next())
                    days.add(Day.valueOf(rs.getString("delivery_day")));
            }
        }
        return days;
    }

    @Override
    public void deleteDeliveryDays(int agreementId) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM agreement_delivery_days WHERE agreement_id = ?")) {
            ps.setInt(1, agreementId);
            ps.executeUpdate();
        }
    }

    public void addItem(int aId, int sId, int cat) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO agreement_items VALUES(?,?,?)")) {
            ps.setInt(1, aId); ps.setInt(2, sId); ps.setInt(3, cat); ps.executeUpdate();
        }
    }

    public List<ItemDTO> findItems(int aId) throws SQLException {
        String sql = """
        SELECT i.* FROM items i
        JOIN agreement_items ai USING(supplier_id,supplier_catalog_number)
        WHERE ai.agreement_id = ?
        """;
        List<ItemDTO> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, aId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapItem(rs));
            }
        }
        return list;
    }

    private ItemDTO mapItem(ResultSet rs) throws SQLException {
        return new ItemDTO(
                rs.getInt("supplier_id"),
                rs.getInt("supplier_catalog_number"),
                rs.getString("name"),
                rs.getDouble("price"));
    }

    public void deleteItems(int agreementId) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM agreement_items WHERE agreement_id = ?")) {
            ps.setInt(1, agreementId);
            ps.executeUpdate();
        }
    }
}
