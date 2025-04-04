package DomainLayer;

import javax.management.relation.Role;
import java.util.Dictionary;
import java.util.Hashtable;

public class RoleFacade {
    private Dictionary<String, role> roles;
    public RoleFacade() {
        roles = new Hashtable<String,role>();
        addRole("storekeeper");
        addRole("cashier");
        addRole("Transport worker");
        roles.put("Shift manager",new role("Shift manager"));
        roles.put("HR",new role("HR"));
    }
    public boolean addRole(String role) {
        if(roles.get(role) != null) {
            return false;
        }
        roles.put(role,new role(role));
        return true;
    }
    public role getRole(String role) {
        return roles.get(role);
    }




}
