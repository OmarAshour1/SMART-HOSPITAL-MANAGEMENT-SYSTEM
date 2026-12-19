package model.People;

import model.Core.Department;
import model.Core.Operation;
import model.Core.Prescription;
import model.Enums.Gender;
import model.Enums.Permissions;
import model.Exceptions.ValidationException;
import model.PatientsFlow.DoctorQueue;
import model.PatientsFlow.TimeSlot;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Map;
import java.util.Queue;
import java.util.function.ToIntBiFunction;

public class Doctor extends Staff{

    private  static ArrayList<Permissions>permissions;
    private  int ID;
    private static int count;
    private Department department;
    private ArrayList<TimeSlot> timeSlots;
    private DoctorQueue patients;
    private LocalTime start;
    private LocalTime end;
    private Patient current;
    private Boolean Active;
    public Doctor(String name, Gender gender, int age, double salary,
                   LocalTime start,LocalTime end, Department department) {
        super(name, gender, age, salary);
        count++;
        this.ID =count;
        if(department==null)
            Errors.add("Department");
        else
            this.department = department;
        if(!Errors.isEmpty())
            throw new ValidationException(Errors);

        for(int i = 0; i<end.getHour()-start.getHour() ; ++i){
            this.timeSlots.add(new TimeSlot(false,start,start.plusHours(1)));
            start=start.plusHours(1);
        }

        this.Active=true;
    }

    public static ArrayList<Permissions> getPermissions() {
        return permissions;
    }

    public LocalTime getEnd() {
        return end;
    }

    public LocalTime getStart() {
        return start;
    }

    public DoctorQueue getPatients() {
        return patients;
    }

    public ArrayList<TimeSlot> getTimeSlots() {
        return timeSlots;
    }

    public Department getDepartment() {
        return department;
    }

    public static int getCount() {
        return count;
    }

    public int getID() {
        return ID;
    }

    public Boolean getStatus(){
        return this.Active;
    }

    public void changeActive(Boolean active){
        this.Active=active;
    }

    public Boolean completeVisit(Map<String, Double>measurements, String Diagnosis,
                                 String notes, ArrayList<Prescription>prescriptions, ArrayList<Operation>operations){

        //patient.updateStatus() //  Aslam must contain the map of measurements and all this updated;

        //Pharamcy.updatestock(prescriptions) // yassin must loop to all the prescriptions and update it using update
        //stock method in the prescription class now the question we make the pharmacist as attribute or make it as static method but it bad

        return true;
    }

}
