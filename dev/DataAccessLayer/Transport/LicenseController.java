package DataAccessLayer.Transport;

import java.nio.file.Path;
import java.nio.file.Paths;

public class LicenseController {
    private final String _connection; // Database connection string
    public static final String TABLE_NAME = "LicenseDAO";
    private int rowsEffected = 0;
    public LicenseController() {
        String currentDirectory = System.getProperty("user.dir");

        Path dbPath = Paths.get(currentDirectory, "DataAccessLayer", "DataBase.db")
                .normalize()
                .toAbsolutePath();


        this._connection = "jdbc:sqlite:DataBase.db";
    }

}
