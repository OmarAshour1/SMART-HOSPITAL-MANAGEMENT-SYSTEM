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

    private int getMaxIdInDay(Map<String , Appointment> a){
        int max = 0;

        for (String key : a.keySet()) {
            try {
                int value = Integer.parseInt(key.trim());
                if (value > max) {
                    max = value;
                }
            } catch (NumberFormatException ignored) {
            }
        }
        return max;
    }

    public Map<String , Appointment> getDayAppointments(LocalDate day) throws IOException {
        return new ConnectAppointment(day).read();
    }

    private void setDayAppointments(LocalDate day , Map<String , Appointment> a) throws IOException {
        new ConnectAppointment(day).write(a);
    }

    private Map<String , ArrayList<TimeSlot>> getFreeSlots(LocalDate date) throws IOException {
        return new ConnectFreeTimeSlots(date).read();
    }

    private void setFreeSlots(LocalDate date , Map<String , ArrayList<TimeSlot>> m) throws IOException {
        new ConnectFreeTimeSlots(date).write(m);
    }

    public Appointment searchApp(LocalDate date , int ID) throws IOException {
        Map<String , Appointment> a = getDayAppointments(date);
        if(a == null)return null;
        return a.get(Integer.toString(ID));
    }

    public ArrayList<TimeSlot> getFreeDoctorSlot(LocalDate date , String ID) throws IOException {
        Map<String , ArrayList<TimeSlot>> freeSlots = getFreeSlots(date);
        return freeSlots.get(ID);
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


        Map<String , Appointment> a = getDayAppointments(date);

        int id = p.getPatientID();

        Appointment app = new Appointment(ts , o , p , d , date , id) ;

        Map<String , ArrayList<TimeSlot>> m = getFreeSlots(date);
        ArrayList<TimeSlot> t = m.get(Integer.toString(d.getID()));
        t.remove(ts);

        a.put(Integer.toString(id) , app);

        setDayAppointments(date , a);
        setFreeSlots(date , m);

        return true;
    }

    public void updateAppointment(Appointment app , LocalDate newDate , TimeSlot newTs) throws IOException {
        Map<String , Appointment> a = getDayAppointments(app.getDate());

        app.getTimeSlot().unBook();
        Map<String , ArrayList<TimeSlot>> m = getFreeSlots(app.getDate());
        ArrayList<TimeSlot> t = m.get(Integer.toString(app.getDoctor().getID()));
        t.add(app.getTimeSlot());

        a.remove(Integer.toString(app.getId()));

        setDayAppointments(app.getDate() , a);
        setFreeSlots(app.getDate() , m);

        Map<String , Appointment> newA = getDayAppointments(newDate);
        int id = app.getPatient().getPatientID();

        app.setId(id);
        app.changeAppointment(newDate , newTs);
        newA.put(Integer.toString(id) , app);

        m = getFreeSlots(newDate);
        t = m.get(Integer.toString(app.getDoctor().getID()));
        t.remove(newTs);

        setDayAppointments(newDate , newA);
        setFreeSlots(newDate , m); //if it was the same day , no problem will happen , it will write the day after deleting the appointment , then reread it
    }

    public void closeAppointment(Appointment app) throws IOException {
        Map<String , Appointment> a = getDayAppointments(app.getDate());
        Map<String , ArrayList<TimeSlot>> m = getFreeSlots(app.getDate());
        ArrayList<TimeSlot> t = m.get(Integer.toString(app.getDoctor().getID()));
        t.add(app.getTimeSlot());
        a.remove(Integer.toString(app.getId()));
        setDayAppointments(app.getDate() , a);
        setFreeSlots(app.getDate() , m);
        app.cancelAppointment();
    }

}
