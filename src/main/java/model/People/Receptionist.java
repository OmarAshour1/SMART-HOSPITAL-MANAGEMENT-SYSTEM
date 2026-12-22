package model.People;


import model.Connections.ConnectDoctor;
import model.Connections.ConnectPatient;
import model.Connections.ConnectUsers;
import model.Core.Operation;
import model.Enums.Gender;
import model.Enums.OperationsNames;
import model.Enums.Permissions;
import model.Enums.Role;
import model.Exceptions.ValidationException;
import model.Login.Account;
import model.PatientsFlow.Appointment;
import model.PatientsFlow.AppointmentManager;
import model.PatientsFlow.DoctorQueue;
import model.PatientsFlow.TimeSlot;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import com.fasterxml.jackson.annotation.JsonIgnore;
public class Receptionist extends Staff{

    private int ID;
    private static int cnt = 0;
    @JsonIgnore
    private AppointmentManager appointmentManager;

    private  static ArrayList<Permissions>permissions=new ArrayList<>(
            Arrays.asList(Permissions.Home,Permissions.PatientQueue,Permissions.Patient,Permissions.Appointments)
    );

    public static ArrayList<Permissions> getPermissions() {
        return permissions;
    }

    public Receptionist(String name, Gender gender, int age, double salary, String UserName, String Password) throws IOException {
        super(name, gender, age, salary,UserName,Password);
        ID = ++cnt;
        if(!Errors.isEmpty())
            throw new ValidationException(Errors);
        appointmentManager = new AppointmentManager();
        Map<String , Account> accounts = new ConnectUsers().read();
        accounts.put(UserName , new Account(Role.Receptionist , Integer.toString(ID)));
        new ConnectUsers().write(accounts);
    }

    private Patient getPatientFromDatabase(int patientID) throws IOException {
        return new ConnectPatient(Integer.toString(patientID)).read();
    }

    private void setPatientToDatabase(Patient p) throws IOException{
        new ConnectPatient(Integer.toString(p.getPatientID())).write(p);
    }

    public int getID() {
        return ID;
    }
    @JsonIgnore
    public AppointmentManager getAppointmentManager() {
        return appointmentManager;
    }

    public void createNewPatient(String name, String phone, String address,
                                 LocalDate dateOfBirth) throws IOException { // Patient class is not done yet , just simulating
        Patient p = new Patient(name , phone , address , dateOfBirth); // set values before building
        setPatientToDatabase(p);
    }

    public ArrayList<TimeSlot> getFreeTimeSlotsForDoctor(LocalDate date , String ID) throws IOException {
        return appointmentManager.getFreeDoctorSlot(date , ID);
    }

    public Boolean makeNewAppointment(TimeSlot ts, OperationsNames opName, int patientID, Doctor d, LocalDate date) throws IOException {
        Operation o = new Operation(opName);
        Patient p = getPatientFromDatabase(patientID);//patients in GUI are selected from a dropbox menu , so no need to validate
        p.addOperation(o);
        if(appointmentManager.makeAppointment(ts , o , p , d , date)){
            setPatientToDatabase(p);
            return true;
        }
        return false;
    }

    public void editAppointment(LocalDate date , int patientId , LocalDate newDate , TimeSlot newTs) throws IOException {
        Appointment app = appointmentManager.searchApp(date,patientId);
        if(app == null) throw new IllegalArgumentException("Appointment doesn't exist!");
        appointmentManager.updateAppointment(app , newDate , newTs);
    }

    public void unbookAppointment(LocalDate date , int patientId) throws IOException {
        Appointment app = appointmentManager.searchApp(date,patientId);
        if(app == null) throw new IllegalArgumentException("Appointment doesn't exist!");
        appointmentManager.closeAppointment(app);
    }

    public Boolean checkIn (int doctorId , int patientId) throws IOException {
        Doctor d = new ConnectDoctor(Integer.toString(doctorId)).read();
        DoctorQueue dq = d.getPatients();
        Map<String , Appointment> apps = appointmentManager.getDayAppointments(LocalDate.now());
        for(Appointment a : apps.values()){
            if(a.getId() == patientId){
                dq.push(a);
                new ConnectDoctor(Integer.toString(doctorId)).write(d);
                return true;
            }
        }
        return false;
    }

    public Appointment callPatient(int doctorId) throws IOException {
        Doctor d = new ConnectDoctor(Integer.toString(doctorId)).read();
        DoctorQueue dq = d.getPatients();
        Appointment app = dq.pop();
        new ConnectDoctor(Integer.toString(doctorId)).write(d);
        if(app != null)return app;
        return null;
    }


}
