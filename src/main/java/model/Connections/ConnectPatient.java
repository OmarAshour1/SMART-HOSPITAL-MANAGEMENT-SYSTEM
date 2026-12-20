package model.Connections;

import com.fasterxml.jackson.core.type.TypeReference;
import model.People.Patient;
import model.Builders.PatientBuilder;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;


public class ConnectPatient extends Connection<Patient> {

    public ConnectPatient  (String patientID) throws IOException {
        super(Path.of("data", "Patients"), patientID + ".json", new TypeReference<Patient>(){});

    }
    @Override
    protected Patient defaultValue() {
        return new PatientBuilder().build();
    }

    @Override
    protected File getFolder() {
        return new File("data/Patients");
    }

}
