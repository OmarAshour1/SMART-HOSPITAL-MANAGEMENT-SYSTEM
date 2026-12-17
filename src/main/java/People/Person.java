package People;

import Enums.Gender;
import Enums.Permissions;

import java.util.ArrayList;

public class Person {

    private String Name;
    private int Age;
    private Gender gender;

    public Person(String name, Gender gender, int age) {
        Name = name;
        this.gender = gender;
        Age = age;
    }
}
