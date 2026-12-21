package model.People;

import model.Connections.ConnectUsers;
import model.Core.Department;
import model.Core.Operation;
import model.Core.Medication;
import model.Enums.Gender;
import model.Enums.Permissions;
import model.Enums.Role;
import model.Exceptions.ValidationException;
import model.Login.Account;
import model.PatientsFlow.DoctorQueue;
import model.PatientsFlow.TimeSlot;

import java.io.IOException;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

public class Doctor extends Staff{

    private  static ArrayList<Permissions>permissions=new ArrayList<>(
            Arrays.asList(Permissions.Home,Permissions.Consultations,Permissions.PatientQueue)
    );
    private  int ID;
    private static int count;
    private ArrayList<TimeSlot> timeSlots;
    private DoctorQueue patients;
    private LocalTime start;
    private LocalTime end;
    private Patient current;
    private Boolean Active;

    public Doctor(String name, Gender gender, int age, double salary,
                   LocalTime start,LocalTime end,String UserName,String Password) throws IOException {
        super(name, gender, age, salary,UserName,Password);
        count++;
        this.ID =count;
        this.patients = new DoctorQueue();
        if(!Errors.isEmpty())
            throw new ValidationException(Errors);

        for(int i = 0; i<end.getHour()-start.getHour() ; ++i){
            this.timeSlots.add(new TimeSlot(false,start,start.plusHours(1)));
            start=start.plusHours(1);
        }

        Map<String , Account> accounts = new ConnectUsers().read();
        accounts.put(UserName , new Account(Role.Doctor , Integer.toString(ID)));
        new ConnectUsers().write(accounts);

        this.Active=true;
    }

    public static ArrayList<Permissions> getPermissions() {
        return permissions;
    }

    public LocalTime getEnd() {
        return end;
    }

    public LocalTime getStart() {
        return start;
    }

    public DoctorQueue getPatients() {
        return patients;
    }

    public void setPatients(DoctorQueue patients) {
        this.patients = patients;
    }

    public ArrayList<TimeSlot> getTimeSlots() {
        return timeSlots;
    }

    public static int getCount() {
        return count;
    }

    public int getID() {
        return ID;
    }

    public Boolean getStatus(){
        return this.Active;
    }

    public void changeActive(Boolean active){
        this.Active=active;
    }
    // we should sent the history object
    public Boolean completeVisit(Map<String, Double>measurements, String Diagnosis,
                                 String notes, ArrayList<Medication>prescriptions, ArrayList<Operation>operations){

        //patient.updateStatus() //  Aslam must contain the map of measurements and all this updated;

        //Pharamcy.updatestock(prescriptions) // yassin must loop to all the prescriptions and update it using update
        //stock method in the prescription class now the question we make the pharmacist as attribute or make it as static method but it bad

        return true;
    }

}
