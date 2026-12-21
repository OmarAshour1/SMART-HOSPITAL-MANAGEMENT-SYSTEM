
package model.People;

import model.Core.Medication;
import model.Core.Operation;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Patient {

    private static int nextID = 1001;
    private final String patientID;
    private String name;
    private String phone;
    private String address;
    private LocalDate dateOfBirth;
    private String emergencyContact;
    private boolean active;

    private final Map<String, Double> medicalStatus = new HashMap<>();
    private final Map<String, String> medicalInfo = new HashMap<>();
    private final ArrayList<Medication> medicines = new ArrayList<>();
    private final ArrayList<Operation> operations = new ArrayList<>();

    public Patient(String name, String phone, String address,
                   LocalDate dateOfBirth, String emergencyContact) {
        validate(name, phone, address, dateOfBirth, emergencyContact);
        this.patientID = "P-" + nextID++;
        this.name = name.trim();
        this.phone = phone;
        this.address = address.trim();
        this.dateOfBirth = dateOfBirth;
        this.emergencyContact = emergencyContact;
        this.active = true;
    }

    private void validate(String name, String phone, String address,
                          LocalDate dateOfBirth, String emergencyContact) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Invalid patient name");

        if (phone == null || !phone.matches("\\d{7,15}"))
            throw new IllegalArgumentException("Invalid phone number");

        if (address == null || address.trim().isEmpty())
            throw new IllegalArgumentException("Invalid address");

        if (dateOfBirth == null || dateOfBirth.isAfter(LocalDate.now()))
            throw new IllegalArgumentException("Invalid date of birth");

        if (emergencyContact == null ||
                !emergencyContact.matches("\\d{7,15}"))
            throw new IllegalArgumentException("Invalid emergency contact");
    }

    public String getPatientID() {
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

    public String getEmergencyContact() {
        return emergencyContact;
    }

    public boolean isActive() {
        return active;
    }

    public Map<String, Double> getMedicalStatus() {
        return new HashMap<>(medicalStatus);
    }

    public Map<String, String> getMedicalInfo() {
        return new HashMap<>(medicalInfo);
    }

    public ArrayList<Medication> getMedicines() {
        return new ArrayList<>(medicines);
    }

    public ArrayList<Operation> getOperations() {
        return new ArrayList<>(operations);
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Invalid patient name");

        this.name = name.trim();
    }

    public void setPhone(String phone) {
        if (phone == null || !phone.matches("\\d{7,15}"))
            throw new IllegalArgumentException("Invalid phone number");

        this.phone = phone;
    }

    public void setAddress(String address) {
        if (address == null || address.trim().isEmpty())
            throw new IllegalArgumentException("Invalid address");

        this.address = address.trim();
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        if (dateOfBirth == null || dateOfBirth.isAfter(LocalDate.now()))
            throw new IllegalArgumentException("Invalid date of birth");

        this.dateOfBirth = dateOfBirth;
    }

    public void setEmergencyContact(String emergencyContact) {
        if (emergencyContact == null ||
                !emergencyContact.matches("\\d{7,15}"))
            throw new IllegalArgumentException("Invalid emergency contact");

        this.emergencyContact = emergencyContact;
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
