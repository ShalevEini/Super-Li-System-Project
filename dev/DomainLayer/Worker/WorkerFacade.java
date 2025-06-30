package DomainLayer.Worker;

import DTO.LicenceWorkerDTO;
import DTO.WorkerDTO;
import DTO.WorkerRoleDTO;
import DataAccessLayer.WorkerDAOMoudle.WorkerDAL;
import DataAccessLayer.WorkerDAOMoudle.WorkerRoleDAO;
import DomainLayer.Branch.BranchBL;
import DomainLayer.Branch.BranchFacade;
import DomainLayer.RepositoryImp;
import DomainLayer.Role.RoleBL;
import DomainLayer.Role.RoleFacade;
import General.LicenseType;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.*;

public class WorkerFacade {
    private Map<String, Worker> workers ;
    private BranchFacade branchFacade;
    private RoleFacade roleFacade;

    public WorkerFacade(BranchFacade branchFacade, RoleFacade roleFacade) {
        workers  = new HashMap<>();
        this.branchFacade = branchFacade;
        this.roleFacade = roleFacade;
//        LoadDefult();
    }


    public Worker getWorker(String id) {
        if(workers.get(id) == null)
            throw new RuntimeException("non-existing worker: "+id);
        return workers.get(id);
    }
    public Boolean isWorkerFired(String id) {
        if(workers.get(id) == null){
            return true;
        }
        return workers.get(id).isFire();
    }
//    public boolean isDriver(String id){
//        Worker w=workers.get(id);
//        return w.isDriver();
//    }


