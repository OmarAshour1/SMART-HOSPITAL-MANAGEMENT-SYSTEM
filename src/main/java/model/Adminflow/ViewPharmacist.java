package model.Adminflow;

import model.Manager.Manager;
import model.People.Doctor;
import model.People.Pharmacist;
import model.People.Staff;

import java.util.ArrayList;

public class ViewPharmacist implements ViewStrategy {

    Manager manager;
    public ViewPharmacist(){
        this.manager=new Manager();
    }

    @Override
    public ArrayList<Staff> getData() {
        return manager.getPharmacist;
    }

    @Override
    public void update(Staff staff) {
        if(staff instanceof Pharmacist)
            manager.updatePharmacist(staff);
    }

    @Override
    public void delete(Staff staff) {
        if(staff instanceof Pharmacist){
            Manager.getPharmacist().remove(staff);
        }

    }

    @Override
    public void add(Staff staff) {
        if(staff instanceof Pharmacist){
            Manager.getPharmacist().add(staff);
        }

    }

}
