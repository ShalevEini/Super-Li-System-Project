package DomainLayer;

import javax.management.relation.Role;
import java.util.*;

public class RoleFacade {
    private Dictionary<String, RoleBL> roles;
    public RoleFacade() {
        roles = new Hashtable<String,RoleBL>();
    }
    public RoleBL addRole(String role) {
        if(roles.get(role) != null) {
            throw new IllegalArgumentException("Role already exists");
        }

        roles.put(role,new RoleBL(role));
        return roles.get(role);
    }
    public RoleBL getRole(String role) {
        if(roles.get(role) == null) {
            throw new IllegalArgumentException("Role does not exist");
        }
        return roles.get(role);
    }
    public boolean isExistingRole(String role){
        return roles.get(role)!=null;
    }
    public List<String> getAllTheRoles(){
        List<String> result = new ArrayList<>();
        Enumeration<String> keys = roles.keys();
        while (keys.hasMoreElements()) {
            result.add(keys.nextElement());
        }
        return result;
    }
    public  void CreateRoles(){
        roles.put("Shift manager",new RoleBL("Shift manager"));
        roles.put("HR",new RoleBL("HR"));
        roles.put("storekeeper",new RoleBL("storekeeper"));
        roles.put("cashier",new RoleBL("cashier"));
        roles.put("Transport worker",new RoleBL("Transport worker"));
    }




}
