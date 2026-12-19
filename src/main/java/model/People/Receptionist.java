package model.People;

import model.Connections.ConnectAppointment;
import model.Enums.Gender;
import model.PatientsFlow.Appointment;
import model.PatientsFlow.AppointmentManager;
import model.PatientsFlow.DoctorQueue;
import model.PatientsFlow.TimeSlot;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Map;

public class Receptionist extends Staff{

    private AppointmentManager appointmentManager;

    public Receptionist(String name, Gender gender, int age, double salary) {
        super(name, gender, age, salary);
        appointmentManager = new AppointmentManager();
    }

    public AppointmentManager getAppointmentManager() {
        return appointmentManager;
    }
}
