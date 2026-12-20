package model.People;

import model.Builders.PatientBuilder;
import model.Connections.ConnectAppointment;
import model.Connections.ConnectFreeTimeSlots;
import model.Connections.ConnectPatient;
import model.Core.Operation;
import model.Enums.Gender;
import model.Enums.OperationsNames;
import model.Enums.Permissions;
import model.PatientsFlow.Appointment;
import model.PatientsFlow.AppointmentManager;
import model.PatientsFlow.DoctorQueue;
import model.PatientsFlow.TimeSlot;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

public class Receptionist extends Staff{

    private AppointmentManager appointmentManager;
    private  static ArrayList<Permissions>permissions=new ArrayList<>(
            Arrays.asList(Permissions.Home,Permissions.PatientQueue,Permissions.Patient,Permissions.Appointments)
    );

    public Receptionist(String name, Gender gender, int age, double salary,String UserName,String Password) {
        super(name, gender, age, salary,UserName,Password);
        appointmentManager = new AppointmentManager();
    }

    private Patient getPatientFromDatabase(String patientID) throws IOException {
        return new ConnectPatient(patientID).read();
    }

    private void setPatientToDatabase(Patient p){
        new ConnectPatient(p.getPatienID() , p);
    }

    public Patient creatNewPatient(int attributes){ // Patient class is not done yet , just simulating
        return new PatientBuilder().build(); // set values before building
    }

    public Boolean makeNewAppointment(TimeSlot ts, OperationsNames opName, String patientID, Doctor d, LocalDate date) throws IOException {
        Operation o = new Operation(opName);
        Patient p = getPatientFromDatabase(patientID);//patients in GUI are selected from a dropbox menu , so no need to validate
        if(appointmentManager.makeAppointment(ts , o , p , d , date)){
            return true;
        }
        return false;
    }
}
