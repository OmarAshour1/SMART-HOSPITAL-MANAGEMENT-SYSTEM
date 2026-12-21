package model.People;

import model.Core.Operation;

import java.time.LocalDate;
import java.util.ArrayList;

public class PatientHistory {
    private LocalDate date;
    private String DoctorName;
    private int DoctorId;
    private String diagnosis;
    private String clinicalNotes;
    private String prescription;

    public PatientHistory(LocalDate date, String doctorName, int doctorId, String diagnosis, String clinicalNotes, String prescription) {
        this.date = date;
        DoctorName = doctorName;
        DoctorId = doctorId;
        this.diagnosis = diagnosis;
        this.clinicalNotes = clinicalNotes;
        this.prescription = prescription;
    }

    public String getHistory(){
        String s = date.toString();
        s+="\n";
        s+="Doctor Name(ID) : "+DoctorName+"("+DoctorId+")" + "\n";
        s+="DIAGNOSIS\n";
        s+=diagnosis+"\n\n";
        s+="CLINICAL NOTES\n";
        s+=clinicalNotes+"\n\n";
        s+="PRESCRIPTION\n";
        s+=prescription;
        return s;
    }

    public LocalDate getDate() {
        return date;
    }
}
