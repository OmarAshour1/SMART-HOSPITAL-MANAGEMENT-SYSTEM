package model.Adminflow;

import model.Manager.Manager;
import model.People.Doctor;
import model.People.Receptionist;
import model.People.Staff;

import java.util.ArrayList;

public class ViewReceptionist implements ViewStrategy{

    Manager manager;
    public ViewReceptionist(){
        this.manager=new Manager();
    }

    @Override
    public ArrayList<Staff> getData() {
        return manager.getReceptionist();
    }

    @Override
    public void update(Staff staff) {
        if(staff instanceof Receptionist)
            manager.updateReceptionist(staff);
    }

    @Override
    public void delete(Staff staff) {
        if(staff instanceof Receptionist){
            Manager.getReceptionist().remove(staff);

        }

    }

    @Override
    public void add(Staff staff) {
        if(staff instanceof Receptionist){
            Manager.getReceptionist().add(staff);

        }
    }

}
