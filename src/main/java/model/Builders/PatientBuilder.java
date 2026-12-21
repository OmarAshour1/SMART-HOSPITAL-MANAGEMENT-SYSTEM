
package model.Builders;
import model.People.Patient;
import java.time.LocalDate;
public class PatientBuilder {

    private String name;
    private String phone;
    private String address;
    private LocalDate dateOfBirth;
    private String emergencyContact;

    public PatientBuilder setName(String name) {
        this.name = name;
        return this;
    }

    public PatientBuilder setPhone(String phone) {
        this.phone = phone;
        return this;
    }

    public PatientBuilder setAddress(String address) {
        this.address = address;
        return this;
    }

    public PatientBuilder setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
        return this;
    }

    public PatientBuilder setEmergencyContact(String emergencyContact) {
        this.emergencyContact = emergencyContact;
        return this;
    }

    public Patient build() {
        return new Patient(
                name,
                phone,
                address,
                dateOfBirth,
                emergencyContact
        );
    }
}