    public Worker addWorker(String id,String name,String branch,String bank_Name,String bank_Branch,
                            String bank_Number,double salary,String terms_of_employment,List<String> roles,String password){
        Worker HR=identifyLogin();
        if(!identifyHR(HR)){
            throw new RuntimeException("You can not fire");
        }

        if(workers.get(id)!=null &&  !workers.get(id).isFire()){
            throw new RuntimeException("Worker already exists");
        }

        if(branchFacade.getBranch(branch)==null){
            throw new RuntimeException("Branch not found");
        }
        if(roles.size()==0){
            throw new RuntimeException("Roles list is empty");
        }
        if(password.length()==0){
            throw new RuntimeException("Password is empty");
        }

        BranchBL b = branchFacade.getBranch(branch);
        LocalDateTime now = LocalDateTime.now();
        List<RoleBL> WorkerRoles=new ArrayList<>();
        for(String role : roles){
            RoleBL r = roleFacade.getRole(role);
            if(r==null){
                throw new RuntimeException("Role not found");
            }
            WorkerRoles.add(r);
        }
        if(workers.get(id)!=null &&  workers.get(id).isFire()){//ask roei
            Worker w = workers.get(id);
            w.setName(name);
            w.setBranch(b);
            w.setSalary(salary);
            w.setPassword(password);
            w.setBankBranch(bank_Branch);
            w.setBankNumber(bank_Number);
            w.setBankName(bank_Name);
            w.setRoles(WorkerRoles);
            w.SetAuthority(WorkerRoles);
            w.setTermsOfEmployment(terms_of_employment);
            w.setDealStartDate(new Date());
            w.setFire(false);
            return w;
        }else {
            Worker worker=new Worker(id,name,b,bank_Name,bank_Branch,bank_Number,salary,terms_of_employment, new Date(),WorkerRoles,password);
            workers.put(id,worker);
            return  worker;
        }
    }
    public Worker removeWorker(String id){

        Worker w = workers.get(id);
        if(w==null){
            throw new RuntimeException("Worker not found");
        }
        Worker HR=identifyLogin();
        if(identifyHR(w)){
            throw new RuntimeException("You cannot fire an HR worker");

        }
        if(!identifyHR(HR)){
            throw new RuntimeException("You cannot fire an HR worker");
        }
        if(isWorkerFired(id)){
            throw new RuntimeException("Worker already fired");
        }

        w.setFire(true);
        try {
            RepositoryImp.getInstance().deleteLicensesByWorkerId(w.getId());
            List<RoleBL> roles=new ArrayList<>();
            w.setRoles(roles);
        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
        return w;

    }
    public boolean oneOfTheBranches(List<String> branches,String id){
        Worker w= workers.get(id);
        for(String b:branches){
            if (b.equals(w.getBranch().getName())){
                return true;
            }
        }
        return false;
    }
    public List<Worker> seeWorkersDetails(){
        Worker w=null;
        for(Map.Entry<String,Worker> entry:workers.entrySet()){
            if(entry.getValue().isLoggedIn()){
                w=entry.getValue();
                break;
            }
        }
        if(w==null){
            throw new RuntimeException("Worker not found");
        }
        if(w.getAuthority().equals(Authority.Worker)){
            throw new RuntimeException("you do not have authority");
        }
        System.out.println(workers.size());

        if(w.getAuthority().equals(Authority.ShiftManager)||w.getAuthority().equals(Authority.DriverAndShiftManager)){
            List<Worker> WorkersDetails=new ArrayList<>();
            BranchBL b=w.getBranch();
            for(Map.Entry<String,Worker> entry:workers.entrySet()){
//                System.out.println(entry.getValue().getId());
                if(entry.getValue().getBranch().equals(b)&& !entry.getValue().isFire()){
//                    System.out.println(entry.getValue().getId());
//                    System.out.println(entry.getValue().getBranch().getName());

                    WorkersDetails.add(entry.getValue());
                }
            }

            return WorkersDetails;
        }
        if(w.getAuthority().equals(Authority.HR)){
            List<Worker> WorkersDetails=new ArrayList<>();
            for(Map.Entry<String,Worker> entry:workers.entrySet()){
                if(!entry.getValue().isFire()){
//                    System.out.println(entry.getValue().getId());
                    WorkersDetails.add(entry.getValue());
                }
            }
            return WorkersDetails;
        }
        return new ArrayList<>();


    }
    public Authority login(String id,String password){
        Worker w = workers.get(id);
        if(w==null){
            throw new RuntimeException("Worker not found");
        }
        for(Map.Entry<String,Worker> entry:workers.entrySet()){
            if(entry.getValue().isLoggedIn()&& entry.getValue().getId().equals(id)){
                throw new RuntimeException("you are already a logged in");
            } else if (entry.getValue().isLoggedIn()) {
                throw new RuntimeException("Another user is already logged in");
            }
        }
        if(!w.getPassword().equals(password)){
            throw new RuntimeException("somebody doesn't match password");
        }
        if(w.isFire()){
            throw new RuntimeException("you are fired");
        }
        w.setLoggedIn(true);
        return w.getAuthority();

    }
    public Worker logout(String id){
        Worker w = workers.get(id);
        if(w==null){
            throw new RuntimeException("Worker not found");
        }
        if(!w.isLoggedIn()){
            throw  new RuntimeException("Worker is not logged in");
        }
        w.setLoggedIn(false);
        return w;

    }
    public void logout(){
        for(Map.Entry<String,Worker> entry:workers.entrySet()){
             if (entry.getValue().isLoggedIn()) {
                 entry.getValue().setLoggedIn(false);
             }
        }

    }
    public int howMuchFromThisRole(String role){
        int i=0;
        for(Map.Entry<String,Worker> entry:workers.entrySet()){
            for(RoleBL r: entry.getValue().getRoles()){
                if(r.getName().equals(role)){
                    i++;
                }
            }
        }
        return i;
    }
    public Worker addWorkerRole(String role, String workerID) {
        if(roleFacade.getRole(role)==null){
            throw new RuntimeException("Role not found");
        }
        Worker w = workers.get(workerID);
        if(w==null){
            throw new RuntimeException("Worker not found");
        }
        for(RoleBL r:w.getRoles()){
            if(r.getName().equals(role)){
                throw new RuntimeException("Worker already has this role");
            }
        }

        if(role.equals("HR")){
            if(!w.getAuthority().equals(Authority.ShipmentManager)){
                w.setAuthority(Authority.HR);
            }
        }
        if(role.equals("ShipmentManager")){
            if(!w.getAuthority().equals(Authority.HR)){
                w.setAuthority(Authority.ShipmentManager);
            }
        }

        if(role.equals("Shift manager")){
            if(!w.getAuthority().equals(Authority.HR)&& !w.getAuthority().equals(Authority.ShipmentManager)){
                if(w.getAuthority().equals(Authority.Driver)|| (w.getAuthority().equals(Authority.DriverAndShiftManager))){
                    w.setAuthority(Authority.DriverAndShiftManager);
                }
                else{
                    w.setAuthority(Authority.ShiftManager);
                }
            }
        }
        if(role.equals("Transport worker")){
            if(!w.getAuthority().equals(Authority.HR)&& !w.getAuthority().equals(Authority.ShipmentManager)){
                if(w.getAuthority().equals(Authority.ShiftManager)|| (w.getAuthority().equals(Authority.DriverAndShiftManager))){
                    w.setAuthority(Authority.DriverAndShiftManager);
                }
                else{
                    w.setAuthority(Authority.Driver);
                }
            }
        }

        RoleBL r=roleFacade.getRole(role);
        if(r==null){
            throw new RuntimeException("the role do not exist ");
        }

        w.addRole(r);
        return w;
    }
    public boolean isLoggedIn(String id){
        Worker curr = getWorker(id);
        Worker worker=identifyLogin();
        if(worker.getId().equals("1")){
            return true;
        }
        return curr.isLoggedIn();
    }
    public BranchBL getBranch(String id){
        Worker curr = getWorker(id);
        return curr.getBranch();
    }
    public BranchFacade getBranchFacade(){
        return branchFacade;
    }
    public RoleFacade getRoleFacade(){
        return roleFacade;
    }
    public List<String> getTheWorkerRoles(String id){
        if(workers.get(id)==null){
            throw new RuntimeException("the worker is not exist");
        }
        Worker w=workers.get(id);
        List<RoleBL> roleBLS=w.getRoles();
        List<String> roles=new ArrayList<>();
        for (RoleBL role:roleBLS){
            roles.add(role.getName());
        }
        return  roles;
    }
    public boolean identifyHR(Worker w){
        if(!w.getAuthority().equals(Authority.HR)){
            return false;
        }
        return w.getAuthority().equals(Authority.HR);
    }
    public Worker identifyLogin(){
        boolean isFound=false;
        Worker w=null;
        for(Map.Entry<String,Worker> entry:workers.entrySet()){
            if(entry.getValue().isLoggedIn()){
                w=entry.getValue();
                isFound=true;
                break;
            }
        }
        if(!isFound){
            throw new RuntimeException("you are not login");
        }
        return  w;
    }

    public void addLicence(List<LicenseType> list,String workerId){
        Worker w= workers.get(workerId);
        w.setLicenseTypes(list);

    }
    public boolean getLicence(String id,LicenseType type){
        Worker w=workers.get(id);
        return w.getLicenseTypes().contains(type);
    }
    public boolean isDriver(String id){
        Worker w=workers.get(id);
        return  w.isDriver();
    }

    public void CreateExapmle() {
        createShiftManagerInSuper1();
        createShiftManagerAndStorekeeperInSuper1();
        createTransportWorkerWithLicensesInSuper1();
        createStorekeeperInSuper2();
        createShiftManagerInSuper2();
        createTransportWorkerInSuper1();
        createTransportWorkerWithLicenseAInSuper2();
        createTransportWorkerWithLicenseAInSuper1();
        createTransportWorkerWithLicenseDInSuper1();
    }

    public void CreateBranch(){
        branchFacade.CreateBranch();
    }
    public void CreateRole(){
        roleFacade.CreateRoles();
    }
    public void LoadDefultData(){
        CreateRole();
        CreateBranch();
        List<RoleBL> roles=new LinkedList<>();
        RoleBL role= roleFacade.getRole("HR");
        roles.add(role);
        BranchBL b=branchFacade.getBranch("super1");
        Worker w=new Worker("1","HR",b,"treasure solider","Gedera","1",
                1000,"Full job",CreateDate(),roles,"1");
        workers.put("1",w);
        List<RoleBL> roles1=new LinkedList<>();
        RoleBL role1= roleFacade.getRole("ShipmentManager");
         roles1.add(role1);

        Worker w1=new Worker("0","ShipmentManager",b,"treasure solider","Gedera","1",
                1000,"Full job",CreateDate(),roles1,"0");
        w1.setRoles(roles1);
        w.setRoles(roles);

        workers.put("0",w1);

    }

    public void createShiftManagerInSuper1() {
        List<RoleBL> roles = new ArrayList<>(List.of(roleFacade.getRole("Shift manager")));
        BranchBL branch = branchFacade.getBranch("super1");
        Worker w = new Worker("2", "2", branch, "treasure solider", "Gedera", "1",
                10000, "Full job", CreateDate(), roles, "2");
        w.setRoles(roles);

        workers.put("2", w);
    }

    public void createShiftManagerAndStorekeeperInSuper1() {
        List<RoleBL> roles = new ArrayList<>(List.of(
                roleFacade.getRole("Shift manager"),
                roleFacade.getRole("storekeeper")
        ));
        BranchBL branch = branchFacade.getBranch("super1");
        Worker w = new Worker("3", "3", branch, "treasure solider", "Gedera", "1",
                10000, "Full job", CreateDate(), roles, "3");
        w.setRoles(roles);

        workers.put("3", w);
    }

    public void createTransportWorkerWithLicensesInSuper1() {
        List<RoleBL> roles = new ArrayList<>(List.of(
                roleFacade.getRole("storekeeper"),
                roleFacade.getRole("Transport worker")
        ));
        BranchBL branch = branchFacade.getBranch("super1");
        Worker w = new Worker("4", "4", branch, "treasure solider", "Gedera", "1",
                10000, "Full job", CreateDate(), roles, "4");

        List<LicenseType> licenseTypes = List.of(LicenseType.C, LicenseType.D);
        w.setLicenseTypes(licenseTypes);
        w.setRoles(roles);

        workers.put("4", w);
    }

    public void createStorekeeperInSuper2() {
        List<RoleBL> roles = new ArrayList<>(List.of(roleFacade.getRole("storekeeper")));
        BranchBL branch = branchFacade.getBranch("super2");
        Worker w = new Worker("5", "5", branch, "treasure solider", "Gedera", "1",
                10000, "Full job", CreateDate(), roles, "5");
        w.setRoles(roles);

        workers.put("5", w);
    }

    public void createShiftManagerInSuper2() {
        List<RoleBL> roles = new ArrayList<>(List.of(roleFacade.getRole("Shift manager")));
        BranchBL branch = branchFacade.getBranch("super2");
        Worker w = new Worker("6", "6", branch, "treasure solider", "Gedera", "1",
                9500, "Part-Time", CreateDate(), roles, "6");
        w.setRoles(roles);

        workers.put("6", w);
    }

    public void createTransportWorkerInSuper1() {
        List<RoleBL> roles = new ArrayList<>(List.of(roleFacade.getRole("Transport worker")));
        BranchBL branch = branchFacade.getBranch("super1");
        Worker w = new Worker("8", "8", branch, "treasure solider", "Gedera", "1",
                7200, "Full-Time", CreateDate(), roles, "8");
        w.setRoles(roles);

        List<LicenseType> licenseTypes1 = new ArrayList<>();
        licenseTypes1.add(LicenseType.A);
        licenseTypes1.add(LicenseType.B);
        licenseTypes1.add(LicenseType.C);
        licenseTypes1.add(LicenseType.D);

        w.setLicenseTypes(licenseTypes1);
        workers.put("8", w);
    }

    public void createTransportWorkerWithLicenseAInSuper2() {
        List<RoleBL> roles = new ArrayList<>(List.of(roleFacade.getRole("Transport worker")));
        BranchBL branch = branchFacade.getBranch("super2");
        Worker w = new Worker("7", "7", branch, "treasure solider", "Gedera", "1",
                6000, "Full job", CreateDate(), roles, "7");
        w.setRoles(roles);

        List<LicenseType> licenseTypes1 = new ArrayList<>();
        licenseTypes1.add(LicenseType.A);
        w.setLicenseTypes(licenseTypes1);
        workers.put("7", w);
    }
    public void createTransportWorkerWithLicenseAInSuper1() {
        List<RoleBL> roles = new ArrayList<>(List.of(roleFacade.getRole("Transport worker")));
        BranchBL branch = branchFacade.getBranch("super1");
        Worker w = new Worker("9", "9", branch, "treasure solider", "Gedera", "1",
                6000, "Full job", CreateDate(), roles, "9");
        w.setRoles(roles);

        List<LicenseType> licenseTypes1 = new ArrayList<>();
        licenseTypes1.add(LicenseType.A);
        w.setLicenseTypes(licenseTypes1);
        workers.put("9", w);
    }
    public void createTransportWorkerWithLicenseDInSuper1() {
        List<RoleBL> roles = new ArrayList<>(List.of(roleFacade.getRole("Transport worker")));
        BranchBL branch = branchFacade.getBranch("super1");
        Worker w = new Worker("10", "10", branch, "treasure solider", "Gedera", "1",
                6000, "Full job", CreateDate(), roles, "10");
        w.setRoles(roles);
        List<LicenseType> licenseTypes1 = new ArrayList<>();
        licenseTypes1.add(LicenseType.D);
        w.setLicenseTypes(licenseTypes1);
        workers.put("10", w);
    }




    public Date CreateDate(){
        Date date = null;
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
            date = sdf.parse("18/05/2005 12:00");
        }catch (Exception e){

        }
        return date;

    }
    public List<Worker> getAllWorkers() {
        return new ArrayList<>(workers.values());
    }
    public List<Worker> getAllWorkersInTheBranch(String branch) {
        List<Worker> workerList=new ArrayList<>();
        for(Map.Entry<String,Worker> entry:workers.entrySet()){
            boolean isGood=entry.getValue().isBranch(branch);
            if(isGood){
                workerList.add(entry.getValue());
            }
        }
        return workerList;
    }
    public void LoadDataRole(){
        roleFacade.LoadRoles();
    }
    public void LoadDataBranch(){
        branchFacade.LoadDataBranch();
    }
    public void LoadData(){
        LoadDataBranch();
        LoadDataRole();
        LoadDataWorker();
    }
    public void DeleteAllTheData(){
        RepositoryImp.getInstance().deleteAllFromTable(WorkerDAL.TABLE_NAME_ROLEWORKER);
        RepositoryImp.getInstance().deleteAllFromTable(WorkerDAL.TABLE_NAME);
        branchFacade.DeleteAllTheDate();
        roleFacade.DeleteAllTheDate();
        try {
            RepositoryImp.getInstance().deleteAllLicensesWorker();

        }catch (Exception e){

        }
        workers=new Hashtable<>();

    }
    public void LoadDataWorker(){
        try {
            List<WorkerDTO> workerS= RepositoryImp.getInstance().getAllWorkers();
            for (WorkerDTO w:workerS){
                if(w.id().equals("0")|| w.id().equals("1")){
                    continue;
                }
                List<WorkerRoleDTO> workerRoles=RepositoryImp.getInstance().getAllTheWorkerRoles(w.id());
                List<RoleBL> list=new ArrayList<>();
                for(WorkerRoleDTO workerRole:workerRoles){
                    RoleBL roleBL=roleFacade.getRole(workerRole.Role());
                    list.add(roleBL);
                }

                List<LicenceWorkerDTO> licenseDAOS=RepositoryImp.getInstance().getLicensesByWorkerId(w.id());

                List<LicenseType> licenseTypes=new ArrayList<>();
                for(LicenceWorkerDTO licenceWorker:licenseDAOS){
                    licenseTypes.add(licenceWorker.licenseType());
                }

                BranchBL b=branchFacade.getBranch(w.BranchName());
                Worker worker=new Worker(w,b);
//                System.out.println(worker.getId()+","+worker.isFire());
                worker.setRoles1(list);
                worker.SetAuthority(list);
                worker.addLicense(licenseTypes);
                workers.put(w.id(),worker);
            }
        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
    }
    public List<Worker> getAllTheDriver(){
        List<Worker> workerList=new ArrayList<>();
        for(Map.Entry<String,Worker> entry:workers.entrySet()){
            boolean isGood=entry.getValue().isDriver();
            if(isGood){
                workerList.add(entry.getValue());
            }
        }
        return workerList;
    }

    public void LogOut()
    {
        for(Map.Entry<String,Worker> entry:workers.entrySet()){
            Worker w=entry.getValue();
            if(w.isLoggedIn()){
                w.setLoggedIn(false);
            }
        }
    }
    public void LoadDefult(){
        roleFacade.LoadRoles();
        branchFacade.LoadDataBranch();

        WorkerDTO workerShipmentManager=RepositoryImp.getInstance().getWorkerById("0");
        WorkerDTO workerHR=RepositoryImp.getInstance().getWorkerById("1");

        List<WorkerRoleDTO> workerRoleShipmentManager=RepositoryImp.getInstance().getAllTheWorkerRoles("0");
        List<WorkerRoleDTO> workerRoleHR=RepositoryImp.getInstance().getAllTheWorkerRoles("1");

        List<RoleBL> listHR=new ArrayList<>();
        for(WorkerRoleDTO workerRole:workerRoleHR){
            RoleBL roleBL=roleFacade.getRole(workerRole.Role());
            listHR.add(roleBL);
        }
        BranchBL branchBLHR=branchFacade.getBranch(workerHR.BranchName());

        List<RoleBL> listShipmentManager=new ArrayList<>();
        for(WorkerRoleDTO workerRole:workerRoleShipmentManager){
            RoleBL roleBL=roleFacade.getRole(workerRole.Role());
            listShipmentManager.add(roleBL);
        }
        BranchBL branchBLShipmentManager=branchFacade.getBranch(workerShipmentManager.BranchName());

        Worker HR=new Worker(workerHR,branchBLHR);
        HR.setRoles1(listHR);
        HR.setAuthority(Authority.HR);

        Worker ShipmentManager=new Worker(workerShipmentManager,branchBLShipmentManager);
        ShipmentManager.setRoles1(listShipmentManager);
        ShipmentManager.setAuthority(Authority.ShipmentManager);

        workers.put("0",ShipmentManager);
        workers.put("1",HR);
    }




}
