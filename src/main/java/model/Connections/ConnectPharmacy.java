package model.Connections;

import com.fasterxml.jackson.core.type.TypeReference;
import model.Builders.PatientBuilder;
import model.Core.Prescription;
import model.People.Patient;

import java.io.IOException;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class ConnectPharmacy extends Connection<Map<String , Prescription>> {

    public ConnectPharmacy  () throws IOException {
        super(Path.of("data"), "Pharmacy" + ".json", new TypeReference<Map<String , Prescription>>(){});

    }
    @Override
    protected Map<String , Prescription> defaultValue() {
        return new HashMap<>();
    }

}
