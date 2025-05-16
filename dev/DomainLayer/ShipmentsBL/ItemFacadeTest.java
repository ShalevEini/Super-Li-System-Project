package DomainLayer.ShipmentsBL;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ItemFacadeTest {
    private  static ItemFacade itemFacade;
    @BeforeAll
    static  void  setup(){
        itemFacade=new ItemFacade();
        itemFacade.DeleteAllData();
        itemFacade.CreateData();
    }
    @AfterAll
    static void resotre(){
        itemFacade.DeleteAllData();
        itemFacade.CreateData();
    }

    @Test
    void AddItem(){
        ItemBL itemBL =itemFacade.addItem("6",6);
        ItemBL itemBL1=itemFacade.getItem("6");
        assertEquals(itemBL.getName(),"6");
        assertEquals(itemBL.getWeight(),6);
        assertEquals(itemBL1.getName(),"6");
        assertEquals(itemBL1.getWeight(),6);
    }
    @Test
    void Remove(){
        ItemBL itemBL =itemFacade.removeItem("1");
        ItemBL itemBL1=itemFacade.getItem("1");
        assertEquals(itemBL.getName(),"1");
        assertEquals(itemBL.getWeight(),1);
        assertNull(itemBL1);
    }
    @Test
    void getItem(){
        ItemBL itemBL1=itemFacade.getItem("2");
        assertEquals(itemBL1.getName(),"2");
        assertEquals(itemBL1.getWeight(),2);
    }


}