package IdentityDocument;

import IdentityDocument.Strategy.IdentityCardStrategy;
import IdentityDocument.Strategy.IdentityDocumentStrategy;
import IdentityDocument.Strategy.PassportStrategy;
import MyGenerator.IdGenerator;
import MyGenerator.IdGenerator;
import com.fasterxml.jackson.annotation.JsonIgnore;

import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import java.time.LocalDate;

import static IdentityDocument.IdentityDocumentType.IdentityCard;
import static IdentityDocument.IdentityDocumentType.Passport;

public class IdentityDocument {

    private IdGenerator idGenerator = IdGenerator.getInstance();
    private Integer Id;
    private  String number;
    private  IdentityDocumentType type;
    private  LocalDate validFrom;
    private  LocalDate validTo;
    private String personalNumber;
    private String countryCode;
    private String visa;
    @JsonIgnore
    private IdentityDocumentStrategy ids;
    private int owner;


    public IdentityDocument(String number, LocalDate validFrom, LocalDate validTo, String countryCode, String visa, int owner) {
        this.Id = idGenerator.generateId();
        this.number = number;
        this.validFrom = validFrom;
        this.validTo = validTo;
        this.countryCode = countryCode;
        this.visa = visa;
        this.type = Passport;
        this.owner = owner;


    }

    public IdentityDocument(String number, LocalDate validFrom, LocalDate validTo, String personalNumber, int owner) {
        this.Id = idGenerator.generateId();
        this.number = number;
        this.validFrom = validFrom;
        this.validTo = validTo;
        this.personalNumber = personalNumber;
        this.type = IdentityCard;
        this.owner = owner;

    }
    public IdentityDocument(){

    }


    public IdentityDocumentType getType() {
        return type;
    }

    public LocalDate getValidFrom() {
        return validFrom;
    }

    public LocalDate getValidTo() {
        return validTo;
    }

    @JsonIgnore
    public String getValidInfo() {
        return "Valid from: " + validFrom.toString() + " valid to: " + validTo.toString();
    }



    @JsonIgnore
    public void setStrategy() {
        switch (type) {
            case Passport:
                this.ids = new PassportStrategy(this.number, this.validFrom, this.validTo, this.countryCode, this.visa);
                break;
            case IdentityCard:
                this.ids = new IdentityCardStrategy(this.number, this.validFrom, this.validTo, this.personalNumber);
                break;
        }
    }
    @JsonIgnore
    public IdentityDocumentStrategy getStrategy() {
        if(ids == null){
            setStrategy();
        }
        return ids;
    }



    public int getOwner() {
        return owner;
    }

    public void setOwner(int owner) {
        this.owner = owner;
    }

    public Integer getId() {
        return Id;
    }

    public void setId(Integer id) {
        Id = id;
    }

    public String getNumber() {
        return number;
    }
}
