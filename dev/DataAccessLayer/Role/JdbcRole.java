package DataAccessLayer.Role;

import DTO.RoleDTO;

import java.util.List;

public interface JdbcRole {
    public void addRole(RoleDTO role)throws Exception;
    public List<RoleDTO> getAllRoles() throws Exception;
    public void deleteAllFromTable();
}
