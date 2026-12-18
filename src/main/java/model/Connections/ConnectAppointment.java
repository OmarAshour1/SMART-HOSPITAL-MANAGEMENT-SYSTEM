package model.Connections;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
public class ConnectAppointment {

        private final Path DataBase;
        private final ObjectMapper mapper;

        private ConnectAppointment (){
                Path path =Path.of("data","Appoinment");
        }
}
