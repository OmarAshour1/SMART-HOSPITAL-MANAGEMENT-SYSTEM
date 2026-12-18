package model.People;

import model.Connections.ConnectAppointment;
import model.Enums.Gender;
import model.PatientsFlow.Appointment;
import model.PatientsFlow.TimeSlot;

import java.time.LocalDate;
import java.util.ArrayList;

public class Receptionist extends Staff{

    ArrayList<Appointment> appointments;
    private ConnectAppointment connectionAppointments;

    public Receptionist(String name, Gender gender, int age) {
        super(name, gender, age);
        connectionAppointments = new ConnectAppointment(LocalDate.now().toString());
        appointments = connectionAppointments.read();
    }

    private ArrayList<Appointment> getDayAppointments(String day){
        return new ConnectAppointment(day).read();
    }

    private void setDayAppointments(String day , ArrayList<Appointment> a){
        new ConnectAppointment(day).write(a);
    }

    public ArrayList<TimeSlot> getAvailableTimeOFDoctor(Doctor d){
        if(d == null)
            throw new IllegalArgumentException("verify the doctor!");
        ArrayList<TimeSlot> t = d.getTimeSLots();
        ArrayList<TimeSlot> available = new ArrayList<>();
        for(TimeSlot time: t){
            if(!time.taken())available.add(time);
        }
        return available;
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

}
