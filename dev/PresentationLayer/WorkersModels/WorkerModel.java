package PresentationLayer.WorkersModels;

import General.Role;

public abstract class WorkerModel {
    private final int id;
    private final String name;
    private final String phoneNumber;
    private final String address;
    private final Role role;

    public WorkerModel(int id, String name, String phoneNumber, String address, Role role) {
        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.role = role;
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
}
