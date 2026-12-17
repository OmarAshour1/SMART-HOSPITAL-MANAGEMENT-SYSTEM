package model.PatientsFlow;

import model.Exceptions.ValidationException;
import model.People.Doctor;
import model.People.Patient;

import java.time.LocalDate;
import java.util.ArrayList;

public class Appointment {

    private TimeSlot timeSlot;

    private LocalDate Date;

    private Doctor doctor;

    private Patient patient;

    private Department department;

    private Operations operation;

    ArrayList<String>Errors;

    public Appointment(TimeSlot timeSlot, Operations operation, Patient patient, Doctor doctor, LocalDate date) {
        if(timeSlot==null)
            Errors.add("TimeSlot");
        else
            this.timeSlot = timeSlot;
        if(operation==null)
            Errors.add("Operation");
        else
            this.operation = operation;
        if(patient==null)
            Errors.add("Patient");
        else
            this.patient = patient;
        if(doctor==null)
            Errors.add("Doctor");
        else
            this.doctor = doctor;
        if(Date==null)
            Errors.add("Date");
        else
            Date = date;
        if(!Errors.isEmpty())
            throw new ValidationException(Errors);

    }


}
