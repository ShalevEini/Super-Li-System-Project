package DomainLayer.WorkersBL;

import General.Role;
import PresentationLayer.WorkersModels.SystemManagerModel;

public class SystemManagerBL extends WorkerBL {

    public SystemManagerBL(int id, String name, String address, String phoneNumber) {
        super(id, name, address, phoneNumber, Role.SYSTEM_MANAGER);
    }

    public SystemManagerBL(SystemManagerModel systemManager) {
        super(systemManager.getId(), systemManager.getName(), systemManager.getAddress(), systemManager.getPhoneNumber(), Role.SYSTEM_MANAGER);
    }
}
