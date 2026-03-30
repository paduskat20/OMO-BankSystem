package Transaction.Type;

import Currency.CurrencyType;
import Logger.BankLogger;
import MyGenerator.IdGenerator;
import Transaction.*;
import Transaction.State.TransactionStatus;
import Transaction.Visitor.TransactionVisitor;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeName;
import service.AccountService;
import service.TransactionService;

import java.math.BigDecimal;
import java.time.LocalDate;
@JsonTypeName("TRANSFER")
@JsonIgnoreProperties(ignoreUnknown = true)
public class TransferTransaction extends Transaction {
    private IdGenerator idGenerator = IdGenerator.getInstance();
    private static final BankLogger logger = BankLogger.getInstance();

    public TransferTransaction(String senderAccountNumber, String recipientAccountNumber, BigDecimal amount, CurrencyType currencyType, TransactionType transactionType, String description) {
        super(senderAccountNumber, recipientAccountNumber, amount, currencyType, transactionType, description);


    }
    public TransferTransaction(){}

    public TransferTransaction(String senderAccountNumber, String recipientAccountNumber, BigDecimal amount, CurrencyType currencyType, TransactionType transactionType, String description, LocalDate EffectiveDate) {
        super(senderAccountNumber, recipientAccountNumber, amount, currencyType, transactionType, description, EffectiveDate);

    }
//    @JsonCreator
//    public TransferTransaction(
//            @JsonProperty("senderAccountNumber") String senderAccountNumber,
//            @JsonProperty("recipientAccountNumber") String recipientAccountNumber,
//            @JsonProperty("amount") BigDecimal amount,
//            @JsonProperty("currencyType") CurrencyType currencyType,
//            @JsonProperty("description") String description) {
//        super(senderAccountNumber, recipientAccountNumber, amount, currencyType, TransactionType.TRANSFER, description);
//    }

    @JsonCreator
    public TransferTransaction(
            @JsonProperty("senderAccountNumber") String senderAccountNumber,
            @JsonProperty("recipientAccountNumber") String recipientAccountNumber,
            @JsonProperty("amount") BigDecimal amount,
            @JsonProperty("currencyType") CurrencyType currencyType,
            @JsonProperty("description") String description,
            @JsonProperty("EffectiveDate") LocalDate EffectiveDate,
            @JsonProperty("status") TransactionStatus transactionStatus) {
        super(senderAccountNumber, recipientAccountNumber, amount, currencyType, TransactionType.TRANSFER, description, EffectiveDate);
        this.setId(idGenerator.generateId());
        this.setStatus(transactionStatus != null ? transactionStatus : TransactionStatus.PENDING);
    }


    @Override
    protected void process(TransactionVisitor visitor, TransactionService transactionService, AccountService accountService) {
        visitor.visit(this,transactionService, accountService);
        stateProcess();
        logger.info("Transfer was successfully completed");

    }
}
