package model.Adminflow;

import model.Manager.Manager;
import model.People.Doctor;
import model.People.Receptionist;
import model.People.Staff;

import java.io.IOException;
import java.util.ArrayList;

public class ViewReceptionist implements ViewStrategy{

    Manager manager;
    public ViewReceptionist() throws IOException {
        this.manager= Manager.buildManger();
    }

    @Override
    public ArrayList<Staff> getData() {
        return new ArrayList<>(manager.getReceptionists());
    }

    @Override
    public void update(Staff staff) {
        if(staff instanceof Receptionist)
            manager.updateReceptionist((Receptionist)staff);
    }

    @Override
    public void delete(Staff staff) {
        if(staff instanceof Receptionist){
            Manager.getReceptionist().remove((Receptionist)staff);
        }

    }

    @Override
    public void add(Staff staff) {
        if(staff instanceof Receptionist){
            Manager.getReceptionist().add((Receptionist)staff);

        }
    }

}
