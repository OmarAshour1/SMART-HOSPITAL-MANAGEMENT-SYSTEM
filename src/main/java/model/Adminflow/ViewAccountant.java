package model.Adminflow;

import model.Manager.Manager;
import model.People.Accountant;
import model.People.Doctor;
import model.People.Staff;

import java.io.IOException;
import java.util.ArrayList;

public class ViewAccountant implements ViewStrategy{
    Manager manager;

    public ViewAccountant() throws IOException {
        this.manager=Manager.buildManger();
    }

    @Override

    public ArrayList<Staff> getData() {
        return new ArrayList<>(manager.getAccountants());
    }

    @Override

    public void update(Staff staff) {
        if(staff instanceof Accountant)
            manager.updateAccountant((Accountant)staff);
    }

    @Override

    public void delete(Staff staff) {
        if(staff instanceof Accountant){
            Manager.getAccountant.remove((Accountant)staff);
        }

    }

    @Override
    // the manger will call this function and manger only updated the files
    public void add(Staff staff) {
        if(staff instanceof Accountant){
            Manager.getAccountant.add((Accountant)staff);
        }
    }

}
