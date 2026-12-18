package model.Core;

import java.util.Map;

public class PrescriptionFactory {
    private static Map<String,Prescription>cash;

    public Prescription makePrescription(String Name,double cost,int count){
        Prescription m=cash.get(Name);
        if(m==null) {
            m = new Prescription(Name, cost, count);
            cash.put(Name,m);
        }
        return m;
        }
    }

