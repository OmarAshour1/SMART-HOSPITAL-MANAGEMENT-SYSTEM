package Builders;

import Enums.Gender;

public class buildPerson {

    private String Name;
    private int Age;
    private Gender gender;

    public void setAge(int age) {
        Age = age;
    }

    public void setName(String name) {
        Name = name;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }
}
