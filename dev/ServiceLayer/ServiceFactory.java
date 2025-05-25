package ServiceLayer;

public class ServiceFactory {
    private static ServiceFactory instance = null;
    private final ItemService itemService;
    private final CategoryService categoryService;

    private ServiceFactory() {
        this.itemService = new ItemService();
        this.categoryService = new CategoryService();
    }

    public static ServiceFactory getInstance() {
        if (instance == null) {
            instance = new ServiceFactory();
        }
        return instance;
    }

    public ItemService getItemService() {
        return itemService;
    }

    public CategoryService getCategoryService() {
        return categoryService;
    }
}
