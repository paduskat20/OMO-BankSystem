package IdentityDocument.Strategy;


import java.time.LocalDate;

public class IdentityCardStrategy implements IdentityDocumentStrategy {

    private final String number;
    private final LocalDate validFrom;
    private final LocalDate validTo;
    private final String personalNumber;//rodne cislo
    public IdentityCardStrategy(String number,LocalDate validFrom, LocalDate validTo, String personalNumber ){
        this.number = number;
        this.validFrom = validFrom;
        this.validTo = validTo;
        this.personalNumber = personalNumber;
    }

    @Override
    public String getNumber() {
        return number;
    }

    @Override
    public LocalDate getValidFrom() {
        return validFrom;
    }
    @Override
    public LocalDate getValidTo() {
        return validTo;
    }
    public String getPersonalNumber() {
        return personalNumber;
    }
    @Override
    public String getClientDocInfo() {
        return "IdentityCardStrategy{" +
                "number='" + number + '\'' +
                ", validFrom=" + validFrom +
                ", validTo=" + validTo +
                ", personalNumber='" + personalNumber + '\'' +
                '}';
    }
}