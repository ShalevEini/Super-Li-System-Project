package DomainLayer.ShipmentsBL;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SiteFacadeTest {
    private  static SiteFacade siteFacade;
    @BeforeAll
    static  void  setup(){
        siteFacade=new SiteFacade();
        siteFacade.DeleteAllTheData();
        siteFacade.CreateData();
    }
    @AfterAll
    static void resotre(){
        siteFacade.DeleteAllTheData();
        siteFacade.CreateData();
    }

    @Test
    void AddItem(){
        SiteBL siteBL =siteFacade.addSite("6","6","6");
        SiteBL siteBL1=siteFacade.removeSite("6");
        assertEquals(siteBL.getAddress(),"6");
        assertEquals(siteBL.getContactPerson(),"6");
        assertEquals(siteBL.getPhoneNumber(),"6");
        assertEquals(siteBL1.getAddress(),"6");
        assertEquals(siteBL1.getContactPerson(),"6");
        assertEquals(siteBL1.getPhoneNumber(),"6");
    }
    @Test
    void Remove(){
        SiteBL siteBL =siteFacade.removeSite("1");
        Exception exception = assertThrows(RuntimeException.class, () -> {
            siteFacade.getSite("1");
        });

        assertEquals("Address is not in use", exception.getMessage()); // optional: check the message

    assertEquals(siteBL.getAddress(),"1");
    assertEquals(siteBL.getPhoneNumber(),"1");
    assertEquals(siteBL.getContactPerson(),"1");

    }
    @Test
    void getItem(){
        SiteBL siteBL=siteFacade.getSite("2");
        assertEquals(siteBL.getAddress(),"2");
        assertEquals(siteBL.getContactPerson(),"2");
        assertEquals(siteBL.getPhoneNumber(),"2");
    }

}