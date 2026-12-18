package model.People;

import model.Enums.Gender;

public abstract class Staff extends Person{

    public Staff(String name, Gender gender, int age) {
        super(name, gender, age);
    }
}
