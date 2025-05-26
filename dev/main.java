import DTO.SupplierDTO;
import presentationLayer.MenuScreen;
import DataAccessLayer.Database;
import DataAccessLayer.*;

import java.sql.SQLException;

public class main {
    public static void main(String[] args) throws SQLException {
        MenuScreen menu = new MenuScreen();
        //repo.saveSupplier(new SupplierDTO(5, "Acme", "123-456", "DIRECT_TO_BRANCH"));
        //repo.getSupplierById(5);
        menu.start();
    }
}
