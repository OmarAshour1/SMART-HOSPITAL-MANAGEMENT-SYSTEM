package model.Manager;

import model.Connections.*;
import model.Core.Prescription;
import model.Enums.OperationsNames;
import model.Enums.Role;
import model.Login.Account;
import model.Login.Login;
import model.PatientsFlow.Appointment;
import model.PatientsFlow.TimeSlot;
import model.People.*;

import java.io.IOException;
import java.lang.reflect.Array;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Map;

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

    //-----------------------------------------Receptionist responsibilities--------------------------------
    public void constructNewPatient(String name, String phone, String address,
                                    LocalDate dateOfBirth) throws IOException {
        if(!(user instanceof Receptionist)){
            throw new SecurityException("Only a Receptionist can add staff");
        }
        ((Receptionist) user).createNewPatient(name , phone , address , dateOfBirth);
    }

    public ArrayList<TimeSlot> getFreeTimeSlotsOfDoctor(LocalDate date , int id) throws IOException {
        if(!(user instanceof Receptionist)){
            throw new SecurityException("Only a Receptionist can add staff");
        }
        return ((Receptionist) user).getFreeTimeSlotsForDoctor(date , Integer.toString(id));
    }

    public Boolean makeANewAppointment(TimeSlot ts, OperationsNames opName, int patientID, Doctor d, LocalDate date) throws IOException {
        if(!(user instanceof Receptionist)){
            throw new SecurityException("Only a Receptionist can add staff");
        }
        return ((Receptionist) user).makeNewAppointment(ts , opName , patientID , d , date);
    }

    public void updateAnAppointment(LocalDate date , int patientId , LocalDate newDate , TimeSlot newTs) throws IOException {
        if(!(user instanceof Receptionist)){
            throw new SecurityException("Only a Receptionist can add staff");
        }
        ((Receptionist) user).editAppointment(date , patientId , newDate , newTs);
    }

    public void cancelAnAppointment(LocalDate date , int patientId) throws IOException {
        if(!(user instanceof Receptionist)){
            throw new SecurityException("Only a Receptionist can add staff");
        }
        ((Receptionist) user).unbookAppointment(date , patientId);
    }

    public void checkInPatient(int doctorId , int patientId) throws IOException {
        if(!(user instanceof Receptionist)){
            throw new SecurityException("Only a Receptionist can add staff");
        }
        ((Receptionist) user).checkIn(doctorId , patientId);
    }

    public Appointment callAPatient(int id) throws IOException {
        if(!(user instanceof Receptionist)){
            throw new SecurityException("Only a Receptionist can add staff");
        }
        return ((Receptionist) user).callPatient(id);
    }


    //-------------------------------------Doctor Responsibilities----------------------------------
    //make prescribtion
    //make history

    public Boolean completePatientVisit(PatientHistory ph , Prescription p) throws IOException {
        if(!(user instanceof Doctor)){
            throw new SecurityException("Only a Doctor can add staff");
        }
        return ((Doctor) user).completeVisit(ph , p);
    }

    //--------------------------------------Pharmacies Responsibilities--------------------------------

    public Map<String,Double> dispenseThePrescription(){
        if(!(user instanceof Pharmacist)){
            throw new SecurityException("Only a Pharmacist can add staff");
        }
        return ((Pharmacist) user).dispensePrescription();
    }


}
