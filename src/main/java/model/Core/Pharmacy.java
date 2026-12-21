
package model.Core;
import model.Enums.MedicationStatus;
import java.util.ArrayList;
public class Pharmacy {

    private ArrayList<Medication> medications = new ArrayList<>();
    public boolean addMedication(Medication medication) {
        if (medication == null)
            return false;
        if (searchMedication(medication.getName()) != null)
            return false;
        medications.add(medication);
        return true;
    }
    public boolean removeMedication(String name) {
        Medication medication = searchMedication(name);
        if (medication == null)
            return false;
        medications.remove(medication);
        return true;
    }
    public Medication searchMedication(String name) {

        if (name == null || name.trim().isEmpty())
            return null;

        for (Medication medication : medications) {

            if (medication.getName().equalsIgnoreCase(name.trim()))
                return medication;
        }

        return null;
    }
    public ArrayList<Medication> getMedications() {
        return new ArrayList<>(medications);
    }
    public boolean addStock(String name, int quantity) {
        Medication medication = searchMedication(name);
        if (medication == null)
            return false;
        return medication.addQuantity(quantity);
    }
    public boolean checkAvailability(String name, int quantity) {
        Medication medication = searchMedication(name);
        if (medication == null)
            return false;
        return medication.checkAvailability(quantity);
    }

    public boolean dispenseMedication(String name, int quantity) {
        Medication medication = searchMedication(name);
        if (medication == null)
            return false;
        return medication.costStock(quantity);
    }

    public double calculateCost(String name, int quantity) {
        Medication medication = searchMedication(name);
        if (medication == null)
            return -1;
        return medication.cost(quantity);
    }
    public ArrayList<Medication> getLowStockMedications() {
        ArrayList<Medication> result = new ArrayList<>();
        for (Medication medication : medications) {
            if (medication.getStatus() == MedicationStatus.LOW_STOCK)
                result.add(medication);
        }
        return result;
    }
    public ArrayList<Medication> getOutOfStockMedications() {
        ArrayList<Medication> result = new ArrayList<>();
        for (Medication medication : medications) {
            if (medication.getStatus() == MedicationStatus.OUT_OF_STOCK)
                result.add(medication);
        }
        return result;
    }
}
