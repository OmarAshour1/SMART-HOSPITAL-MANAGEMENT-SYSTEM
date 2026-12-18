package model.PatientsFlow;

import model.Connections.ConnectAppointment;
import model.Enums.Gender;
import model.People.Doctor;
import model.People.Patient;

import java.lang.reflect.Array;
import java.time.LocalDate;
import java.util.ArrayList;

public class AppointmentManager {
    ArrayList<Appointment> appointments;
    private ConnectAppointment connectionAppointments;

    public AppointmentManager(String name, Gender gender, int age) {
        connectionAppointments = new ConnectAppointment(LocalDate.now().toString());
        appointments = connectionAppointments.read();
    }

    private ArrayList<Appointment> getDayAppointments(String day){
        return new ConnectAppointment(day).read();
    }

    private void setDayAppointments(String day , ArrayList<Appointment> a){
        new ConnectAppointment(day).write(a);
    }

    public Boolean makeAppointment(Patient p, String date , TimeSlot ts , Doctor d){
        if(p == null)
            throw new IllegalArgumentException("Please verify the patient!");
        if(ts == null)
            throw new IllegalArgumentException("verify the time slot!");
        if(d == null)
            throw new IllegalArgumentException("verify the doctor!");

        if(d.busy())return false;
        if(ts.taken())return false;

        Appointment app = new Appointment(d , ts , date);

        ArrayList<Appointment> a = getDayAppointments(date);
        a.add(app);
        setDayAppointments(date , a);

        return true;
    }

    public Boolean updateAppointment(Appointment app , LocalDate newDate , TimeSlot newTs){
        ArrayList<Appointment> a = getDayAppointments(app.getDate().toString());
        ArrayList<Appointment> newA = getDayAppointments(newDate.toString());
        app.getTimeSlot().unBook();
        a.remove(app);
        app.changeAppointment(newDate , newTs);



    }
}
