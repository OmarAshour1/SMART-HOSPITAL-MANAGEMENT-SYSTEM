package model.Connections;

import com.fasterxml.jackson.core.type.TypeReference;
import model.People.Administrator;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;

public class ConnectPharmacist extends Connection<Pharmacist> {
    public ConnectAdministrator(String PharmacistID) throws IOException {
        super(Path.of("data", "Patients"), PharmacistID + ".json", new TypeReference<Pharmacist>(){});

    }

    public ConnectAdministrator(){
        super(new TypeReference<Pharmacist>() {});
    };

    @Override
    protected Pharmacist defaultValue() {
        return null;
    }

    @Override
    protected File getFolder() {
        return new File("data/Pharmacist");
    }
}
