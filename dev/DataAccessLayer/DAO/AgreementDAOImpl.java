package DataAccessLayer.DAO;
import DTO.AgreementDTO;
import DTO.ItemDTO;
import Utils.Day;
import Utils.PaymentTerm;
import DataAccessLayer.API.AgreementDAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AgreementDAOImpl implements AgreementDAO {
    private final Connection conn;

    public AgreementDAOImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public AgreementDTO save(AgreementDTO a) throws SQLException {
        if (a.id() == null) {                              // INSERT
            String sql = "INSERT INTO agreements(supplier_id,payment_term) VALUES(?,?)";
            try (PreparedStatement ps = conn.prepareStatement(
                    sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, a.supplierId());
                ps.setString(2, a.paymentTerm().name());
                ps.executeUpdate();
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    rs.next();
                    int id = rs.getInt(1);

                    /* days */
                    for (Day d : a.deliveryDays()) addDeliveryDay(id, d);

                    return new AgreementDTO(id, a.supplierId(),
                            a.paymentTerm(), a.deliveryDays());
                }
            }
        } else {                                           // UPDATE header + days
            String sql = "UPDATE agreements SET payment_term = ? WHERE agreement_id = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, a.paymentTerm().name());
                ps.setInt   (2, a.id());
                ps.executeUpdate();

                deleteDeliveryDays(a.id());
                for (Day d : a.deliveryDays()) addDeliveryDay(a.id(), d);
                return a;
            }
        }
    }

    @Override
    public AgreementDTO find(int id) throws SQLException {
        String sql = "SELECT * FROM agreements WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                List<Day> days = findDeliveryDays(id);
                return new AgreementDTO(
                        rs.getInt("id"),
                        rs.getInt("supplier_id"),
                        PaymentTerm.valueOf(rs.getString("payment_term")),
                        days);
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
                    int id = rs.getInt("id");
                    list.add(new AgreementDTO(
                            id,
                            supplierId,
                            PaymentTerm.valueOf(rs.getString("payment_term")),
                            findDeliveryDays(id)));
                }
            }
        }
        return list;
    }

    @Override
    public void delete(int id) throws SQLException {
        deleteDeliveryDays(id);
        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM agreements WHERE id = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    @Override
    public void addDeliveryDay(int agreementId, Day day) throws SQLException {
        String sql = "INSERT INTO agreement_days(agreement_id, day) VALUES(?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, agreementId);
            ps.setString(2, day.name());
            ps.executeUpdate();
        }
    }

    @Override
    public List<Day> findDeliveryDays(int agreementId) throws SQLException {
        String sql = "SELECT day FROM agreement_days WHERE agreement_id = ?";
        List<Day> days = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, agreementId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) days.add(Day.valueOf(rs.getString("day")));
            }
        }
        return days;
    }

    @Override
    public void deleteDeliveryDays(int agreementId) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM agreement_days WHERE agreement_id = ?")) {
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
