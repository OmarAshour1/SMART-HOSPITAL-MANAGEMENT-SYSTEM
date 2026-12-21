package model.People;

import model.Connections.ConnectAccountant;
import model.Connections.ConnectDoctor;
import model.Connections.ConnectPharmacist;
import model.Connections.ConnectReceptionist;
import model.Enums.Gender;
import model.Enums.Permissions;

import java.io.IOException;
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

    public ArrayList<Doctor> viewDoctors() throws IOException {

        ConnectDoctor proxy=new ConnectDoctor();

        return proxy.loadAll();
    }



    public ArrayList<Receptionist> viewReceptionist()throws IOException{

        ConnectReceptionist proxy=new ConnectReceptionist();

        return proxy.loadAll();

    }

    public ArrayList<Accountant> viewAccountant()throws IOException{

        ConnectAccountant proxy=new ConnectAccountant();

        return proxy.loadAll();

    }

    public ArrayList<Pharmacist> viewPharmacist()throws IOException{

        ConnectPharmacist proxy=new ConnectPharmacist();

        return proxy.loadAll();

    }


}
