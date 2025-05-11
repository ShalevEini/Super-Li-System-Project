package PresentationLayer;

import Service.RoleSL;

public class RoleModel {
    private String roleName;
    public RoleModel(String roleName) {
        this.roleName = roleName;
    }
    public RoleModel(RoleSL roleSL){
        this.roleName = roleSL.getRole();
    }
    public String getRoleName() {
        return roleName;
    }
    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }
    public String toString(){
        return roleName+" ";
    }
}
