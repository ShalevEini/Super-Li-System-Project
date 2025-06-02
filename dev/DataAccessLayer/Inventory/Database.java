package DataAccessLayer.Inventory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public final class Database {
    private static final String DB_URL = "jdbc:sqlite:Inventory.db";
    private static Connection conn;

    static {
        try {
            Class.forName("org.sqlite.JDBC");
            conn = DriverManager.getConnection(DB_URL);
            System.out.println("Connected to DataBase");

            try (Statement st = conn.createStatement()) {

                /* enforce FK constraints */
                st.execute("PRAGMA foreign_keys = ON");

                /* ---------- core tables ------------------------------------------------ */

                st.executeUpdate("CREATE TABLE IF NOT EXISTS category (name TEXT PRIMARY KEY, discount FLOAT NOT NULL);");

                st.executeUpdate("CREATE TABLE IF NOT EXISTS inventory_item (name TEXT PRIMARY KEY, location TEXT NOT NULL, warehouse_count INTEGER NOT NULL, shelf_count INTEGER NOT NULL, discount FLOAT NOT NULL, min_amount INTEGER NOT NULL, initial_price  FLOAT NOT NULL, manufacturer TEXT NOT NULL);");

                st.executeUpdate("CREATE TABLE IF NOT EXISTS defect_items (name TEXT NOT NULL, date INTEGER NOT NULL, amount INTEGER NOT NULL, type TEXT NOT NULL, PRIMARY KEY (name, date, type));");

                st.executeUpdate("CREATE TABLE IF NOT EXISTS category_items (category_name TEXT NOT NULL, item_name TEXT NOT NULL, FOREIGN KEY (category_name) REFERENCES category(name) ON DELETE CASCADE, FOREIGN KEY (item_name) REFERENCES inventory_item(name) ON DELETE CASCADE);");

                st.executeUpdate("CREATE TABLE IF NOT EXISTS subcategories (category_name TEXT NOT NULL, name TEXT NOT NULL, PRIMARY KEY (category_name, name), FOREIGN KEY (category_name) REFERENCES category(name) ON DELETE CASCADE, FOREIGN KEY (name) REFERENCES category(name) ON DELETE CASCADE);");

                st.executeUpdate("CREATE TABLE IF NOT EXISTS item_discounts (category_name TEXT NOT NULL, subcategory_name TEXT NOT NULL, FOREIGN KEY (category_name) REFERENCES category(name) ON DELETE CASCADE, FOREIGN KEY (subcategory_name) REFERENCES category(name) ON DELETE CASCADE);");

                System.out.println("Database schema created or verified.");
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

}
