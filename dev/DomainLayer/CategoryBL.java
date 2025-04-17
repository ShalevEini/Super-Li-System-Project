package DomainLayer;
import java.util.List;

public class CategoryBL {
    private String name;
    private List<String> items;
    private List<String> subcategories;
    private float discount;

    public CategoryBL(String name, List<String> items, List<String> subcategories) {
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
