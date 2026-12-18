package model.People;

import model.Enums.Gender;
import model.Enums.Permissions;

public class Accountant extends Staff {

    public Accountant(String name, Gender gender, int age, double salary) {
        super(name, gender, age, salary);
        grantPermission(Permissions.CREATE_INVOICE);
        grantPermission(Permissions.RECORD_PAYMENT);
        grantPermission(Permissions.VIEW_BILLING);
        grantPermission(Permissions.VIEW_REPORTS);
    }
}