package BuisnessLayer.Inventory;

import DTO.Inventory.CategoryDTO;
import DTO.Inventory.SubcategoriesDTO;
import DTO.Inventory.ItemCategoryDTO;

import java.util.ArrayList;
import java.util.List;

public class CategoryBL {
    private String name;
    private List<String> items;
    private List<String> subcategories;
    private float discount;

    public CategoryBL(String name, List<SubcategoriesDTO> subcategories, List<ItemCategoryDTO> items) {
        this.name = name;
        this.items = new ArrayList<>();
        this.subcategories = new ArrayList<>();
        for (SubcategoriesDTO subcategoriesDTO : subcategories) {
            this.subcategories.add(subcategoriesDTO.subcategory);
        }
        for (ItemCategoryDTO itemCategoryDTO : items) {
            this.items.add(itemCategoryDTO.itemName);
        }

        this.discount = 0;
    }

    public CategoryBL(CategoryDTO dto) {
        this.name = dto.name;
        this.items = new ArrayList<>();
        this.subcategories = new ArrayList<>();
        this.discount = dto.discount;
    }

    public String getName() {
        return name;
    }

    public List<String> getItems() {
        return items;
    }

    public List<String> getAllItems(){
        List<String> Allitems = new ArrayList<>();
        Allitems.addAll(items);
        if(subcategories.isEmpty()){
            return items;
        }
        for (String subcategory : subcategories) {
            CategoryBL subcategoryObj = CategoryFacade.getInstance().getCategory(subcategory);
            if (subcategoryObj != null) {
                Allitems.addAll(subcategoryObj.getAllItems());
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



    ///

    public CategoryDTO toDTO() {
        CategoryDTO categoryDTO = new CategoryDTO();
        categoryDTO.name = this.name;
        categoryDTO.discount = this.discount;

        return categoryDTO;
    }

    public CategoryBL(CategoryDTO dto, List<ItemCategoryDTO> items, List<SubcategoriesDTO> subcategories) {
        this.name = dto.name;
        this.discount = dto.discount;

        this.items = new ArrayList<>();
        for (ItemCategoryDTO item : items) {
            if (item.categoryName.equals(dto.name)) {
                this.items.add(item.itemName);
            }
        }

        this.subcategories = new ArrayList<>();
        for (SubcategoriesDTO subcategory : subcategories) {
            if (subcategory.category.equals(dto.name)) {
                this.subcategories.add(subcategory.subcategory);
            }
        }
    }
}
