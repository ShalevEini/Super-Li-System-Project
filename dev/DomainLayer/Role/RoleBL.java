package DomainLayer.Role;

import DTO.ItemDTO;
import DTO.RoleDTO;
import DomainLayer.RepositoryImp;

public class RoleBL {
    private  String name;
    private boolean isPersist=false;
    public RoleBL(String name) {
        this.name = name;
        try {
            RepositoryImp.getInstance().addRole(new RoleDTO(name));
            isPersist=true;
        }catch (Exception e) {
            throw  new RuntimeException(e.getMessage());
        }
    }
    public RoleBL(RoleDTO role) {
        this.name=role.role();
        this.isPersist=true;
    }

    public String getName() {
        return name;
    }
}
