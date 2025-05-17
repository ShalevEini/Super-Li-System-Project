package DomainLayer.ShipmentsBL;

import DataAccessLayer.DocumentItemDAO;
import DomainLayer.*;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class TransportFacadeTest {
    private  static  TransportFacade transportFacade;
    @BeforeAll
     static void setup(){
        BranchFacade branchFacade = new BranchFacade(); // create dummy if needed
        RoleFacade roleFacade = new RoleFacade();       // create dummy if needed
        WorkerFacade workerFacade = new WorkerFacade(branchFacade, roleFacade);
        ShiftFacade shiftFacade=new ShiftFacade(workerFacade,roleFacade,branchFacade);
        SiteFacade siteFacade=new SiteFacade();
        TruckFacade truckFacade=new TruckFacade();
        ItemFacade itemFacade=new ItemFacade();
        transportFacade=new TransportFacade(shiftFacade,truckFacade,itemFacade,siteFacade,workerFacade,branchFacade);
        transportFacade.DeleteAllTheData();
        transportFacade.CreateData();
    }
    @AfterAll
    static void  restore(){
        transportFacade.DeleteAllTheData();
        transportFacade.CreateData();
    }

    @Test
    void createTransportSuccessfully(){
        LocalDateTime dateTime = LocalDateTime.of(2026, 5, 18, 12, 0);
        Map<String, Map<String,Integer>> products=new HashMap<>();
        Map<String,Integer> super1=new HashMap<>();
        super1.put("1",50);
        super1.put("2",10);
        Map<String,Integer> super2=new HashMap<>();
        super2.put("1",50);
        super2.put("2",10);
        products.put("super1",super1);
        products.put("super2",super2);

        TransportBL transportBL=transportFacade.AddTransport("4","4", ShiftBL.shiftType.Day,
                dateTime,products,"2");
        assertEquals(transportBL.getDriverName(),"4");
        assertEquals(transportBL.getTruck(),"4");
        assertEquals(transportBL.getShiftType(),ShiftBL.shiftType.Day);
        assertEquals(transportBL.getDateTime(),LocalDateTime.of(2026, 5, 18, 12, 0));
        assertEquals(transportBL.getSource().getAddress(),"2");

        for (TransportDocumentBL doc : transportBL.getDestinations()) {
            String destName = doc.getDestination().getName();
            Map<ItemBL, Integer> items = doc.getItems();

            if (destName.equals("super1")) {
                assertEquals(2, items.size());
                assertTrue(items.values().contains(50));
                assertTrue(items.values().contains(10));
            } else if (destName.equals("super2")) {
                assertEquals(2, items.size());
                assertTrue(items.values().contains(50));
                assertTrue(items.values().contains(10));
            } else {
                fail("Unexpected destination: " + destName);
            }
        }
        assertEquals(transportBL.getTransportWeight(),140);
    }

    @Test
    void createTransportFailsWithoutStorekeeper() {
        LocalDateTime dateTime = LocalDateTime.of(2026, 5, 19, 12, 0);

        Map<String, Map<String, Integer>> products = new HashMap<>();
        Map<String, Integer> super1 = new HashMap<>();
        super1.put("1", 50);
        super1.put("2", 10);
        products.put("super1", super1);

        // Expecting an exception because worker "8" is not a storekeeper
        Exception exception = assertThrows(RuntimeException.class, () -> {
            transportFacade.AddTransport("8", "4", ShiftBL.shiftType.Day, dateTime, products, "1");
        });

        // Optional: check message
        assertEquals("there is no storekeeper in the source", exception.getMessage());

    }
    @Test
    void removeTransportFailsIfTransportDoesNotExist_case1() {
        LocalDateTime dateTime = LocalDateTime.of(2026, 5, 18, 12, 0);

        Exception exception = assertThrows(RuntimeException.class, () -> {
            transportFacade.removeTransport("8", dateTime, "1", ShiftBL.shiftType.Day);
        });

        assertEquals("the transport you are trying to delete is not exist", exception.getMessage());
    }
    @Test
    void removeTransportFailsIfTransportDoesNotExist_case2() {
        LocalDateTime dateTime = LocalDateTime.of(2026, 5, 18, 12, 0);

        Exception exception = assertThrows(RuntimeException.class, () -> {
            transportFacade.removeTransport("8", dateTime, "0", ShiftBL.shiftType.Night);
        });

        assertEquals("the transport you are trying to delete is not exist", exception.getMessage());


    }
    @Test
    void removeTransportSuccessfully(){
        LocalDateTime dateTime = LocalDateTime.of(2026, 5, 18, 12, 0);
        TransportBL transportBL=  transportFacade.removeTransport("8", dateTime, "1", ShiftBL.shiftType.Night);
        assertEquals(transportBL.getDriverName(),"8");
        assertEquals(transportBL.getTruck(),"1");
        assertEquals(transportBL.getShiftType(),ShiftBL.shiftType.Night);
        assertEquals(transportBL.getDateTime(),LocalDateTime.of(2026, 5, 18, 12, 0));
        assertEquals(transportBL.getSource().getAddress(),"1");

        for (TransportDocumentBL doc : transportBL.getDestinations()) {
            String destName = doc.getDestination().getName();
            Map<ItemBL, Integer> items = doc.getItems();

            if (destName.equals("super1")) {
                assertEquals(2, items.size());
                assertTrue(items.values().contains(50));
                assertTrue(items.values().contains(10));
            }  else {
                fail("Unexpected destination: " + destName);
            }
        }
        assertEquals(transportBL.getTransportWeight(),70);
    }
    @Test
    void createAndThenRemoveTransportSuccessfully(){

        LocalDateTime dateTime = LocalDateTime.of(2026, 5, 20, 12, 0);
        Map<String, Map<String,Integer>> products=new HashMap<>();
        Map<String,Integer> super1=new HashMap<>();
        super1.put("1",50);
        super1.put("2",10);
        products.put("super1",super1);


        TransportBL transportBL=transportFacade.AddTransport("8","4", ShiftBL.shiftType.Night,
                dateTime,products,"1");
        assertEquals(transportBL.getDriverName(),"8");
        assertEquals(transportBL.getTruck(),"4");
        assertEquals(transportBL.getShiftType(),ShiftBL.shiftType.Night);
        assertEquals(transportBL.getDateTime(),LocalDateTime.of(2026, 5, 20, 12, 0));
        assertEquals(transportBL.getSource().getAddress(),"1");

        for (TransportDocumentBL doc : transportBL.getDestinations()) {
            String destName = doc.getDestination().getName();
            Map<ItemBL, Integer> items = doc.getItems();

            if (destName.equals("super1")) {
                assertEquals(2, items.size());
                assertTrue(items.values().contains(50));
                assertTrue(items.values().contains(10));
            } else if (destName.equals("super2")) {
                assertEquals(2, items.size());
                assertTrue(items.values().contains(50));
                assertTrue(items.values().contains(10));
            } else {
                fail("Unexpected destination: " + destName);
            }
        }
        assertEquals(transportBL.getTransportWeight(),70);

         transportBL=  transportFacade.removeTransport("8", dateTime, "4", ShiftBL.shiftType.Night);
        assertEquals(transportBL.getDriverName(),"8");
        assertEquals(transportBL.getTruck(),"4");
        assertEquals(transportBL.getShiftType(),ShiftBL.shiftType.Night);
        assertEquals(transportBL.getDateTime(),LocalDateTime.of(2026, 5, 20, 12, 0));
        assertEquals(transportBL.getSource().getAddress(),"1");

        for (TransportDocumentBL doc : transportBL.getDestinations()) {
            String destName = doc.getDestination().getName();
            Map<ItemBL, Integer> items = doc.getItems();

            if (destName.equals("super1")) {
                assertEquals(2, items.size());
                assertTrue(items.values().contains(50));
                assertTrue(items.values().contains(10));
            }  else {
                fail("Unexpected destination: " + destName);
            }
        }
        assertEquals(transportBL.getTransportWeight(),70);
    }
    @Test
    void createTransportFailsDueToMissingTruckLicense(){
        LocalDateTime dateTime = LocalDateTime.of(2026, 5, 20, 12, 0);

        Map<String, Map<String, Integer>> products = new HashMap<>();
        Map<String, Integer> super1 = new HashMap<>();
        super1.put("1", 50);
        super1.put("2", 10);
        products.put("super1", super1);

        // Expecting an exception because worker "8" is not a storekeeper
        Exception exception = assertThrows(RuntimeException.class, () -> {
            transportFacade.AddTransport("4", "1", ShiftBL.shiftType.Night, dateTime, products, "1");
        });

        // Optional: check message
        assertEquals("he is not driver", exception.getMessage());
    }
    @Test
    void createTransportFailsDueToOverweight(){
        LocalDateTime dateTime = LocalDateTime.of(2026, 5, 20, 12, 0);

        Map<String, Map<String, Integer>> products = new HashMap<>();
        Map<String, Integer> super1 = new HashMap<>();
        super1.put("1", 50);
        super1.put("2", 10000);
        products.put("super1", super1);

        // Expecting an exception because worker "8" is not a storekeeper
        Exception exception = assertThrows(RuntimeException.class, () -> {
            transportFacade.AddTransport("4", "3", ShiftBL.shiftType.Night, dateTime, products, "1");
        });

        // Optional: check message
        assertEquals("the weight is too big", exception.getMessage());
    }
    @Test
    void createTransportFailsWhenTruckAlreadyAssigned(){
        LocalDateTime dateTime = LocalDateTime.of(2026, 5, 19, 12, 0);

        Map<String, Map<String, Integer>> products = new HashMap<>();
        Map<String, Integer> super1 = new HashMap<>();
        super1.put("1", 50);
        super1.put("2", 10000);
        products.put("super1", super1);

        // Expecting an exception because worker "8" is not a storekeeper
        Exception exception = assertThrows(RuntimeException.class, () -> {
            transportFacade.AddTransport("8", "3", ShiftBL.shiftType.Night, dateTime, products, "1");
        });

        // Optional: check message
        assertEquals("he is not driver", exception.getMessage());
    }
    @Test
    void addItemToTransportAndThenRemoveItSuccessfully(){
        LocalDateTime dateTime = LocalDateTime.of(2026, 5, 19, 12, 0);

          TransportBL transportBL=  transportFacade.addTransportItem("super1", 3
                  ,"1","8",dateTime,"1", ShiftBL.shiftType.Night);
//          TransportDocumentBL transportDocumentBL=null;
          for(TransportDocumentBL transportDocumentBL1:transportBL.getDestinations()){
//              assert transportDocumentBL1 != null;
              if(transportDocumentBL1.getDestination().getName().equals("super1")){
                  assertEquals(transportDocumentBL1.getNumber("1"),53);
              }
          }
         transportBL=  transportFacade.removeTransportItem(3,"1","8","super1",dateTime
                ,"1", ShiftBL.shiftType.Night);

        for(TransportDocumentBL transportDocumentBL1:transportBL.getDestinations()){
//              assert transportDocumentBL1 != null;
            if(transportDocumentBL1.getDestination().getName().equals("super1")){
                assertEquals(transportDocumentBL1.getNumber("1"),50);
            }
        }
    }
    @Test
    void removeItemFromTransportAndThenReAddSuccessfully(){
        LocalDateTime dateTime = LocalDateTime.of(2026, 5, 19, 12, 0);
        TransportBL transportBL=  transportFacade.removeTransportItem(3,"1","8","super1",dateTime
                ,"1", ShiftBL.shiftType.Night);

//          TransportDocumentBL transportDocumentBL=null;
        for(TransportDocumentBL transportDocumentBL1:transportBL.getDestinations()){
//              assert transportDocumentBL1 != null;
            if(transportDocumentBL1.getDestination().getName().equals("super1")){
                assertEquals(transportDocumentBL1.getNumber("1"),47);
            }
        }
         transportBL=  transportFacade.addTransportItem("super1", 3
                ,"1","8",dateTime,"1", ShiftBL.shiftType.Night);

        for(TransportDocumentBL transportDocumentBL1:transportBL.getDestinations()){
//              assert transportDocumentBL1 != null;
            if(transportDocumentBL1.getDestination().getName().equals("super1")){
                assertEquals(transportDocumentBL1.getNumber("1"),50);
            }
        }
    }
    @Test
    void removeMoreItemsThanExistFails(){
        LocalDateTime dateTime = LocalDateTime.of(2026, 5, 19, 12, 0);

        Exception exception = assertThrows(RuntimeException.class, () -> {
            TransportBL transportBL=  transportFacade.removeTransportItem(51,"1","8","super1",dateTime
                    ,"1", ShiftBL.shiftType.Night);
        });
        assertEquals("you remove too much item", exception.getMessage()); // optional: check the message
    }
    @Test
    void addItemFailsDueToExceedingWeightLimit(){
        LocalDateTime dateTime = LocalDateTime.of(2026, 5, 19, 12, 0);


        Exception exception = assertThrows(RuntimeException.class, () -> {
            TransportBL transportBL=  transportFacade.addTransportItem("super1", 10000000
                    ,"1","8",dateTime,"1", ShiftBL.shiftType.Night);
        });
        assertEquals("the weight is too big", exception.getMessage()); // optional: check the message
    }
    @Test
    void removeItemFailsIfBranchWouldBeLeftWithoutAnyItems(){

        LocalDateTime dateTime = LocalDateTime.of(2026, 5, 20, 12, 0);
        Map<String, Map<String,Integer>> products=new HashMap<>();
        Map<String,Integer> super1=new HashMap<>();
        super1.put("1",50);
        super1.put("2",10);
        products.put("super1",super1);


        TransportBL transportBL=transportFacade.AddTransport("8","4", ShiftBL.shiftType.Night,
                dateTime,products,"1");

        Exception exception = assertThrows(RuntimeException.class, () -> {
            TransportBL transportBL1=  transportFacade.removeTransportItem(50,"1","8","super1",dateTime
                    ,"4", ShiftBL.shiftType.Night);
             transportBL1=  transportFacade.removeTransportItem(10,"2","8","super1",dateTime
                    ,"4", ShiftBL.shiftType.Night);
        });
        assertEquals("you can not delete this product because if you do it the branch will hsve no order so his worker do not need to get to the transport", exception.getMessage()); // optional: check the message
        transportBL=  transportFacade.removeTransport("8", dateTime, "4", ShiftBL.shiftType.Night);
    }
    @Test
    void changeDriverAndThenRestoreSuccessfully(){
        LocalDateTime dateTime = LocalDateTime.of(2026, 5, 19, 12, 0);
        TransportBL transportBL=transportFacade.changeDriver("8",dateTime,"1", ShiftBL.shiftType.Night,"9");
        assertEquals(transportBL.getDriverName(),"9");
         transportBL=transportFacade.changeDriver("9",dateTime,"1", ShiftBL.shiftType.Night,"8");
        assertEquals(transportBL.getDriverName(),"8");
    }
    @Test
    void changeTruckAndThenRestoreSuccessfully(){
        LocalDateTime dateTime = LocalDateTime.of(2026, 5, 19, 12, 0);
        TransportBL transportBL=transportFacade.changeTruck("8",dateTime,"1", ShiftBL.shiftType.Night,"4");
        assertEquals(transportBL.getTruck(),"4");
         transportBL=transportFacade.changeTruck("8",dateTime,"4", ShiftBL.shiftType.Night,"1");
        assertEquals(transportBL.getTruck(),"1");
    }
    @Test
    void changeDriverFailsIfNewDriverHasConflict(){
        LocalDateTime dateTime = LocalDateTime.of(2026, 5, 19, 12, 0);
        Exception exception = assertThrows(RuntimeException.class, () -> {
            TransportBL transportBL=transportFacade.changeDriver("8",dateTime,"1", ShiftBL.shiftType.Night,"10");
        });
        assertEquals(exception.getMessage(),"the truck is not free");
    }
    @Test
    void changeTruckFailsIfDriverCannotOperateTruck(){
        LocalDateTime dateTime = LocalDateTime.of(2026, 5, 19, 12, 0);
        TransportBL transportBL=transportFacade.changeDriver("8",dateTime,"1", ShiftBL.shiftType.Night,"9");

        assertEquals(transportBL.getDriverName(),"9");
        Exception exception = assertThrows(RuntimeException.class, () -> {
            transportFacade.changeTruck("9",dateTime,"1", ShiftBL.shiftType.Night,"5");

        });
        assertEquals(exception.getMessage(),"you can not drive this truck");
         transportBL=transportFacade.changeDriver("9",dateTime,"1", ShiftBL.shiftType.Night,"8");
        assertEquals(transportBL.getDriverName(),"8");
    }
    @Test
    void getAllTransportsForDriver_returnsOnlyHisTransports(){
        List<TransportBL> transportBLS=transportFacade.getTransportList("8");
        for(TransportBL transportBL:transportBLS){
            assertEquals(transportBL.getDriverName(),"8");
        }
    }
    @Test
    void addTransportForDriverIncreasesTransportListSize(){
        List<TransportBL> transportBLS=transportFacade.getTransportList("8");
        for(TransportBL transportBL:transportBLS){
            assertEquals(transportBL.getDriverName(),"8");
        }
        int size=transportBLS.size();

        LocalDateTime dateTime = LocalDateTime.of(2026, 5, 20, 12, 0);
        Map<String, Map<String,Integer>> products=new HashMap<>();
        Map<String,Integer> super1=new HashMap<>();
        super1.put("1",50);
        super1.put("2",10);
        products.put("super1",super1);
        TransportBL transportBL=transportFacade.AddTransport("8","4", ShiftBL.shiftType.Night,
                dateTime,products,"1");
         transportBLS=transportFacade.getTransportList("8");
         assertEquals(transportBLS.size()-1,size);
        transportBL=  transportFacade.removeTransport("8", dateTime, "4", ShiftBL.shiftType.Night);
    }
    @Test
    void getAllTransportsFromSystemMap_returnsExpectedListSize(){
        List<TransportBL> transportBLS=transportFacade.getTransportMap();

        int size=transportBLS.size();

        LocalDateTime dateTime = LocalDateTime.of(2026, 5, 20, 12, 0);
        Map<String, Map<String,Integer>> products=new HashMap<>();
        Map<String,Integer> super1=new HashMap<>();
        super1.put("1",50);
        super1.put("2",10);
        products.put("super1",super1);
        TransportBL transportBL=transportFacade.AddTransport("8","4", ShiftBL.shiftType.Night,
                dateTime,products,"1");
        transportBLS=transportFacade.getTransportMap();
        assertEquals(transportBLS.size()-1,size);
        transportBL=  transportFacade.removeTransport("8", dateTime, "4", ShiftBL.shiftType.Night);
    }
    @Test
    void createTransportFailsWhenNoShiftExists(){
        LocalDateTime dateTime = LocalDateTime.of(2026, 5, 25, 12, 0);
        Map<String, Map<String,Integer>> products=new HashMap<>();
        Map<String,Integer> super1=new HashMap<>();
        super1.put("1",50);
        super1.put("2",10);
        products.put("super1",super1);



        Exception exception = assertThrows(RuntimeException.class, () -> {
            TransportBL transportBL=transportFacade.AddTransport("8","4", ShiftBL.shiftType.Night,
                    dateTime,products,"1");
        });
        assertEquals(exception.getMessage(),"shift not found with date: Mon May 25 12:00:00 IDT 2026 and type: Night");
    }
    @Test
    void createTransportFailsWhenDriverInvalid(){
        LocalDateTime dateTime = LocalDateTime.of(2026, 5, 21, 12, 0);
        Map<String, Map<String,Integer>> products=new HashMap<>();
        Map<String,Integer> super1=new HashMap<>();
        super1.put("1",50);
        super1.put("2",10);
        products.put("super1",super1);

        Exception exception = assertThrows(RuntimeException.class, () -> {
            TransportBL transportBL=transportFacade.AddTransport("8","4", ShiftBL.shiftType.Night,
                    dateTime,products,"1");
        });
        assertEquals(exception.getMessage(),"he is not driver");
    }
    @Test
    void RemoveItemThatIsNotExist(){
        LocalDateTime dateTime = LocalDateTime.of(2026, 5, 19, 12, 0);
        Exception exception = assertThrows(RuntimeException.class, () -> {
            TransportBL transportBL=  transportFacade.removeTransportItem(3,"10","8","super1",dateTime
                    ,"1", ShiftBL.shiftType.Night);
        });
        assertEquals(exception.getMessage(),"the item do not exist transport");


    }



}