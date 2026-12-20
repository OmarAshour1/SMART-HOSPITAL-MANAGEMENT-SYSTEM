package model.Core;

import model.Connections.ConnectPharmacy;
import model.Connections.Connection;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Pharmacy {
    private static Map<String, Medication>cash;

    private Pharmacy current;

    private Pharmacy(){
        cash=new HashMap<>();
    }

    public Medication makePrescription(String Name, double cost, int count){
        Medication m=cash.get(Name);
        if(m==null) {
            m = new Medication(Name, cost, count);
            cash.put(Name,m);
        }
        return m;
    }

    public Pharmacy makePharmacy(){
        if(current==null){
            this.current=new Pharmacy();
        }
        return current;
    }

    public void load() throws IOException {
        ConnectPharmacy c = new ConnectPharmacy();
        cash= c.read();
    }

}

