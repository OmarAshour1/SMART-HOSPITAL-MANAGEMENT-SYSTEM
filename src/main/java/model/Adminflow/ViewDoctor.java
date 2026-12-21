package model.Adminflow;

import model.Manager.Manager;

import model.People.Doctor;

import model.People.Staff;

import java.util.ArrayList;

public class ViewDoctor implements ViewStrategy{

    Manager manager;

    public ViewDoctor(){
        this.manager=new Manager();
    }

    @Override

    public ArrayList<Staff> getData() {
        return manager.getDoctors;
    }

    @Override

    public void update(Staff staff) {
        if(staff instanceof Doctor)
            manager.updateDoctor(staff);
    }

    @Override

    public void delete(Staff staff) {
        if(staff instanceof Doctor){
            Manager.getDoctor.remove(staff);
        }

    }

    @Override
    // the manger will call this function and manger only updated the files
    public void add(Staff staff) {
        if(staff instanceof Doctor){
            Manager.getDoctor.add(staff);
        }
    }

}
