package model.PatientsFlow;

import model.Connections.ConnectAppointment;
import model.Connections.ConnectFreeTimeSlots;
import model.Core.Operation;
import model.People.Doctor;
import model.People.Patient;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Map;

public class AppointmentManager {

    private ArrayList<Appointment> getDayAppointments(String day) throws IOException {
        return new ConnectAppointment(day).read();
    }

    private void setDayAppointments(String day , ArrayList<Appointment> a) throws IOException {
        new ConnectAppointment(day).write(a);
    }

    private Map<String , ArrayList<TimeSlot>> getFreeSlots(LocalDate date) throws IOException {
        return new ConnectFreeTimeSlots(date).read();
    }

    private void setFreeSlots(LocalDate date , Map<String , ArrayList<TimeSlot>> m) throws IOException {
        new ConnectFreeTimeSlots(date).write(m);
    }

    public Boolean makeAppointment(TimeSlot ts, Operation o, Patient p, Doctor d, LocalDate date) throws IOException {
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

        if(ts.taken())return false;

        Appointment app = new Appointment(ts , o , p , d , date) ;

        Map<String , ArrayList<TimeSlot>> m = getFreeSlots(date);
        ArrayList<TimeSlot> t = m.get(d.getID());
        t.remove(ts);

        ArrayList<Appointment> a = getDayAppointments(date.toString());
        a.add(app);

        setDayAppointments(date.toString() , a);
        setFreeSlots(date , m);

        return true;
    }

    public void updateAppointment(Appointment app , LocalDate newDate , TimeSlot newTs) throws IOException {
        ArrayList<Appointment> a = getDayAppointments(app.getDate().toString());
        ArrayList<Appointment> newA = getDayAppointments(newDate.toString());

        app.getTimeSlot().unBook();
        Map<String , ArrayList<TimeSlot>> m = getFreeSlots(app.getDate());
        ArrayList<TimeSlot> t = m.get(app.getDoctor().getID());
        t.add(app.getTimeSlot());

        a.remove(app);

        setDayAppointments(app.getDate().toString() , a);
        setFreeSlots(app.getDate() , m);

        app.changeAppointment(newDate , newTs);
        newA.add(app);

        m = getFreeSlots(newDate);
        t = m.get(app.getDoctor().getID());
        t.remove(newTs);

        setDayAppointments(newDate.toString() , newA);
        setFreeSlots(newDate , m);
    }

    public void closeAppointment(Appointment app){
        app.cancelAppointment();
    }

}
