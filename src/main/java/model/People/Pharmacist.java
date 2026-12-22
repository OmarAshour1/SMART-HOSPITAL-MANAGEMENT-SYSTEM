package model.People;

import javafx.util.Pair;
import model.Connections.ConnectUsers;
import model.Core.Department;
import model.Core.Medication;
import model.Core.Pharmacy;
import model.Core.Prescription;
import model.Enums.Gender;
import model.Enums.Role;
import model.Exceptions.ValidationException;
import model.Login.Account;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Pharmacist extends Staff{
    private int ID;
    private static int count;

    public Pharmacist(String name, Gender gender, int age, double salary,
                      String UserName, String Password) throws IOException {
        super(name, gender, age, salary, UserName, Password);
        if(!Errors.isEmpty())
            throw new ValidationException(Errors);
        count++;
        this.ID = count;

        Map<String , Account> accounts = new ConnectUsers().read();
        accounts.put(UserName , new Account(Role.Pharmacist , Integer.toString(ID)));
        new ConnectUsers().write(accounts);
    }

    public Map<String,Double> dispensePrescription(){

        Pharmacy pharmacy=Pharmacy.makePharmacy();

        Prescription prscription=pharmacy.getNextPrescription();

        Map<String ,Double>res=new HashMap<>();
        double cost=0;
        for(Pair<Medication,Integer> med:prscription.getPrescription()){
            Medication medication=med.getKey();
            cost+=medication.cost(med.getValue());
            res.put(medication.getName(), (double) medication.getAvailable(med.getValue()));
        }
        res.put("TotalCost",cost);
        return res;
    }

    public int getID() {
        return ID;
    }
}
