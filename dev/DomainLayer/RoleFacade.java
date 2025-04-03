package DomainLayer;

import javax.management.relation.Role;
import java.util.Dictionary;
import java.util.Hashtable;

public class RoleFacade {
    private Dictionary<String, role> roles;
    public RoleFacade() {
        roles = new Hashtable<String,role>();
    }
    public boolean addRole(String role) {
        if(roles.get(role) != null) {
            return false;
        }
        roles.put(role,new role(role,Authority.Worker));
        return true;
    }
    public boolean addWorkerRole(String role, String worker) {

    }

}
