package PresentationLayer.WorkersModels;

import General.Role;

public class SystemManagerModel extends WorkerModel{
    public SystemManagerModel(int id, String name, String address, String phoneNumber) {
        super(id, name, address, phoneNumber, Role.SYSTEM_MANAGER);
    }

}
