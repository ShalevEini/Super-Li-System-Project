package DomainLayer;

import javax.management.relation.Role;
import java.util.Dictionary;
import java.util.Hashtable;

public class RoleFacade {
    private Dictionary<String, RoleBL> roles;
    public RoleFacade() {
        roles = new Hashtable<String,RoleBL>();
        addRole("storekeeper");
        addRole("cashier");
        addRole("Transport worker");
        roles.put("Shift manager",new RoleBL("Shift manager"));
        roles.put("HR",new RoleBL("HR"));
    }
    public RoleBL addRole(String role) {
        if(roles.get(role) != null) {
            throw new IllegalArgumentException("Role already exists");
        }

        roles.put(role,new RoleBL(role));
        return roles.get(role);
    }
    public RoleBL getRole(String role) {
        return roles.get(role);
    }
    public boolean isExistingRole(String role){
        return roles.get(role)!=null;
    }




}
