package model.People;
import model.Core.Medication;
import model.Core.Operation;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

public class Patient {
    private static int nextID = 0;
    private final int patientID;
    private String name;
    private String phone;
    private String address;
    private LocalDate dateOfBirth;
    private boolean active;
    private Map<String, Double> medicalStatus = new HashMap<>();
    private Map<String, String> medicalInfo = new HashMap<>();
    private ArrayList<Medication> medicines = new ArrayList<>();
    private ArrayList<Operation> operations = new ArrayList<>();
    private ArrayList<String>Errors;
    public Patient(String name, String phone, String address,
                   LocalDate dateOfBirth) {

        validate(name, phone, address, dateOfBirth);

        this.patientID =  nextID++;
        this.name = name;
        this.phone = phone;
        this.address = address;
        this.dateOfBirth = dateOfBirth;
        this.active = true;
    }
    private void validate(String name, String phone, String address,
                          LocalDate dateOfBirth) {

        if (name == null || name.trim().isEmpty())
            Errors.add("Name");

        if (phone == null || !phone.matches("\\d{7,15}"))
            Errors.add("phone");

        if (address == null || address.trim().isEmpty())
            Errors.add("Address");

        if (dateOfBirth == null || dateOfBirth.isAfter(LocalDate.now()))
            Errors.add("DateOFBirth");

    }

    // Getters
    public int getPatientID() {
        return patientID;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public boolean isActive() {
        return active;
    }

    public Map<String, Double> getMedicalStatus() {
        return medicalStatus;
    }

    public Map<String, String> getMedicalInfo() {
        return medicalInfo;
    }

    public ArrayList<Medication> getMedicines() {
        return medicines;
    }

    public ArrayList<Operation> getOperations() {
        return operations;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Invalid patient name");

        this.name = name;
    }

    public void setPhone(String phone) {
        if (phone == null || !phone.matches("\\d{7,15}"))
            throw new IllegalArgumentException("Invalid phone number");

        this.phone = phone;
    }

    public void setAddress(String address) {
        if (address == null || address.trim().isEmpty())
            throw new IllegalArgumentException("Invalid address");

        this.address = address;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        if (dateOfBirth == null || dateOfBirth.isAfter(LocalDate.now()))
            throw new IllegalArgumentException("Invalid date of birth");

        this.dateOfBirth = dateOfBirth;
    }

    public void updateStatus(Map<String, Double> newStatus) {
        if (newStatus == null)
            throw new IllegalArgumentException("Status cannot be null");

        medicalStatus.putAll(newStatus);
    }

    public void updateMedicalInfo(Map<String, String> newInfo) {
        if (newInfo == null)
            throw new IllegalArgumentException("Medical information cannot be null");

        medicalInfo.putAll(newInfo);
    }

    public void addMedicine(Medication medicine) {
        if (medicine == null)
            throw new IllegalArgumentException("Medicine cannot be null");

        medicines.add(medicine);
    }
    public void addOperation(Operation operation) {
        if (operation == null)
            throw new IllegalArgumentException("Operation cannot be null");

        operations.add(operation);
    }

    public void activate() {
        active = true;
    }

    public void deactivate() {
        active = false;
    }

    public int getAge() {
        return Period.between(dateOfBirth, LocalDate.now()).getYears();
    }
}