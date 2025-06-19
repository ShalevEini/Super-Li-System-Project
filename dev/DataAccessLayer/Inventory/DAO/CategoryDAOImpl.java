package DataAccessLayer.Inventory.DAO;
import DTO.Inventory.CategoryDTO;
import DTO.Inventory.ItemCategoryDTO;
import DTO.Inventory.SubcategoriesDTO;
import DataAccessLayer.Inventory.API.CategoryDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CategoryDAOImpl implements CategoryDAO {
    private final Connection conn;

    public CategoryDAOImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public CategoryDTO save(CategoryDTO a) throws SQLException {
        String sql = "INSERT INTO category(name, discount) VALUES(?,?) ON CONFLICT(name) DO UPDATE SET discount = excluded.discount";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.name);
            ps.setFloat(2, a.discount);
            ps.executeUpdate();
            return a;
        }
    }

    @Override
    public List<ItemCategoryDTO> findAllItemCategories(String name) throws SQLException {
        String sql = "SELECT item_name,category_name FROM category_items WHERE category_name = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            try (ResultSet rs = ps.executeQuery()) {
                List<ItemCategoryDTO> categories = new ArrayList<>();
                while (rs.next()) {
                    ItemCategoryDTO category = new ItemCategoryDTO();
                    category.itemName=rs.getString("item_name");
                    category.categoryName=rs.getString("category_name");

                    categories.add(category);
                }
                return categories; // empty list if none
            }
        }

    }

    @Override
    public CategoryDTO find(String name) throws SQLException {
        String sql = "SELECT * FROM category WHERE name = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null; // null-if-absent
            }
        }
    }

    @Override
    public void delete(String name) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM category WHERE name = ?")) {
            ps.setString(1, name);
            ps.executeUpdate();
        }
    }

    @Override
    public void setDiscount(String name, float discount) throws SQLException {
        String sql = "UPDATE category SET discount = ? WHERE name = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setFloat(1, discount);
            ps.setString(2, name);
            ps.executeUpdate();
        }
    }

    @Override
    public List<CategoryDTO> findAll() throws SQLException {
        String sql = "SELECT * FROM category";
        List<CategoryDTO> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(map(rs));
            }
        }
        return list;
    }

    @Override
    public void deleteAll() throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM category")) {
            ps.executeUpdate();
        }
        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM category_items")) {
            ps.executeUpdate();
        }
        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM subcategories")) {
            ps.executeUpdate();
        }
    }


    @Override
    public void deleteSubcategories(String categoryName) throws SQLException {
        String sql = "DELETE FROM subcategories WHERE category_name = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, categoryName);
            ps.executeUpdate();
        }
    }

    @Override
    public void deleteCategory(String categoryName) throws SQLException {
        deleteSubcategories(categoryName); // delete all subcategories first
        delete(categoryName); // then delete the category itself
    }

    private CategoryDTO map(ResultSet rs) throws SQLException {
        CategoryDTO category = new CategoryDTO();
        category.name = rs.getString("name");
        category.discount = rs.getFloat("discount");
        return category;
    }

    @Override
    public SubcategoriesDTO addSubcategory(SubcategoriesDTO subcategory) throws SQLException {
        // Ensure subcategory exists as a category if schema requires it
        String checkCategorySql = "SELECT 1 FROM category WHERE name = ?";
        try (PreparedStatement checkCat = conn.prepareStatement(checkCategorySql)) {
            checkCat.setString(1, subcategory.subcategory);
            try (ResultSet rs = checkCat.executeQuery()) {
                if (!rs.next()) {
                    String insertCatSql = "INSERT INTO category(name, discount) VALUES(?, ?)";
                    try (PreparedStatement insertCat = conn.prepareStatement(insertCatSql)) {
                        insertCat.setString(1, subcategory.subcategory);
                        insertCat.setFloat(2, 0); // default discount
                        insertCat.executeUpdate();
                    }
                }
            }
        }

        // Then insert subcategory if it doesn't exist
        String checkSql = "SELECT 1 FROM subcategories WHERE category_name = ? AND name = ?";
        try (PreparedStatement check = conn.prepareStatement(checkSql)) {
            check.setString(1, subcategory.category);
            check.setString(2, subcategory.subcategory);
            try (ResultSet rs = check.executeQuery()) {
                if (!rs.next()) {
                    String insertSql = "INSERT INTO subcategories(category_name, name) VALUES(?, ?)";
                    try (PreparedStatement insert = conn.prepareStatement(insertSql)) {
                        insert.setString(1, subcategory.category);
                        insert.setString(2, subcategory.subcategory);
                        insert.executeUpdate();
                    }
                }
            }
        }

        return subcategory;
    }



    @Override
    public List<SubcategoriesDTO> findSubcategories(String categoryName) throws SQLException {
        String sql = "SELECT * FROM subcategories WHERE category_name = ?";
        List<SubcategoriesDTO> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, categoryName);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    SubcategoriesDTO subcategory = new SubcategoriesDTO();
                    subcategory.subcategory = rs.getString("name");
                    subcategory.category = rs.getString("category_name");
                    list.add(subcategory);
                }
            }
        }
        return list;
    }

    @Override
    public void deleteSubcategory(String categoryName, String subcategoryName) throws SQLException {
        String sql = "DELETE FROM subcategories WHERE category_name = ? AND name = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, categoryName);
            ps.setString(2, subcategoryName);
            ps.executeUpdate();
        }
    }
}
