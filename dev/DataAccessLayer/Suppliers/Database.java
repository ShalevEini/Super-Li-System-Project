package DataAccessLayer.Suppliers;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public final class Database {
    private static final String DB_URL = "jdbc:sqlite:Supplier.db";
    private static Connection conn;

    static {
        try {
            Class.forName("org.sqlite.JDBC");
            conn = DriverManager.getConnection(DB_URL);

            try (Statement st = conn.createStatement()) {

                /* enforce FK constraints */
                st.execute("PRAGMA foreign_keys = ON");

                /* ---------- core tables ------------------------------------------------ */

                st.executeUpdate("""
            CREATE TABLE IF NOT EXISTS suppliers (
                id             INTEGER PRIMARY KEY,
                name           TEXT    NOT NULL,
                bank_account   TEXT    NOT NULL,
                delivery_method TEXT   NOT NULL
            );
            """);

                st.executeUpdate("""
            CREATE TABLE IF NOT EXISTS supplier_contacts (
                supplier_id INTEGER,
                name        TEXT NOT NULL,
                email       TEXT NOT NULL,
                phone       TEXT NOT NULL,
                FOREIGN KEY (supplier_id) REFERENCES suppliers(id) ON DELETE CASCADE
            );
            """);

                st.executeUpdate("""
            CREATE TABLE IF NOT EXISTS agreements (
                agreement_id INTEGER PRIMARY KEY,
                supplier_id  INTEGER NOT NULL,
                payment_term TEXT    NOT NULL,
                FOREIGN KEY (supplier_id) REFERENCES suppliers(id) ON DELETE CASCADE
            );
            """);

                st.executeUpdate("""
            CREATE TABLE IF NOT EXISTS agreement_delivery_days (
                agreement_id INTEGER,
                delivery_day TEXT NOT NULL,
                FOREIGN KEY (agreement_id) REFERENCES agreements(agreement_id) ON DELETE CASCADE
            );
            """);

                st.executeUpdate("""
            CREATE TABLE IF NOT EXISTS items (
                name                    TEXT NOT NULL,
                supplier_id             INTEGER,
                supplier_catalog_number INTEGER,
                price                   REAL,
                PRIMARY KEY (supplier_id, supplier_catalog_number),
                FOREIGN KEY (supplier_id) REFERENCES suppliers(id) ON DELETE CASCADE
            );
            """);

                st.executeUpdate("""
            CREATE TABLE IF NOT EXISTS item_discounts (
                supplier_id             INTEGER,
                supplier_catalog_number INTEGER,
                quantity                INTEGER,
                discount                REAL,
                FOREIGN KEY (supplier_id, supplier_catalog_number)
                    REFERENCES items(supplier_id, supplier_catalog_number) ON DELETE CASCADE
            );
            """);

                st.executeUpdate("""
            CREATE TABLE IF NOT EXISTS agreement_items (
                agreement_id            INTEGER,
                supplier_id             INTEGER,
                supplier_catalog_number INTEGER,
                PRIMARY KEY (agreement_id, supplier_id, supplier_catalog_number),
                FOREIGN KEY (agreement_id) REFERENCES agreements(agreement_id) ON DELETE CASCADE,
                FOREIGN KEY (supplier_id, supplier_catalog_number)
                    REFERENCES items(supplier_id, supplier_catalog_number) ON DELETE CASCADE
            );
            """);

                /* ---------- orders ------------------------------------------------------ */

                st.executeUpdate("""
            CREATE TABLE IF NOT EXISTS orders (
                order_id                INTEGER PRIMARY KEY,
                supplier_id             INTEGER NOT NULL,
                supplier_name           TEXT    NOT NULL,
                contact_name            TEXT    NOT NULL,
                contact_email           TEXT    NOT NULL,
                contact_phone           TEXT    NOT NULL,
                order_date              INTEGER NOT NULL,      -- millis since epoch
                expected_delivery_date  INTEGER,               -- nullable
                delivery_method         TEXT    NOT NULL,
                status                  TEXT    NOT NULL,
                total_cost              REAL    NOT NULL,
                FOREIGN KEY (supplier_id) REFERENCES suppliers(id) ON DELETE CASCADE
            );
            """);

                st.executeUpdate("""
            CREATE TABLE IF NOT EXISTS order_items (
                order_id                INTEGER,
                supplier_id             INTEGER,
                supplier_catalog_number INTEGER,
                quantity                INTEGER NOT NULL,
                price                   REAL    NOT NULL,
                FOREIGN KEY (order_id)  REFERENCES orders(order_id) ON DELETE CASCADE,
                FOREIGN KEY (supplier_id, supplier_catalog_number)
                    REFERENCES items(supplier_id, supplier_catalog_number) ON DELETE CASCADE
            );
            """);

            }
        } catch (Exception e) {
            System.err.println("Database initialization failed:");
            e.printStackTrace();
            throw new ExceptionInInitializerError(e);
        }
    }


    private Database() {}

    public static Connection getConnection() throws SQLException {
        if (conn == null || conn.isClosed()) {
            conn = DriverManager.getConnection(DB_URL);
        }
        return conn;
    }

    public static void clearData() throws SQLException {
        Connection connection = getConnection();
        boolean originalAutoCommit = connection.getAutoCommit(); // שומר את המצב המקורי

        try (Statement st = connection.createStatement()) {
            connection.setAutoCommit(false); // טרנזקציה אחת לכל המחיקות

            st.executeUpdate("DELETE FROM order_items");
            st.executeUpdate("DELETE FROM orders");
            st.executeUpdate("DELETE FROM agreement_items");
            st.executeUpdate("DELETE FROM agreement_delivery_days");
            st.executeUpdate("DELETE FROM agreements");
            st.executeUpdate("DELETE FROM item_discounts");
            st.executeUpdate("DELETE FROM items");
            st.executeUpdate("DELETE FROM supplier_contacts");
            st.executeUpdate("DELETE FROM suppliers");

            connection.commit(); // מאשר את השינויים
        } catch (SQLException e) {
            connection.rollback(); // מחזיר לאחור אם יש שגיאה
            throw e;
        } finally {
            connection.setAutoCommit(originalAutoCommit); // מחזיר את המצב הקודם של auto-commit
        }
    }


}
