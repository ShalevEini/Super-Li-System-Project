package DataAccessLayer.Role;

import DomainLayer.Role.RoleBL;

public class RoleDAO {
    private String name;
    private boolean isPersist=false;
    public static final String CN_ROLE_NAME = "name";
    public RoleController controller;
    public RoleDAO(String name){
        this.name=name;
        this.controller=new RoleController();
    }
    public RoleDAO(RoleBL roleBL){
        this.name=roleBL.getName();
    }
    public String getName(){
        return name;
    }
    public void persist() throws Exception {
        controller.addRole(this);
        isPersist=true;
    }
    public void persistAfterLoad(){
        isPersist=true;
    }
}
