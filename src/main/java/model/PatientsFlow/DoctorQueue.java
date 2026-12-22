
package model.PatientsFlow;

import javafx.util.Pair;
import model.People.Patient;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Comparator;
import java.util.PriorityQueue;

public class DoctorQueue {

    private final PriorityQueue<Pair<LocalTime, Patient>> queue;
    private final AppointmentManager appointmentManager = new AppointmentManager();

    public DoctorQueue() {
        queue = new PriorityQueue<>(Comparator.comparing(Pair::getKey));
    }

    public void push(Appointment appointment) {
        queue.offer(new Pair<>(
                appointment.getTimeSlot().getStart(),
                appointment.getPatient()
        ));
    }

    public Appointment pop() throws IOException {
        if (queue.isEmpty()) {
            return null;
        }

        Pair<LocalTime, Patient> p = queue.poll();

        String patientID = p.getValue().getPatientID();
        int numericID = Integer.parseInt(patientID.substring(2));

        return appointmentManager.searchApp(
                LocalDate.now(),
                numericID
        );
    }
}
