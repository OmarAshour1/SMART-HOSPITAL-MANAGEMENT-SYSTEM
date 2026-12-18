package model.PatientsFlow;

import model.Core.Department;
import model.Enums.AppointmentStatus;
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

    private AppointmentStatus status;

    ArrayList<String>Errors;

    public Appointment(){};

    public Appointment(TimeSlot timeSlot, Operations operation, Patient patient, Doctor doctor, LocalDate date) {
        if(timeSlot==null)
            Errors.add("TimeSlot");
        else{
            this.timeSlot = timeSlot;
            this.timeSlot.book();
        }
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
        this.status=AppointmentStatus.SCHEDULED;
    }

    public Boolean changeAppointment (LocalDate date,TimeSlot timeSlot){
        this.Date=date;
        this.timeSlot=timeSlot;
        this.timeSlot.book();
        return true;
    }

    public TimeSlot getTimeSlot() {
        return timeSlot;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public Operations getOperation() {
        return operation;
    }

    public Department getDepartment() {
        return department;
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public LocalDate getDate() {
        return Date;
    }

    public Boolean cancleAppointment(){
        if(this==null)
            return false;
        this.timeSlot.unBook();
        this.status=AppointmentStatus.CANCELLED;

        return true;
    }



}
