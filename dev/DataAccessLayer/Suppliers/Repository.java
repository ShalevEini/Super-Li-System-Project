package DataAccessLayer.Suppliers;

import BuisnessLayer.Suppliers.SupplierContact;
import DTO.Suppliers.*;
import DataAccessLayer.Suppliers.API.*;
import DataAccessLayer.Suppliers.DAO.*;
import Utils.Suppliers.DeliveryMethod;
import Utils.Suppliers.Day;
import Utils.Suppliers.PaymentTerm;
import Utils.Suppliers.OrderStatus;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Map;

public class Repository implements AutoCloseable {

    private static Repository instance;
    private final Connection conn;
    public final SupplierDAO suppliers;
    public final ItemDAO items;
    public final AgreementDAO agreements;
    public final OrderDAO orders;

    private Repository() throws SQLException {
        conn = Database.getConnection();
        conn.setAutoCommit(false);
        suppliers = new SupplierDAOImpl(conn);
        items = new ItemDAOImpl(conn);
        agreements = new AgreementDAOImpl(conn);
        orders = new OrderDAOImpl(conn);
    }

    public static Repository getInstance() throws SQLException {
        if (instance == null)
            instance = new Repository();
        return instance;
    }

    public void commit() throws SQLException { conn.commit(); }
    public void rollback() { try { conn.rollback(); } catch (SQLException ignore) {} }
    @Override public void close() { try { conn.close(); } catch (SQLException ignore) {} }

    /* ---------- Supplier ------------------------------------------------ */

    public SupplierDTO saveSupplier(SupplierDTO dto) {
        try {
            SupplierDTO out = suppliers.save(dto);
            commit();
            return out;
        } catch (Exception e) { rollback(); throw new RuntimeException(e); }
    }

//    public SupplierDTO getSupplier(int id) { try { return suppliers.find(id); } catch (Exception e) { throw new RuntimeException(e); } }

    public List<SupplierDTO> getAllSuppliers() { try { return suppliers.findAll(); } catch (Exception e) { throw new RuntimeException(e); } }

    public void deleteSupplier(int id) {
        try { suppliers.delete(id); commit(); }
        catch (Exception e) { rollback(); throw new RuntimeException(e); }
    }

//    public void addSupplierContact(int supplierId, SupplierContactDTO c) {
//        try { suppliers.addContact(c); commit(); }
//        catch (Exception e) { rollback(); throw new RuntimeException(e); }
//    }

    public List<SupplierContactDTO> getSupplierContacts(int supplierId) {
        try { return suppliers.findContacts(supplierId); }
        catch (Exception e) { throw new RuntimeException(e); }
    }
    public void AddSupplierContact(SupplierContactDTO dto) {
        try {         suppliers.addContact(dto);
        }
        catch (Exception e) { throw new RuntimeException(e); }
    }

    /* ---------- Item ---------------------------------------------------- */

    public ItemDTO saveItem(ItemDTO dto) {
        try { ItemDTO out = items.save(dto); commit(); return out; }
        catch (Exception e) { rollback(); throw new RuntimeException(e); }
    }

    public ItemDTO getItem(int supplierId, int catalogNumber) {
        try { return items.find(supplierId, catalogNumber); }
        catch (Exception e) { throw new RuntimeException(e); }
    }

    public List<ItemDTO> getItemsBySupplier(int supplierId) {
        try { return items.findAllBySupplier(supplierId); }
        catch (Exception e) { throw new RuntimeException(e); }
    }

    public void deleteItem(int supplierId, int catalogNumber) {
        try { items.delete(supplierId, catalogNumber); commit(); }
        catch (Exception e) { rollback(); throw new RuntimeException(e); }
    }

    public void addItemDiscount(int supplierId, int catalogNumber, int minQty, double discount) {
        try { items.addDiscount(supplierId, catalogNumber, minQty, discount); commit(); }
        catch (Exception e) { rollback(); throw new RuntimeException(e); }
    }

    public Map<Integer, Double> getItemDiscounts(int supplierId, int catalogNumber) {
        try { return items.findDiscounts(supplierId, catalogNumber); }
        catch (Exception e) { throw new RuntimeException(e); }
    }

//    public void deleteItemDiscounts(int supplierId, int catalogNumber) {
//        try { items.deleteDiscounts(supplierId, catalogNumber); commit(); }
//        catch (Exception e) { rollback(); throw new RuntimeException(e); }
//    }

    /* ---------- Agreement ---------------------------------------------- */

