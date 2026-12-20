package model.People;

import model.Connections.ConnectDoctor;
import model.Enums.Gender;
import model.Enums.Permissions;

import java.util.ArrayList;
import java.util.Arrays;

public class Administrator extends Staff {

    private static  ArrayList<Permissions>permissions=new ArrayList<>(Arrays.asList(Permissions.Home,Permissions.Patient,Permissions.Appointments,
            Permissions.PatientQueue,Permissions.Billing,Permissions.Pharmacy,Permissions.Reports));
    private static ArrayList<Patient>patients;

    private static ArrayList<Staff>staff;

    private int ID;

    private static int cnt=0;

    public Administrator(String name, Gender gender, int age, double salary, String UserName,
                         String Password, int ID) {
        super(name, gender, age, salary, UserName, Password);
        this.ID = ID;
    }

    public ArrayList<Doctor> viewDoctors(){
        ConnectDoctor proxy=new ConnectDoctor()

    }

}
