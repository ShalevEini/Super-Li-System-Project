package DomainLayer.WorkersBL;

import General.Role;
import PresentationLayer.WorkersModels.WorkerModel;

public abstract class WorkerBL {
    private final int id;
    private String name;
    private String phoneNumber;
    private String address;
    private Role role;

    public WorkerBL(int id, String name, String phoneNumber, String address, Role role) {
        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.role = role;
    }

    public WorkerBL(WorkerModel worker) {
        this.id = worker.getId();
        this.name = worker.getName();
        this.phoneNumber = worker.getPhoneNumber();
        this.address = worker.getAddress();
        this.role = worker.getRole();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public Role getRole() {
        return role;
    }

    public void update(WorkerModel worker) {
        this.name = worker.getName();
        this.phoneNumber = worker.getPhoneNumber();
        this.address = worker.getAddress();
    }
}
