package DomainLayer.Role;

import DataAccessLayer.Role.RoleDAO;

public class RoleBL {
    private  String name;
    private RoleDAO dao;
    public RoleBL(String name) {
        dao=new RoleDAO(name);
        this.name = name;
        try {
            dao.persist();

        }catch (Exception e) {
            throw  new RuntimeException(e.getMessage());
        }

    }
    public RoleBL(RoleDAO roleDAO){
        this.name=roleDAO.getName();
        dao=roleDAO;
        dao.persistAfterLoad();
    }
    public String getName() {
        return name;
    }
}
