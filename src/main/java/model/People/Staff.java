package model.People;

import model.Enums.Gender;
import model.Enums.Permissions;

import java.util.ArrayList;

public abstract class Staff extends Person{

    private ArrayList<Permissions>permissions;
    private Boolean LogedIn;
    private double Salary;
    public Staff(String name, Gender gender, int age,double salary) {
        super(name, gender, age);
        this.LogedIn=false;
        this.Salary=salary;
    }

}
