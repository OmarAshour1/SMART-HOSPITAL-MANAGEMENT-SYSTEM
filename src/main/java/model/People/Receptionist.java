package model.People;

import model.Builders.PatientBuilder;
import model.Connections.ConnectPatient;
import model.Core.Operation;
import model.Enums.Gender;
import model.Enums.OperationsNames;
import model.PatientsFlow.Appointment;
import model.PatientsFlow.AppointmentManager;
import model.PatientsFlow.TimeSlot;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class Receptionist extends Staff{

    private AppointmentManager appointmentManager;

    public Receptionist(String name, Gender gender, int age, double salary) {
        super(name, gender, age, salary);
        appointmentManager = new AppointmentManager();
    }

    private Patient getPatientFromDatabase(String patientID) throws IOException {
        return new ConnectPatient(patientID).read();
    }

    private void setPatientToDatabase(Patient p){
        new ConnectPatient(Integer.toString(p.getPatientID()), p);
    }

    public void createNewPatient(int attributes){ // Patient class is not done yet , just simulating
        Patient p = new PatientBuilder().build(); // set values before building
        setPatientToDatabase(p);
    }

    public ArrayList<TimeSlot> getFreeTimeSlotsForDoctor(LocalDate date , String ID) throws IOException {
        return appointmentManager.getFreeDoctorSlot(date , ID);
    }

    public Boolean makeNewAppointment(TimeSlot ts, OperationsNames opName, String patientID, Doctor d, LocalDate date) throws IOException {
        Operation o = new Operation(opName);
        Patient p = getPatientFromDatabase(patientID);//patients in GUI are selected from a dropbox menu , so no need to validate
        if(appointmentManager.makeAppointment(ts , o , p , d , date)){
            return true;
        }
        return false;
    }

    public void editAppointment(LocalDate date , int appID , LocalDate newDate , TimeSlot newTs) throws IOException {
        Appointment app = appointmentManager.searchApp(date,appID);
        if(app == null) throw new IllegalArgumentException("Appointment doesn't exist!");
        appointmentManager.updateAppointment(app , newDate , newTs);
    }

    public void unbookAppointment(LocalDate date , int appID) throws IOException {
        Appointment app = appointmentManager.searchApp(date,appID);
        if(app == null) throw new IllegalArgumentException("Appointment doesn't exist!");
        appointmentManager.closeAppointment(app);
    }


}
