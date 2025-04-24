package DomainLayer;

import com.sun.jdi.connect.Transport;

import java.util.Dictionary;
import java.util.Hashtable;

public class TransportFacade {
    private Dictionary<String, Transport> transports;

    public TransportFacade() {
        this.transports = new Hashtable<String, Transport>();
    }

    public Transport getTransport(String transportId) {
        return transports.get(transportId);
    }

    public void addTransport(String transportId, Transport transport) {
        transports.put(transportId, transport);
    }
}

