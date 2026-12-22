package model.Adminflow;

import model.Manager.Manager;
import model.People.Doctor;
import model.People.Pharmacist;
import model.People.Staff;

import java.io.IOException;
import java.util.ArrayList;

public class ViewPharmacist implements ViewStrategy {

    Manager manager;
    public ViewPharmacist() throws IOException {
        this.manager= Manager.buildManger();
    }

    @Override
    public ArrayList<Staff> getData() {
        return new ArrayList<>(manager.getPharmacists());
    }

    @Override
    public void update(Staff staff) {
        if(staff instanceof Pharmacist)
            manager.updatePharmacist((Pharmacist)staff);
    }

    @Override
    public void delete(Staff staff) {
        if(staff instanceof Pharmacist){
            Manager.getPharmacist().remove((Pharmacist)staff);
        }

    }

    @Override
    public void add(Staff staff) {
        if(staff instanceof Pharmacist){
            Manager.getPharmacist().add((Pharmacist)staff);
        }

    }

}
