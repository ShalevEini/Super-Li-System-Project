package Worker;

import DomainLayer.Truck.TruckBL;
import DomainLayer.Truck.TruckFacade;
import General.LicenseType;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TruckFacadeTest {
    private  static TruckFacade truckFacade;
    @BeforeAll
    static  void  setup(){
        truckFacade=new TruckFacade();
        truckFacade.DeleteAllTheData();
        truckFacade.CreateData();
    }
    @AfterAll
    static void resotre(){
        truckFacade.DeleteAllTheData();
        truckFacade.CreateData();
    }
    @Test
    void test01_addTruck_WithValidData_ShouldCreateTruckSuccessfully(){
        List<LicenseType> licenseTypes1=new ArrayList<>();
        licenseTypes1.add(LicenseType.A);
        TruckBL TruckBL =truckFacade.addTruck("6","6",1000,licenseTypes1,200);
        assertEquals(TruckBL.getLicenseNumber(),"6");
        assertEquals(TruckBL.getModel(),"6");
        assertEquals(TruckBL.getMaxWeight(),1000);
        assertEquals(TruckBL.getTruckWeight(),200);
        assertTrue(TruckBL.getTruckLicenseTypes().contains(LicenseType.A));
    }
    @Test
    void test02_removeTruck_WhenExists_ShouldRemoveAndReturnCorrectTruck(){
        TruckBL truckBL=truckFacade.removeTruck("1");
        Exception exception = assertThrows(RuntimeException.class, () -> {
            truckFacade.getTruck("1");
        });
        assertEquals("Truck does not exist.", exception.getMessage()); // optional: check the message

        assertEquals(truckBL.getLicenseNumber(),"1");
        assertEquals(truckBL.getModel(),"1");
        assertEquals(truckBL.getMaxWeight(),1000);
        assertEquals(truckBL.getTruckWeight(),200);
        assertTrue(truckBL.getTruckLicenseTypes().contains(LicenseType.A));
    }
    @Test
    void test03_getTruck_WhenExists_ShouldReturnCorrectTruckDetails(){
        TruckBL truckBL=truckFacade.getTruck("4");
        assertEquals(truckBL.getLicenseNumber(),"4");
        assertEquals(truckBL.getModel(),"4");
        assertEquals(truckBL.getMaxWeight(),4000);
        assertEquals(truckBL.getTruckWeight(),500);
        assertTrue(truckBL.getTruckLicenseTypes().contains(LicenseType.A));
        assertTrue(truckBL.getTruckLicenseTypes().contains(LicenseType.B));
        assertTrue(truckBL.getTruckLicenseTypes().contains(LicenseType.C));
        assertTrue(truckBL.getTruckLicenseTypes().contains(LicenseType.D));


    }

}