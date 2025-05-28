package DataAccessLayer.WorkerDAOMoudle;

public class WorkerRoleDAO {
    private String WorkerId;
    private String Role;
    public static final String CN_ROLE_NAME = "RoleName";
    public static final String CN_WORKER_ID = "WorkerID";

    public WorkerRoleDAO(String workerId,String Role){
        this.WorkerId=workerId;
        this.Role=Role;
    }
    public String getRole(){
        return Role;
    }
    public String getWorkerId(){
        return WorkerId;
    }
}
