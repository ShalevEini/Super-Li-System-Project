package DataAccessLayer.Shift;

import DTO.ShiftDTO;
import DTO.ShiftRoleDTO;
import DTO.ShiftWorkerDTO;
import DTO.potentialWorkersDTO;

import java.util.List;

public interface JdbcShift {
    public void AddPotentialWorkers(String workerId, ShiftDTO dto) throws Exception;
    public void AddWorkerToShift(String workerId, ShiftDTO dto,String Role) throws Exception;
    public void AddRoleToShift(ShiftDTO dto, String role,int howMuch) throws Exception;
    public void AddShift(ShiftDTO dto) throws Exception;
    public void deleteWorkerFromShift(ShiftDTO dto,String workerId) throws Exception;
    public List<ShiftDTO> getAllShifts();
    public List<ShiftWorkerDTO> getAllWorkerShifts();
    public List<potentialWorkersDTO> getAllPotentialWorkers();
    public List<ShiftRoleDTO> getAllRoleShifts();
    public  void deleteAllFromTable(String name);
    public void deleteShiftFromTable(String tableName, ShiftDTO dto) throws Exception;
}
