package model.Connections;

import com.fasterxml.jackson.core.type.TypeReference;
import model.PatientsFlow.TimeSlot;
import model.People.Patient;
import model.Builders.PatientBuilder;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


public class ConnectFreeTimeSlots extends Connection<Map<String , ArrayList<TimeSlot>>> {

    public ConnectFreeTimeSlots  (LocalDate date) throws IOException {
        super(Path.of("data", "FreeTimeSlots"), date.toString() + ".json", new TypeReference<Map<String , ArrayList<TimeSlot>>>(){});

    }
    @Override
    protected Map<String , ArrayList<TimeSlot>> defaultValue() {
        Map<String , ArrayList<TimeSlot>> m = new HashMap<>();
        return m;
    }

    protected File getFolder() {
        return new File("data/FreeTimeSlots");
    }

}
