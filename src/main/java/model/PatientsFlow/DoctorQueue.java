package model.PatientsFlow;

import javafx.util.Pair;
import model.People.Patient;

import java.io.IOException;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

public class DoctorQueue {
    private PriorityQueue<Pair<LocalTime,Patient>> queue;
    private final AppointmentManager appointmentManager = new AppointmentManager();

    public DoctorQueue(){
        PriorityQueue<Pair<LocalTime, Patient>> queue =
                new PriorityQueue<>(Comparator.comparing(Pair::getKey));
    }

    public void push(Appointment appointment){
        queue.offer(new Pair<> (appointment.getTimeSlot().getStart() , appointment.getPatient()));
    }

    public Appointment pop() throws IOException {
        Pair<LocalTime,Patient> p = queue.peek();
        queue.poll();
        Appointment app = appointmentManager.searchApp(LocalDate.now() , p.getValue().getPatientID());
        return app;
    }





}
