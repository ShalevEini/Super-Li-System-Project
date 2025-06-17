package presentationLayer.Inventory;

import BuisnessLayer.Inventory.CategoryBL;
import ServiceLayer.Inventory.CategorySL;
import java.util.List;

public class CategoryPL {
    private String name;
    private List<String> items;
    private List<String> subcategories;
    private float discount;

    public CategoryPL(CategoryBL category) {
        this.name = category.getName();
        this.items = category.getItems();
        this.subcategories = category.getSubcategories();
        this.discount = category.getDiscount();
    }

    public CategoryPL(CategorySL category) {
        this.name = category.getName();
        this.items = category.getItems();
        this.subcategories = category.getSubcategories();
        this.discount = category.getDiscount();
    }

    public String getName() {
        return name;
    }

    public List<String> getItems() {
        return items;
    }

    public List<String> getSubcategories() {
        return subcategories;
    }

    public float getDiscount() {
        return discount;
    }
}
