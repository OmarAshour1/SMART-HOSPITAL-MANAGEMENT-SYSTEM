package model.Connections;

import com.fasterxml.jackson.core.type.TypeReference;
import model.Core.Medication;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class ConnectPharmacy extends Connection<Map<String , Medication>> {

    public ConnectPharmacy  () throws IOException {
        super(Path.of("data","Pharmacy"), "Pharmacy" + ".json", new TypeReference<Map<String , Medication>>(){});
    }

    @Override
    protected Map<String , Medication> defaultValue() {
        return new HashMap<>();
    }

    protected File getFolder() {
        return new File("data/Pharmacy");
    }

}
