package DataAccessLayer.Inventory.API;

import DTO.Inventory.CategoryDTO;
import DTO.Inventory.ItemCategoryDTO;
import DTO.Inventory.SubcategoriesDTO;

import java.sql.SQLException;
import java.util.List;

public interface CategoryDAO {
    CategoryDTO save(CategoryDTO a) throws SQLException;
    CategoryDTO find(String name) throws SQLException;                     // null-if-absent
    void delete(String name) throws SQLException;

    void setDiscount(String name, float discount) throws SQLException; // 0 for no discount
    SubcategoriesDTO addSubcategory(SubcategoriesDTO subcategory) throws SQLException;
    List<SubcategoriesDTO> findSubcategories(String categoryName) throws SQLException; // empty list if none
    void deleteSubcategory(String categoryName, String subcategoryName) throws SQLException; // no-op if absent
    List<CategoryDTO> findAll() throws SQLException; // empty list if none
    void deleteAll() throws SQLException; // delete all categories and subcategories
    void deleteSubcategories(String categoryName) throws SQLException; // delete all subcategories of a category
    void deleteCategory(String categoryName) throws SQLException; // delete a category and all its subcategories
    List<ItemCategoryDTO> findAllItemCategories(String name) throws SQLException;
}
