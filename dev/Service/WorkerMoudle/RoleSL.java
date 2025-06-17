package Service.WorkerMoudle;

import DomainLayer.Role.RoleBL;

public class RoleSL {
    private String roleName;
    public RoleSL(String roleName) {
        this.roleName = roleName;
    }
    public RoleSL(RoleBL r){
        this.roleName = r.getName();
    }
    public String getRole() {
        return roleName;
    }
    public void setRole(String roleName) {
        this.roleName = roleName;
    }
}
