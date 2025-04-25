package DomainLayer;
import java.util.*;

public class TransportFacade {
    private Hashtable<Integer, TransportBL> transports = new Hashtable<>();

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
