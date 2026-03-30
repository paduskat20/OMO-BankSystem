package IdentityDocument.Strategy;

import java.time.LocalDate;

public interface IdentityDocumentStrategy {
    String getNumber();
    LocalDate getValidFrom();
    LocalDate getValidTo();
    // write method here or

    public String getClientDocInfo() ;
}