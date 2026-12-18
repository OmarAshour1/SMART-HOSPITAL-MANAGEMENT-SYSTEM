package model.PatientsFlow;

import model.Connections.ConnectAppointment;
import model.Enums.Gender;
import model.People.Doctor;
import model.People.Patient;

import java.io.IOException;
import java.lang.reflect.Array;
import java.time.LocalDate;
import java.util.ArrayList;

public class AppointmentManager {

    private ArrayList<Appointment> getDayAppointments(String day) throws IOException {
        return new ConnectAppointment(day).read();
    }

    private void setDayAppointments(String day , ArrayList<Appointment> a) throws IOException {
        new ConnectAppointment(day).write(a);
    }

    public Boolean makeAppointment(TimeSlot ts, Operations o, Patient p, Doctor d, LocalDate date) throws IOException {
        if(p == null)
            throw new IllegalArgumentException("Please verify the patient!");
        if(ts == null)
            throw new IllegalArgumentException("verify the time slot!");
        if(d == null)
            throw new IllegalArgumentException("verify the doctor!");
        if(o == null)
            throw new IllegalArgumentException("verify the operation!");
        if(date == null)
            throw new IllegalArgumentException("verify the date given!");

        if(d.busy())return false;
        if(ts.taken())return false;

        Appointment app = new Appointment(ts , o , p , d , date) ;

        ArrayList<Appointment> a = getDayAppointments(date.toString());
        a.add(app);
        setDayAppointments(date.toString() , a);

        return true;
    }

    public void updateAppointment(Appointment app , LocalDate newDate , TimeSlot newTs) throws IOException {
        ArrayList<Appointment> a = getDayAppointments(app.getDate().toString());
        ArrayList<Appointment> newA = getDayAppointments(newDate.toString());

        app.getTimeSlot().unBook();
        a.remove(app);

        setDayAppointments(app.getDate().toString() , a);

        app.changeAppointment(newDate , newTs);
        newA.add(app);

        setDayAppointments(newDate.toString() , newA);
    }

    public void closeAppointment(Appointment app){
        app.cancelAppointment();
    }

}
