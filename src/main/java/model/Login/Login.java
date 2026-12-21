package model.Login;

import model.Connections.ConnectDoctor;
import model.Enums.Role;
import model.People.Staff;

import java.io.IOException;


public class Login {
    private Staff loadStaff(Role role, String id) throws IOException {
        switch (role) {
            case Doctor:
                return new ConnectDoctor(id).read();
            case Role.Receptionist:
                return new ConnectReceptionist(id).read();
            case Administrator:
                return new ConnectAdministrator(id).read();
            case Accountant:
                return new ConnectAccountant(id).read();
            default:
                throw new IllegalStateException("No login for role: " + role);
        }
    }
}