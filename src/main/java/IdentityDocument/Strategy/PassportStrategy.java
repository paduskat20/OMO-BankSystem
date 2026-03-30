package IdentityDocument.Strategy;

import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import java.time.LocalDate;

public class PassportStrategy implements IdentityDocumentStrategy {
    private final String number;
    private final LocalDate validFrom;
    private final LocalDate validTo;
    private final String countryCode;
    private final String visa;

    public PassportStrategy(String number, LocalDate validFrom, LocalDate validTo, String countryCode, String visa) {
        this.number = number;
        this.validFrom = validFrom;
        this.validTo = validTo;
        this.countryCode = countryCode;
        this.visa = visa;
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

    public String getCountryCode() {
        return countryCode;
    }

    @Override
    public String getClientDocInfo() {
        return "PassportStrategy{" +
                "number='" + number + '\'' +
                ", validFrom=" + validFrom +
                ", validTo=" + validTo +
                ", countryCode='" + countryCode + '\'' +
                ", visa number='" + visa + '\'' +
                '}';
    }
}