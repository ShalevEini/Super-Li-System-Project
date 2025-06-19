package PresentationLayer.Inventory;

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
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Category: ").append(name).append("\n");
        sb.append("Discount: ").append(discount).append("%\n");

        sb.append("Items: ");
        if (items != null && !items.isEmpty()) {
            sb.append(String.join(", ", items)).append("\n");
        } else {
            sb.append("None\n");
        }

        sb.append("Subcategories: ");
        if (subcategories != null && !subcategories.isEmpty()) {
            sb.append(String.join(", ", subcategories)).append("\n");
        } else {
            sb.append("None\n");
        }

        return sb.toString();
    }

}
