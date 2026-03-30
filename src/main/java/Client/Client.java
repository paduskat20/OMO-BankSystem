package Client;

import IdentityDocument.*;
import Logger.BankLogger;
import MyGenerator.IdGenerator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import MyGenerator.IdGenerator;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class Client {

    private IdGenerator idGenerator = IdGenerator.getInstance();
    @JsonProperty("id")
    private Integer Id;
    private String firstName;
    private String lastName;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")

    private LocalDate birthDate;
    private String email;
    private String mobile;
    private String password;
    @JsonIgnore
    private List<IdentityDocument> identityDocuments;


    public Client( String firstName, String lastName, LocalDate birthDate, String email, String mobile, String password) {
        this.Id = idGenerator.generateId();
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
        this.email = email;
        this.mobile = mobile;
        this.password = password;
        validateClientData();
    }

    public Client(){}
    private void validateClientData() {
        validateAge(birthDate);
        validateEmail(email);
        validateMobile(mobile);
    }

    private void validateAge(LocalDate birthDate) {
        LocalDate today = LocalDate.now();
        LocalDate age18 = today.minusYears(18);
        if (birthDate.isAfter(age18) || birthDate.equals(age18)) {
            throw new IllegalArgumentException("Person must be over 18 years old.");
        }
    }

    private void validateEmail(String email) {
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        if (!Pattern.matches(emailRegex, email)) {
            throw new IllegalArgumentException("Invalid email format.");
        }
    }

    private void validateMobile(String mobile) {
        if (mobile.length() != 10) {
            throw new IllegalArgumentException("Mobile number must be 10 digits.");
        }
    }
    public int getId() {
        return Id;
    }
    public String getFirstName() {
        return firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public LocalDate getBirthDate() {
        return birthDate;
    }
    public String getEmail() {
        return email;
    }
    public String getMobile() {
        return mobile;
    }

    @Override
    public String toString() {
        return
                "Name='" + firstName + '\'' +
                ", Surname'" + lastName + '\'' +
                ", birth date=" + birthDate +
                ", email='" + email + '\'' +
                ", mobile='" + mobile + '\'' +
                '}';
    }
    @JsonIgnore
    public List<IdentityDocument> getIdentityDocuments() {
        return new ArrayList<IdentityDocument>(identityDocuments);
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    @JsonIgnore
    public void setIdentityDocuments(List<IdentityDocument> identityDocuments) {
        this.identityDocuments = identityDocuments;
    }

    public void setId(Integer id) {
        Id = id;
    }
}
