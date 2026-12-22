package model.Manager;

import model.Connections.*;
import model.Core.Pharmacy;
import model.Core.Prescription;
import model.Enums.OperationsNames;
import model.Enums.Role;
import model.Login.Account;
import model.Login.Login;
import model.PatientsFlow.Appointment;
import model.PatientsFlow.TimeSlot;
import model.People.*;

import java.io.IOException;
import java.lang.reflect.Array;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Map;

import model.Billing.*;
import model.Enums.PaymentType;
import java.util.Collections;
import java.util.List;

public class Manager {
    private ArrayList<Accountant> accountants;
    private ArrayList<Administrator> administrators;
    private ArrayList<Doctor> doctors;
    private ArrayList<Receptionist> receptionists;
    private ArrayList<Pharmacist> pharmacists;
    private Staff user;
    private Boolean loggedIn;
    private BillingService billingService;

    private  static Manager manager;
    private Manager() throws IOException {
        accountants = new ConnectAccountant().loadAll();
        administrators = new ConnectAdministrator().loadAll();
        doctors = new ConnectDoctor().loadAll();
        receptionists = new ConnectReceptionist().loadAll();
        pharmacists = new ConnectPharmacist().loadAll();
        loggedIn = false;
        billingService = new BillingService();
    }

    public static Manager buildManger() throws IOException {
        if(manager==null){
            manager=new Manager();
        }
        return manager;
    }

    public ArrayList<Administrator> getAdministrators() {
        return administrators;
    }

    public ArrayList<Accountant> getAccountants() {
        return accountants;
    }

    public ArrayList<Doctor> getDoctors() {
        return doctors;
    }

    public ArrayList<Receptionist> getReceptionists() {
        return receptionists;
    }

    public ArrayList<Pharmacist> getPharmacists() {
        return pharmacists;
    }

    public Staff getUser() {
        return user;
    }

    public Boolean getLoggedIn() {
        return loggedIn;
    }

    //--------------------------------------Login module--------------------------------------------------------

    public void login(String username , String password , Role role) throws IOException {
        if(!loggedIn){
            user = new Login().login(username , password , role);
            loggedIn = true;
        }
    }

    public void logout(){
        loggedIn = false;
        user = null;
    }

    //-----------------------------------------Receptionist responsibilities--------------------------------
    public void constructNewPatient(String name, String phone, String address,
                                    LocalDate dateOfBirth) throws IOException {
        if(!(user instanceof Receptionist)){
            throw new SecurityException("Only a Receptionist can add staff");
        }
        ((Receptionist) user).createNewPatient(name , phone , address , dateOfBirth);
    }

    public ArrayList<TimeSlot> getFreeTimeSlotsOfDoctor(LocalDate date , int id) throws IOException {
        if(!(user instanceof Receptionist)){
            throw new SecurityException("Only a Receptionist can add staff");
        }
        return ((Receptionist) user).getFreeTimeSlotsForDoctor(date , Integer.toString(id));
    }

    public Boolean makeANewAppointment(TimeSlot ts, OperationsNames opName, int patientID, Doctor d, LocalDate date) throws IOException {
        if(!(user instanceof Receptionist)){
            throw new SecurityException("Only a Receptionist can add staff");
        }
        return ((Receptionist) user).makeNewAppointment(ts , opName , patientID , d , date);
    }

    public void updateAnAppointment(LocalDate date , int patientId , LocalDate newDate , TimeSlot newTs) throws IOException {
        if(!(user instanceof Receptionist)){
            throw new SecurityException("Only a Receptionist can add staff");
        }
        ((Receptionist) user).editAppointment(date , patientId , newDate , newTs);
    }

    public void cancelAnAppointment(LocalDate date , int patientId) throws IOException {
        if(!(user instanceof Receptionist)){
            throw new SecurityException("Only a Receptionist can add staff");
        }
        ((Receptionist) user).unbookAppointment(date , patientId);
    }

    public void checkInPatient(int doctorId , int patientId) throws IOException {
        if(!(user instanceof Receptionist)){
            throw new SecurityException("Only a Receptionist can add staff");
        }
        ((Receptionist) user).checkIn(doctorId , patientId);
    }

    public Appointment callAPatient(int id) throws IOException {
        if(!(user instanceof Receptionist)){
            throw new SecurityException("Only a Receptionist can add staff");
        }
        return ((Receptionist) user).callPatient(id);
    }


    //-------------------------------------Doctor Responsibilities----------------------------------
    //make prescribtion
    //make history

    public Boolean completePatientVisit(PatientHistory ph , Prescription p) throws IOException {
        if(!(user instanceof Doctor)){
            throw new SecurityException("Only a Doctor can add staff");
        }
        return ((Doctor) user).completeVisit(ph , p);
    }

    //--------------------------------------Pharmacies Responsibilities--------------------------------

    public Map<String,Double> dispenseThePrescription(){
        if(!(user instanceof Pharmacist)){
            throw new SecurityException("Only a Pharmacist can add staff");
        }
        return ((Pharmacist) user).dispensePrescription();
    }

    public Map<String,Double> updateTheStock(String name,int quantity) throws IOException {
        if(!(user instanceof Pharmacist)){
            throw new SecurityException("Only a Pharmacist can add staff");
        }
        return Pharmacy.makePharmacy().updateStock(name , quantity);
    }

    //-------------------------------------Billings------------------------------------------------------

    public enum DiscountType { NONE, PERCENTAGE, FIXED }

    private Accountant requireAccountant() {
        if (!(user instanceof Accountant)) {
            throw new SecurityException("Only an Accountant can use billing");
        }
        return (Accountant) user;
    }

