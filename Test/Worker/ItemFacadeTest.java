package Worker;

import DomainLayer.Item.ItemBL;
import DomainLayer.Item.ItemFacade;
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
    void test01_addItem_ShouldStoreAndRetrieveCorrectDetails(){
        ItemBL itemBL =itemFacade.addItem("6",6);
        ItemBL itemBL1=itemFacade.getItem("6");
        assertEquals(itemBL.getName(),"6");
        assertEquals(itemBL.getWeight(),6);
        assertEquals(itemBL1.getName(),"6");
        assertEquals(itemBL1.getWeight(),6);
    }
    @Test
    void test02_removeItem_ShouldReturnItemAndSetNullInStore(){
        ItemBL itemBL =itemFacade.removeItem("1");

        Exception exception = assertThrows(RuntimeException.class, () -> {
            ItemBL itemBL1=itemFacade.getItem("1");
        });

        assertEquals(itemBL.getName(),"1");
        assertEquals(itemBL.getWeight(),1);
        assertEquals("the item doesn't exist",exception.getMessage());

    }
    @Test
    void test03_getItem_WhenExists_ShouldReturnCorrectItem(){
        ItemBL itemBL1=itemFacade.getItem("2");
        assertEquals(itemBL1.getName(),"2");
        assertEquals(itemBL1.getWeight(),2);
    }


}