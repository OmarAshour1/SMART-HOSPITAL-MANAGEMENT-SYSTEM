package model.Core;

import javafx.util.Pair;

import java.util.ArrayList;

public class Prescription {

    private ArrayList<Pair<Medication,Integer>>prescription;

    public Prescription(){
        prescription=new ArrayList<>();
    };

    public Boolean addMedication(Pair<Medication,Integer>medication){
        if(medication==null)
            return false;

        prescription.add(medication);

        return true;
    }

    public ArrayList<Pair<Medication, Integer>> getPrescription() {
        return prescription;
    }
}
