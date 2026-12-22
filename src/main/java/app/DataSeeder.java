package app;

import model.Connections.*;
import model.Core.Department;
import model.Core.DepartmentFactory;
import model.Core.Pharmacy;
import model.Enums.Gender;
import model.Login.Account;
import model.People.*;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import model.PatientsFlow.TimeSlot;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class DataSeeder {
    public static void main(String[] args) throws IOException {
        Administrator admin=new Administrator("Yara", Gender.Female,25,15000,"yarahazem2001@yahoo.com","20102001");

        Receptionist rep1=new Receptionist("sameha",Gender.Female,43,5000,"sameha1@yahoo.com","1111");

        Doctor doc1=new Doctor("ahmed",Gender.Male,30,13000,LocalTime.of(10, 0), LocalTime.of(16, 0),"AhmedDoc@yahoo.com","2222");

        DepartmentFactory f=new DepartmentFactory();

        Department dep1=f.makeDepartment("Cardiology");

        dep1.addDoctor(doc1);

        Doctor doc2=new Doctor("hasnaa",Gender.Female,28,10000,LocalTime.of(10, 0), LocalTime.of(16, 0),"hasnaa1@yahoo.com","3333");

        dep1=f.makeDepartment("Pediatrics");
        dep1.addDoctor(doc2);

        Doctor doc3=new Doctor("Jana",Gender.Female,24,10000,LocalTime.of(12, 0), LocalTime.of(16, 0),"jana1@yahoo.com","4444");

        dep1=f.makeDepartment("Dermatology");
        dep1.addDoctor(doc3);

        Accountant acc1=new Accountant("hamido",Gender.Male,25,2000,"hamido1@yahoo.com","5555");

        Pharmacy pharm= Pharmacy.makePharmacy();

        Pharmacist pharme=new Pharmacist("lobna",Gender.Female,23,16000,"lobna1@yahoo.com","6666");

        new ConnectPharmacist(Integer.toString(pharme.getID())).write(pharme);
        new ConnectPharmacy().write(pharm);
        new ConnectAccountant(Integer.toString(acc1.getId())).write(acc1);
        new ConnectAdministrator(Integer.toString(admin.getID())).write(admin);

        new ConnectDoctor(Integer.toString(doc1.getID())).write(doc1);
        new ConnectDoctor(Integer.toString(doc2.getID())).write(doc2);
        new ConnectDoctor(Integer.toString(doc3.getID())).write(doc3);
        new ConnectReceptionist(Integer.toString(rep1.getID())).write(rep1);

        List<Doctor> doctors = List.of(doc1, doc2, doc3);

        for (int day = 0; day < 30; day++) {
            LocalDate date = LocalDate.now().plusDays(day);
            Map<String, ArrayList<TimeSlot>> freeSlots = new HashMap<>();

            for (Doctor doctor : doctors) {
                ArrayList<TimeSlot> slots = new ArrayList<>();
                for (TimeSlot template : doctor.getTimeSlots()) {
                    // a fresh slot for every day, copied from the doctor's working hours
                    slots.add(new TimeSlot(false, template.getStart(), template.getEnd()));
                }
                freeSlots.put(Integer.toString(doctor.getID()), slots);
            }

            new ConnectFreeTimeSlots(date).write(freeSlots);
        }
    }
}