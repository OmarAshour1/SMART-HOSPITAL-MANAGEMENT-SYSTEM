package model.People;

import model.Core.Department;
import model.Enums.Gender;
import model.Exceptions.ValidationException;

public class Pharmacist extends Staff{
    private int ID;
    private static int count;

    public Pharmacist(String name, Gender gender, int age, double salary,
                      String UserName, String Password) {
        super(name, gender, age, salary, UserName, Password);
        if(!Errors.isEmpty())
            throw new ValidationException(Errors);
        count++;
        this.ID = count;
    }
}
