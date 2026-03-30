package service;

import Currency.CurrencyType;
import Transaction.Transaction;
import Transaction.TransactionType;
import Transaction.Type.AtmTransaction;
import Transaction.Type.PaymentTransaction;
import Transaction.Type.TransferTransaction;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TransactionDTO {
    private String senderAccountNumber;
    private String recipientAccountNumber;
    private BigDecimal amount;
    private CurrencyType currencyType;
    private TransactionType transactionType;
    private String description;
    private LocalDate effectiveDate;



    public TransactionDTO(String senderAccountNumber, String recipientAccountNumber, BigDecimal amount, CurrencyType currencyType, TransactionType transactionType, String description) {
        this.senderAccountNumber = senderAccountNumber;
        this.recipientAccountNumber = recipientAccountNumber;
        this.amount = amount;
        this.currencyType = currencyType;
        this.transactionType = transactionType;
        this.description = description;
    }

    public TransactionDTO(String senderAccountNumber, String recipientAccountNumber, BigDecimal amount, CurrencyType currencyType, TransactionType transactionType, String description, LocalDate effectiveDate) {
        this.senderAccountNumber = senderAccountNumber;
        this.recipientAccountNumber = recipientAccountNumber;
        this.amount = amount;
        this.currencyType = currencyType;
        this.transactionType = transactionType;
        this.description = description;
        this.effectiveDate = effectiveDate;
    }


    public Transaction toTransaction() {

            return switch (transactionType) {
                case ATM -> new AtmTransaction(senderAccountNumber, recipientAccountNumber, amount, currencyType, description, effectiveDate, null);
                case TRANSFER -> new TransferTransaction(senderAccountNumber, recipientAccountNumber, amount, currencyType, description, effectiveDate, null);
                case PAYMENT -> new PaymentTransaction(senderAccountNumber, recipientAccountNumber, amount, currencyType, description, effectiveDate, null);
                default -> new PaymentTransaction(senderAccountNumber, recipientAccountNumber, amount, currencyType, description, effectiveDate, null);
            };
    }
}
