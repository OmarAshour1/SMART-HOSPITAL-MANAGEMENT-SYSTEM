package model.People;

import model.Enums.Gender;
import model.Enums.Permissions;
import model.Exceptions.ValidationException;

import java.util.List;

public class Accountant extends Staff {

    private static List<Permissions> PERMISSIONS = List.of(
            Permissions.Home,
            Permissions.Billing,
            Permissions.Reports
    );

    public Accountant(String name, Gender gender, int age, double salary,String UserName,String Password) {
        super(name, gender, age, salary,UserName,Password);
        if (Errors != null && !Errors.isEmpty()) {
            throw new ValidationException(Errors);
        }
    }

    public static List<Permissions> getPermissions() {
        return PERMISSIONS;
    }

    public boolean hasPermission(Permissions p) {
        return p != null && PERMISSIONS.contains(p);
    }
}