package model.People;

import model.Connections.ConnectAccountant;
import model.Connections.ConnectDoctor;
import model.Connections.ConnectReceptionist;
import model.Connections.ConnectUsers;
import model.Enums.Gender;
import model.Enums.Permissions;
import model.Enums.Role;
import model.Login.Account;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

public class Administrator extends Staff {

    private static  ArrayList<Permissions>permissions=new ArrayList<>(Arrays.asList(Permissions.Home,Permissions.Patient,Permissions.Appointments,
            Permissions.PatientQueue,Permissions.Billing,Permissions.Pharmacy,Permissions.Reports));
    private static ArrayList<Patient>patients;

    private static ArrayList<Staff>staff;

    private int ID;

    private static int cnt=0;

    public Administrator(String name, Gender gender, int age, double salary, String UserName,
                         String Password, int ID) throws IOException {
        super(name, gender, age, salary, UserName, Password);
        this.ID = ID;

        Map<String , Account> accounts = new ConnectUsers().read();
        accounts.put(UserName , new Account(Role.Administrator , Integer.toString(ID)));
        new ConnectUsers().write(accounts);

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

    public ArrayList<Accountant> viewAccountant()throws IOException{

        ConnectAccountant proxy=new ConnectAccountant();

        return proxy.loadAll();

    }

}
