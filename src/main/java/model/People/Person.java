package model.People;

import model.Enums.Gender;

public class Person {

    private String Name;
    private int Age;
    private Gender gender;

    public Person(String name, Gender gender, int age) {
        Name = name;
        this.gender = gender;
        Age = age;
    }

    public void setName(String name) {
        Name = name;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public void setAge(int age) {
        Age = age;
    }

    public String getName() {
        return Name;
    }

    public int getAge() {
        return Age;
    }

    public Gender getGender() {
        return gender;
    }
}
