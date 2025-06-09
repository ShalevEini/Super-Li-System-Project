package DataAccessLayer.Branch;

import DTO.BranchDTO;

import java.util.List;

public interface JdbcBranch {
    public void addBranch(BranchDTO branch) throws Exception;
    public List<BranchDTO> getAllBranches();
    public void deleteAllFromTable();
}
