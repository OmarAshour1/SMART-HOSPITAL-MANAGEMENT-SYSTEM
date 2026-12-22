package model.Core;

import javafx.util.Pair;
import model.Connections.ConnectMedication;
import model.Connections.ConnectPharmacy;
import model.Connections.Connection;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;

public class Pharmacy {
    private static Map<String, Medication>cash;

    private static Pharmacy current;

    private Queue<Prescription>prescriptions;


    private Pharmacy(){
        cash=new HashMap<>();
        prescriptions=new ArrayDeque<Prescription>() {};
    }

    // flywieght to make all the medication has the same name to be the same object
    public   Medication makePrescription(String Name, double cost, int count){
        Medication m=cash.get(Name);
        if(m==null) {
            m = new Medication(Name, cost, count);
            cash.put(Name,m);
        }
        return m;
    }
    // singliton of the pharmacy
    public static Pharmacy makePharmacy(){
        if(current==null){
            current=new Pharmacy();
        }
        return current;
    }



    public Boolean addPrescription(Prescription p){
        if(p==null)
            return false;
        prescriptions.add(p);
        return true;
    }

    public Prescription getNextPrescription(){
        if(prescriptions.isEmpty())
            return null;
        return prescriptions.remove();
    }

    public Map<String,Double> updateStock(String name,int quantity) throws IOException {

        Medication med= cash.get(name);

        Map<String ,Double>res=new HashMap<>();

        res.put("Cost",med.cost(quantity));

        res.put("Change",med.getChange(quantity));
        Pair<Medication,Integer>ans=new Pair<Medication,Integer>(med,med.getCount());
        ConnectMedication pharmacy=new ConnectMedication(med.getName());
        pharmacy.write(ans);

        return res;

    }
}