    public AgreementDTO saveAgreement(AgreementDTO dto) {
        try { AgreementDTO out = agreements.save(dto); commit(); return out; }
        catch (Exception e) { rollback(); throw new RuntimeException(e); }
    }

//    public AgreementDTO getAgreement(int id) {
//        try { return agreements.find(id); }
//        catch (Exception e) { throw new RuntimeException(e); }
//    }

    public List<AgreementDTO> getAgreementsBySupplier(int supplierId) {
        try { return agreements.findBySupplier(supplierId); }
        catch (Exception e) { throw new RuntimeException(e); }
    }

//    public void deleteAgreement(int id) {
//        try { agreements.delete(id); commit(); }
//        catch (Exception e) { rollback(); throw new RuntimeException(e); }
//    }

//    public void addAgreementDeliveryDay(int agreementId, Day d) {
//        try { agreements.addDeliveryDay(agreementId, d); commit(); }
//        catch (Exception e) { rollback(); throw new RuntimeException(e); }
//    }

    public List<Day> getAgreementDeliveryDays(int agreementId,int supplier) {
        try { return agreements.findDeliveryDays(agreementId,supplier); }
        catch (Exception e) { throw new RuntimeException(e); }
    }

//    public void deleteAgreementDeliveryDays(int agreementId) {
//        try { agreements.deleteDeliveryDays(agreementId); commit(); }
//        catch (Exception e) { rollback(); throw new RuntimeException(e); }
//    }

    public List<ItemDTO> getAgreementItems(int agreementId) {
        try { return agreements.findItems(agreementId); }
        catch (Exception e) { throw new RuntimeException(e); }
    }

    public void addAgreementItem(int agreementId, int supplierId, int catalogNumber) {
        try { agreements.addItem(agreementId, supplierId, catalogNumber); commit(); }
        catch (Exception e) { rollback(); throw new RuntimeException(e); }
    }

    /* ---------- Order --------------------------------------------------- */

    public OrderDTO saveOrder(OrderDTO dto) {
        try {
            OrderDTO out = orders.save(dto);
            commit();
            return out;}
        catch (Exception e) { rollback(); throw new RuntimeException(e); }
    }
    public OrderDTO Update(OrderDTO dto){
        try {
            OrderDTO out = orders.Update(dto);
            commit();
            return out;}
        catch (Exception e) { rollback(); throw new RuntimeException(e); }
    }

//    public OrderDTO getOrder(int id) {
//        try { return orders.find(id); }
//        catch (Exception e) { throw new RuntimeException(e); }
//    }

    public List<OrderDTO> getOrdersBySupplier(int supplierId) {
        try { return orders.findBySupplier(supplierId); }
        catch (Exception e) { throw new RuntimeException(e); }
    }

//    public void deleteOrder(int id) {
//        try { orders.delete(id); commit(); }
//        catch (Exception e) { rollback(); throw new RuntimeException(e); }
//    }

    public void addOrderItem(OrderItemDTO it) {
        try { orders.addItem(it); commit(); }
        catch (Exception e) { rollback(); throw new RuntimeException(e); }
    }

    public List<OrderItemDTO> getOrderItems(int orderId) {
        try { return orders.findItems(orderId); }
        catch (Exception e) { throw new RuntimeException(e); }
    }

//    public void deleteOrderItems(int orderId) {
//        try { orders.deleteItems(orderId); commit(); }
//        catch (Exception e) { rollback(); throw new RuntimeException(e); }
//    }

    /* ---------- Convenience for BL ------------------------------------- */

//    public SupplierDTO newSupplier(Integer id, String name, String bank, DeliveryMethod m) {
//        return new SupplierDTO(id, name, bank, m);
//    }

//    public ItemDTO newItem(int supplierId, int catalog, String n, double p) {
//        return new ItemDTO(supplierId, catalog, n, p);
//    }

//    public AgreementDTO newAgreement(Integer id, int supplierId, PaymentTerm t, List<Day> days) {
//        return new AgreementDTO(id, supplierId, t, days);
//    }
//
//    public OrderDTO newOrder(Integer id, int supplierId, String sn, SupplierContact c,
//                             LocalDate d, LocalDate exp, DeliveryMethod m, OrderStatus s, double cost) {
//        return new OrderDTO(id, supplierId, sn, new SupplierContactDTO(supplierId, c.getFullName(), c.getEmail(), c.getPhoneNumber()), d, exp, m, s, cost);
//    }

    public void clearAllData() {
        try { Database.clearData(); commit(); }
        catch (Exception e) { rollback(); throw new RuntimeException(e); }
    }
}
