package ServiceLayer.Inventory;

import java.util.ArrayList;
import java.util.List;
import ServiceLayer.ServiceFactory;
import BuisnessLayer.Inventory.CategoryBL;

public class CategorySL {
    private String name;
    private List<String> items;
    private List<String> subcategories;
    private float discount;

    public CategorySL(CategoryBL category) {
        this.name = category.getName();
        this.items = new ArrayList<>(category.getItems());
        this.subcategories = new ArrayList<>(category.getSubcategories());
        this.discount = category.getDiscount();
    }

    public CategorySL(String name, List<String> items, List<String> subcategories) {
        this.name = name;
        this.items = items;
        this.subcategories = subcategories;
        this.discount = 0;
    }

    public String getName() {
        return name;
    }

    public List<String> getItems() {
        return items;
    }

    public List<String> getAllItems() {
        List<String> Allitems = new ArrayList<>();
        Allitems.addAll(items);
        if (subcategories.isEmpty()) {
            return items;
        }
        for (String subcategory : subcategories) {
            Response<CategorySL> response = ServiceFactory.getInstance().getCategoryService().getCategory(subcategory);
            if (response.isSuccess() && response.getData() != null) {
                Allitems.addAll(response.getData().getAllItems());
            }
        }
        return Allitems;
    }

    public List<String> getSubcategories() {
        return subcategories;
    }

    public float getDiscount() {
        return discount;
    }

    public void setDiscount(float discount) {
        this.discount = discount;
    }

    public void addItem(String itemName) {
        items.add(itemName);
    }

    public void addSubcategory(String subcategoryName) {
        subcategories.add(subcategoryName);
    }
}