    private double parseMoney(String text, String fieldName) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException(fieldName + " is required");
        }
        try {
            double value = Double.parseDouble(text.trim());
            if (!Double.isFinite(value)) throw new NumberFormatException();
            return value;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(fieldName + " must be a number");
        }
    }

    private DiscountStrategy buildDiscount(DiscountType type, String valueText) {
        if (type == null || type == DiscountType.NONE) {
            return new NoDiscountStrategy();
        }
        double value = parseMoney(valueText, "Discount");
        if (type == DiscountType.PERCENTAGE) {
            return new PercentageDiscountStrategy(value);
        }
        return new FixedAmountDiscountStrategy(value);
    }

    public ArrayList<Invoice> searchInvoices(String query) {
        requireAccountant();
        String q = (query == null) ? "" : query.trim().toLowerCase();
        ArrayList<Invoice> result = new ArrayList<>();
        for (Invoice invoice : billingService.getAllInvoices()) {
            if (q.isEmpty()
                    || invoice.getInvoiceId().toLowerCase().contains(q)
                    || invoice.getPatientName().toLowerCase().contains(q)
                    || invoice.getPatientId().toLowerCase().contains(q)) {
                result.add(invoice);
            }
        }
        Collections.reverse(result);   // newest first
        return result;
    }

    public Invoice getInvoice(String invoiceId) {
        requireAccountant();
        Invoice invoice = billingService.findById(invoiceId);
        if (invoice == null) {
            throw new IllegalArgumentException("Invoice not found: " + invoiceId);
        }
        return invoice;
    }

    public InvoiceItem makeInvoiceItem(String description, String quantityText, String unitPriceText) {
        int quantity;
        try {
            quantity = Integer.parseInt(quantityText.trim());
        } catch (NumberFormatException | NullPointerException e) {
            throw new IllegalArgumentException("Quantity must be a whole number");
        }
        return new InvoiceItem(description, quantity, parseMoney(unitPriceText, "Unit price"));
    }

    public Invoice createInvoice(String patientId, String patientName, List<InvoiceItem> items,
                                 DiscountType discountType, String discountValueText) throws IOException {
        Accountant accountant = requireAccountant();
        DiscountStrategy discount = buildDiscount(discountType, discountValueText);
        return billingService.createInvoice(accountant, patientId, patientName, items, discount);
    }


    public Payment processPayment(String invoiceId, String amountText, PaymentType method) throws IOException {
        Accountant accountant = requireAccountant();
        if (invoiceId == null || invoiceId.isBlank()) {
            throw new IllegalArgumentException("Select an invoice first");
        }
        if (method == null) {
            throw new IllegalArgumentException("Choose a payment method");
        }
        double amount = parseMoney(amountText, "Amount");
        return billingService.recordPayment(accountant, invoiceId, amount, method);
    }

    public Invoice applyDiscountToInvoice(String invoiceId, DiscountType type, String valueText) throws IOException {
        Accountant accountant = requireAccountant();
        return billingService.applyDiscount(accountant, invoiceId, buildDiscount(type, valueText));
    }

    public double getTotalRevenue() {
        requireAccountant();
        return billingService.getTotalRevenue();
    }

    public double getTotalUnpaidBalance() {
        requireAccountant();
        return billingService.getTotalUnpaidBalance();
    }

    //--------------------------------------------------Administrator Responsibilities-------------------------------

    public ArrayList<Doctor>viewDoctors(){
        return doctors;
    }

    public ArrayList<Receptionist>viewReceptionist(){
        return receptionists;
    }

    public ArrayList<Accountant>viewAccountant(){
        return accountants;
    }

    public ArrayList<Pharmacist>viewPharmacist(){
        return pharmacists;
    }

    public Boolean addDoctor(Administrator administrator,Doctor doctor) throws IOException {
        administrator.addStaff(doctor);
        new ConnectDoctor(Integer.toString(doctor.getID())).write(doctor);
        return true;
    }

    public Boolean addReceptionist(Administrator administrator,Receptionist receptionist) throws IOException {
        administrator.addStaff(receptionist);
        new ConnectReceptionist(Integer.toString(receptionist.getID())).write(receptionist);
        return true;
    }

    public Boolean addAccountant(Administrator administrator,Accountant accountant) throws IOException {
        administrator.addStaff(accountant);
        new ConnectAccountant(Integer.toString(accountant.getId())).write(accountant);
        return true;
    }
    public Boolean addPharmacist(Administrator administrator,Pharmacist pharmacist) throws IOException {
        administrator.addStaff(pharmacist);
        new ConnectPharmacist(Integer.toString(pharmacist.getID())).write(pharmacist);
        return true;
    }

    public Boolean modifyDoctor(Administrator administrator,Doctor doctor) throws IOException {
        administrator.updateStaff(doctor);
        new ConnectDoctor(Integer.toString(doctor.getID())).write(doctor);
        return true;
    }
    public Boolean modifyReceptionist(Administrator administrator,Receptionist receptionist) throws IOException {
        administrator.updateStaff(receptionist);
        new ConnectReceptionist(Integer.toString(receptionist.getID())).write(receptionist);
        return true;
    }
    public Boolean modifyAccountant(Administrator administrator,Accountant accountant) throws IOException {
        administrator.updateStaff(accountant);
        new ConnectAccountant(Integer.toString(accountant.getId())).write(accountant);
        return true;
    }
    public Boolean modifyPharmacist(Administrator administrator,Pharmacist pharmacist) throws IOException {
        administrator.updateStaff(pharmacist);
        new ConnectPharmacist(Integer.toString(pharmacist.getID())).write(pharmacist);
        return true;
    }



}
