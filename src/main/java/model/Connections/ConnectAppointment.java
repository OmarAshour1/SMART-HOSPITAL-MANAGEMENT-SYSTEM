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


public class ConnectAppointment extends Connection<ArrayList<Appointment>> {


        public ConnectAppointment  (String AppointmentsDay) throws IOException{

                super(Path.of("data", "Appointments"), AppointmentsDay + ".jason",
                        new TypeReference<ArrayList<Appointment>>() {
                });

        }

        protected  ArrayList<Appointment> defaultValue(){
                return new ArrayList<Appointment>();
        };
}
