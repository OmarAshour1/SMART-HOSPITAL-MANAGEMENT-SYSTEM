package model.Connections;

import com.fasterxml.jackson.core.type.TypeReference;
import model.Core.Medication;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class ConnectMedication extends Connection<Map<Medication,Integer>>{

    public ConnectMedication  (String Name) throws IOException {
        super(Path.of("data","Medication"), Name + ".json", new TypeReference<Map<Medication , Integer>>(){});
    }

    @Override
    protected Map<Medication , Integer> defaultValue() {
        return new HashMap<>();
    }

    protected File getFolder() {
        return new File("data/Medication");
    }

}
