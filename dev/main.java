import DataAccessLayer.ItemController;
import PresentationLayer.FacadeModel;
import PresentationLayer.GUI_PL;

public class main {
    public static void main(String[] args) {
        FacadeModel facadeModel = FacadeModel.getInstance();
        facadeModel.setAdmin();
        facadeModel.loadExampleData();

        ItemController itemController = new ItemController();

        GUI_PL gui = new GUI_PL(facadeModel);
        gui.launchApplication();
    }
}
