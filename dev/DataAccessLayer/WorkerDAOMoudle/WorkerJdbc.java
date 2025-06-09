package DataAccessLayer.WorkerDAOMoudle;

import DTO.WorkerDTO;
import DTO.WorkerRoleDTO;

import java.util.List;

public interface WorkerJdbc {
    public void addWorker(WorkerDTO dto) throws Exception;
    public void addWorkerRole(String workerId, String role) throws Exception;
    public List<WorkerDTO> getAllWorkers();
    public List<WorkerRoleDTO> getAllTheWorkerRoles(String id);
    public void updateWorkerDetail(String whichfield, String id, String newValue);
    public void deleteWorkerRole(String id);
    public void deleteAllFromTable(String name);
    public void deleteWorkerById(String workerId);
    public WorkerDTO getWorkerById(String id);
}
