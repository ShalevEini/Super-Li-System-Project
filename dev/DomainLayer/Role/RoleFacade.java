package DomainLayer.Role;

import DataAccessLayer.Role.RoleController;
import DataAccessLayer.Role.RoleDAO;

import java.util.*;

public class RoleFacade {
    private Dictionary<String, RoleBL> roles;
    private RoleController roleController;
    public RoleFacade() {
        roles = new Hashtable<String,RoleBL>();
        roleController=new RoleController();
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
    public List<RoleBL> getAllRoles() {
        List<RoleBL> roleList = new ArrayList<>();
        Enumeration<RoleBL> elements = roles.elements();
        while (elements.hasMoreElements()) {
            roleList.add(elements.nextElement());
        }
        return roleList;
    }
    public RoleBL DeleteRole(String role){
        if(roles.get(role)==null){
            throw new RuntimeException("the Role do not exit");
        }
        RoleBL roleBL=roles.get(role);
        roles.remove(role);
        roleController.deleteRoleByName(role);
        return  roleBL;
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
    public void removeRole(String role){
        roles.remove(role);
        roleController.deleteRoleByName(role);
    }
    public  void CreateRoles(){
        roles.put("Shift manager",new RoleBL("Shift manager"));
        roles.put("HR",new RoleBL("HR"));
        roles.put("storekeeper",new RoleBL("storekeeper"));
        roles.put("cashier",new RoleBL("cashier"));
        roles.put("Transport worker",new RoleBL("Transport worker"));
        roles.put("ShipmentManager",new RoleBL("ShipmentManager"));

    }
    public void LoadRoles() {
        try {
            List<RoleDAO> roleDAOS=roleController.getAllRoles();
            for(RoleDAO r:roleDAOS){

                roles.put(r.getName(),new RoleBL(r));
            }
        }catch (Exception e){
            throw  new RuntimeException(e.getMessage());
        }
    }
    public void DeleteAllTheDate(){
        roleController.deleteAllFromTable();
        roles=new Hashtable<>();

    }




}
