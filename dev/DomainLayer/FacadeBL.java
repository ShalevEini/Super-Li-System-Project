package DomainLayer;
import DomainLayer.ShipmentsBL.TransportBL;
import DomainLayer.ShipmentsBL.TruckBL;
import DomainLayer.WorkersBL.WorkerBL;

import java.util.*;

public class FacadeBL {

    //Singleton
    private static FacadeBL instance = null;

    private Hashtable<Integer, TransportBL> transports = new Hashtable<>();
    private final Map<String, TruckBL> trucks = new HashMap<>();
    private final Map<Integer, WorkerBL> workers = new HashMap<>();

    private FacadeBL() {
        // Private constructor to prevent instantiation
    }
    public static FacadeBL getInstance() {
        if (instance == null) {
            instance = new FacadeBL();
        }
        return instance;
    }

    public void clear() {
        transports.clear();
        trucks.clear();
        workers.clear();
    }
    public TransportBL addTransport(int id, TransportBL transport) {
        if(transports.containsKey(id))
            throw new RuntimeException("Transport already exists.");
        transports.put(id, transport);
        return transport;
    }

    public TransportBL getTransport(int id) {
        if(!transports.containsKey(id))
            throw new RuntimeException("Transport not found.");
        return transports.get(id);
    }

    public void removeTransport(int id) {
        if(!transports.containsKey(id))
            throw new RuntimeException("Transport not found.");
        transports.remove(id);
    }
}
