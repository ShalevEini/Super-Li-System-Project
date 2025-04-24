package DomainLayer;

import java.util.Dictionary;
import java.util.Hashtable;

public class TruckFacade {
    private Dictionary<Integer, TruckBL> trucks;

    public TruckFacade() {
        this.trucks = new Hashtable<Integer, TruckBL>();
    }

    public TruckBL getTruck(int truckId) {
        return trucks.get(truckId);
    }
    public void addTruck(int truckId, TruckBL truck) {
        trucks.put(truckId, truck);
    }
    public void removeTruck(int truckId) {
        trucks.remove(truckId);
    }

}
