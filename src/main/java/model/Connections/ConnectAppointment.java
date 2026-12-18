package model.Connections;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import model.PatientsFlow.Appointment;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;


public class ConnectAppointment {

        private  Path DataBase;
        private final ObjectMapper mapper;


        public ConnectAppointment  (String s) throws IOException{

                Path path;

                path =Path.of("data","Appointment");

                this.DataBase=path.resolve(s);

                this.mapper = new ObjectMapper()
                        .registerModule(new JavaTimeModule())
                        .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)
                        .enable(SerializationFeature.INDENT_OUTPUT)
                        .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);

                if(Files.notExists(DataBase)){
                        write(new ArrayList<>());
                }

        }

        public ArrayList<Appointment> read() throws IOException {

                if (Files.notExists(DataBase) || Files.size(DataBase) == 0) {
                        return new ArrayList<Appointment>();
                }
                return mapper.readValue(DataBase.toFile(), new TypeReference<ArrayList<Appointment>>() {});
        }

        public void write(ArrayList<Appointment>appointments)throws IOException{

                Files.createDirectories(DataBase.getParent());

                mapper.writerFor(new TypeReference<ArrayList<Appointment>>(){}).writeValue(this.DataBase.toFile(),appointments);
        }
}
