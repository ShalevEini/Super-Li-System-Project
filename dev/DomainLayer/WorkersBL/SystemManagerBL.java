package DomainLayer.WorkersBL;

import General.Role;

public class SystemManagerBL extends WorkerBL {

    public SystemManagerBL(int id, String name, String address, String phoneNumber) {
        super(id, name, address, phoneNumber, Role.SYSTEM_MANAGER);
    }

    public SystemManagerBL(SystemManagerBL systemManagerBL) {
        super(systemManagerBL.getId(), systemManagerBL.getName(), systemManagerBL.getAddress(), systemManagerBL.getPhoneNumber(), Role.SYSTEM_MANAGER);
    }
}
