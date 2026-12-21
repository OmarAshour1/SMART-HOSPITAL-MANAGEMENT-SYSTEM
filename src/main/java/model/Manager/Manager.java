package model.Manager;

import model.Connections.*;
import model.Enums.Role;
import model.Login.Account;
import model.Login.Login;
import model.People.*;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;

public class Manager {
    private ArrayList<Accountant> accountants;
    private ArrayList<Administrator> administrators;
    private ArrayList<Doctor> doctors;
    private ArrayList<Receptionist> receptionists;
    private ArrayList<Pharmacist> pharmacists;
    private Staff user;
    private Boolean loggedIn;

    public Manager() throws IOException {
        accountants = new ConnectAccountant().loadAll();
        administrators = new ConnectAdministrator().loadAll();
        doctors = new ConnectDoctor().loadAll();
        receptionists = new ConnectReceptionist().loadAll();
        pharmacists = new ConnectPharmacist().loadAll();
        loggedIn = false;
    }

    public void login(String username , String password , Role role) throws IOException {
        if(!loggedIn){
            user = new Login().login(username , password , role);
            loggedIn = true;
        }
    }

    public void logout(){
        loggedIn = false;
        user = null;
    }

    public void constructNewPatient(){

    }



}
