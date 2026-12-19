package model.People;

import model.Enums.Gender;
import model.Enums.Permissions;

import java.util.ArrayList;

public abstract class Staff extends Person{

    private Boolean LogedIn;
    private double Salary;
    public Staff(String name, Gender gender, int age,double salary) {
        super(name, gender, age);
        this.LogedIn=false;
        if(Salary<=0)
            Errors.add("Salary");
        else
            this.Salary=salary;
    }

    public Boolean setSalary(double salary) {
        if(salary<=0)
            return false;
        Salary = salary;

        return true;
    }


    public void setLogedIn(Boolean logedIn) {
        LogedIn = logedIn;
    }
}
