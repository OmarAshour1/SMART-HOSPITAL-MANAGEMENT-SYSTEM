
package model.People;

import model.Core.Medication;
import model.Core.Pharmacy;
import model.Core.Prescription;
import model.Enums.Gender;
import model.Exceptions.ValidationException;

import java.util.HashMap;
import java.util.Map;

public class Pharmacist extends Staff {

    private final int ID;
    private static int count = 0;

    public Pharmacist(String name, Gender gender, int age, double salary,
                      String UserName, String Password) {

        super(name, gender, age, salary, UserName, Password);

        if (!Errors.isEmpty())
            throw new ValidationException(Errors);

        this.ID = ++count;
    }

    public Map<String, Double> dispensePrescription(
            Prescription prescription, Pharmacy pharmacy) {

        if (prescription == null || pharmacy == null)
            throw new IllegalArgumentException("Invalid prescription or pharmacy!");

        Map<String, Double> result = new HashMap<>();
        double totalCost = 0;

        for (var med : prescription.getPrescription()) {

            Medication prescribedMedication = med.getKey();
            int quantity = med.getValue();

            Medication medication =
                    pharmacy.searchMedication(prescribedMedication.getName());

            if (medication == null ||
                    !pharmacy.checkAvailability(medication.getName(), quantity)) {

                result.put(prescribedMedication.getName(), -1.0);
                continue;
            }

            double cost = pharmacy.calculateCost(medication.getName(), quantity);

            if (pharmacy.dispenseMedication(medication.getName(), quantity)) {
                result.put(medication.getName(), cost);
                totalCost += cost;
            }
        }

        result.put("TotalCost", totalCost);

        return result;
    }
}
