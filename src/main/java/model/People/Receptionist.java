
package model.People;

import model.Connections.ConnectDoctor;
import model.Connections.ConnectPatient;
import model.Core.Operation;
import model.Enums.Gender;
import model.Enums.OperationsNames;
import model.Enums.Permissions;
import model.Exceptions.ValidationException;
import model.PatientsFlow.Appointment;
import model.PatientsFlow.AppointmentManager;
import model.PatientsFlow.DoctorQueue;
import model.PatientsFlow.TimeSlot;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

public class Receptionist extends Staff {

    private final AppointmentManager appointmentManager;

    private static final ArrayList<Permissions> permissions =
            new ArrayList<>(Arrays.asList(
                    Permissions.Home,
                    Permissions.PatientQueue,
                    Permissions.Patient,
                    Permissions.Appointments
            ));

    public static ArrayList<Permissions> getPermissions() {
        return new ArrayList<>(permissions);
    }

    public Receptionist(String name, Gender gender, int age, double salary,
                        String UserName, String Password) {

        super(name, gender, age, salary, UserName, Password);

        if (!Errors.isEmpty())
            throw new ValidationException(Errors);

        appointmentManager = new AppointmentManager();
    }

    private Patient getPatientFromDatabase(int patientID) throws IOException {
        return new ConnectPatient("P-" + patientID).read();
    }

    private void setPatientToDatabase(Patient p) throws IOException {
        new ConnectPatient(p.getPatientID()).write(p);
    }

    public void createNewPatient(String name, String phone, String address,
                                 LocalDate dateOfBirth,
                                 String emergencyContact) throws IOException {

        Patient p = new Patient(
                name,
                phone,
                address,
                dateOfBirth,
                emergencyContact
        );

        setPatientToDatabase(p);
    }

    public ArrayList<TimeSlot> getFreeTimeSlotsForDoctor(
            LocalDate date, String ID) throws IOException {

        return appointmentManager.getFreeDoctorSlot(date, ID);
    }

    public Boolean makeNewAppointment(
            TimeSlot ts, OperationsNames opName, int patientID,
            Doctor d, LocalDate date) throws IOException {

        Operation o = new Operation(opName);
        Patient p = getPatientFromDatabase(patientID);

        if (p == null)
            throw new IllegalArgumentException("Patient doesn't exist!");

        p.addOperation(o);

        if (appointmentManager.makeAppointment(ts, o, p, d, date)) {
            setPatientToDatabase(p);
            return true;
        }

        return false;
    }

    public void editAppointment(
            LocalDate date, int patientId,
            LocalDate newDate, TimeSlot newTs) throws IOException {

        Appointment app = appointmentManager.searchApp(date, patientId);

        if (app == null)
            throw new IllegalArgumentException("Appointment doesn't exist!");

        appointmentManager.updateAppointment(app, newDate, newTs);
    }

    public void unbookAppointment(
            LocalDate date, int patientId) throws IOException {

        Appointment app = appointmentManager.searchApp(date, patientId);

        if (app == null)
            throw new IllegalArgumentException("Appointment doesn't exist!");

        appointmentManager.closeAppointment(app);
    }

    public Boolean checkIn(int doctorId, int patientId) throws IOException {

        Doctor d = new ConnectDoctor(Integer.toString(doctorId)).read();

        if (d == null)
            return false;

        DoctorQueue dq = d.getPatients();

        Map<String, Appointment> apps =
                appointmentManager.getDayAppointments(LocalDate.now());

        if (apps == null)
            return false;

        for (Appointment a : apps.values()) {

            if (a.getId() == patientId) {
                dq.push(a);

                new ConnectDoctor(Integer.toString(doctorId)).write(d);

                return true;
            }
        }

        return false;
    }

    public Appointment callPatient(int doctorId) throws IOException {

        Doctor d = new ConnectDoctor(Integer.toString(doctorId)).read();

        if (d == null)
            return null;

        DoctorQueue dq = d.getPatients();

        Appointment app = dq.pop();

        new ConnectDoctor(Integer.toString(doctorId)).write(d);

        return app;
    }
}
