package Transaction;

import Account.Account;
import Account.CheckingAccount.CheckingAccount;
import Account.SavingAccount.SavingAccount;
import Currency.CurrencyType;
import MyGenerator.IdGenerator;
import Transaction.State.*;
import Transaction.Type.AtmTransaction;
import Transaction.Type.PaymentTransaction;
import Transaction.Type.TransferTransaction;
import Transaction.Visitor.TransactionVisitor;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import service.AccountService;
import service.TransactionDTO;
import service.TransactionService;
import MyGenerator.IdGenerator;

import java.math.BigDecimal;
import java.time.LocalDate;
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "transactionType")
@JsonSubTypes({
        @JsonSubTypes.Type(value = AtmTransaction.class, name = "ATM"),
        @JsonSubTypes.Type(value = PaymentTransaction.class, name = "PAYMENT"),
        @JsonSubTypes.Type(value = TransferTransaction.class, name = "TRANSFER")
})

public abstract class Transaction {

    private IdGenerator idGenerator = IdGenerator.getInstance();

    protected Integer Id;
    private LocalDate CreationDate;
    private LocalDate EffectiveDate;
    private BigDecimal amount;
    private String description;
    private String senderAccountNumber;
    protected String recipientAccountNumber;

    private TransactionStatus status;
    @JsonIgnore
    private TransactionState currentState;

    private CurrencyType currencyType;
    private TransactionType transactionType;
    private int owner;
    private boolean isReadyToPay;
    private TransactionKind transactionKind;


    public Transaction(String senderAccountNumber, String recipientAccountNumber, BigDecimal amount, CurrencyType currencyType, TransactionType transactionType, String description) {
        this.Id = idGenerator.generateId();
        this.senderAccountNumber = senderAccountNumber;
        this.recipientAccountNumber = recipientAccountNumber;
        this.amount = amount;
        this.currencyType = currencyType;
        this.transactionType = transactionType;
        this.isReadyToPay = false;
        this.CreationDate = LocalDate.now();
        this.description = description;

    }

    public Transaction(String senderAccountNumber, String recipientAccountNumber, BigDecimal amount, CurrencyType currencyType, TransactionType transactionType, String description, LocalDate EffectiveDate) {

        this.senderAccountNumber = senderAccountNumber;
        this.recipientAccountNumber = recipientAccountNumber;
        this.amount = amount;
        this.currencyType = currencyType;
        this.transactionType = transactionType;
        this.EffectiveDate = EffectiveDate;
        this.isReadyToPay = false;
        this.CreationDate = LocalDate.now();
        this.description = description;

    }
    public Transaction(){}

    public void stateProcess() {
        currentState.process(this);
    }

    //Template method
    public final void execute(TransactionVisitor visitor, AccountService accountService, TransactionService transactionService) {
        preProcess(accountService);
        process(visitor, transactionService, accountService);

    }


    protected void preProcess(AccountService accountService) {
        Account senderAccount = accountService.getAccountByAccountNumber(senderAccountNumber);
        BigDecimal amountForSenderWithdraw = currencyType.exchangeCurrency(currencyType, senderAccount.getCurrencyType(), amount);
        senderAccount.withdraw(amountForSenderWithdraw);
        accountService.updateAccount(senderAccount.getId(), senderAccount);

    }

    protected abstract void process(TransactionVisitor visitor, TransactionService transactionService, AccountService accountService);


    private void setState(TransactionState state) {
        this.currentState = state;
    }

    public void setStatus(TransactionStatus status) {
        this.status = status;
        switch (status) {
            case PENDING -> setState(new PendingState());
            case FAILED -> setState(new FailedState());
            case CANCELLED -> setState(new CancelledState());
            case SUCCESSFULLY_COMPLETED -> setState(new SuccessfullyCompletedState());
        }

    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType;
    }


    public int getOwner() {
        return owner;
    }

    public boolean isReadyToPay() {
        return isReadyToPay;
    }

    public void setReadyToPay(boolean readyToPay) {
        isReadyToPay = readyToPay;
    }

    public LocalDate getEffectiveDate() {
        return EffectiveDate;
    }


    public void setEffectiveDate(LocalDate effectiveDate) {
        EffectiveDate = effectiveDate;
    }

    public String getSenderAccountNumber() {
        return senderAccountNumber;
    }

    public String getRecipientAccountNumber() {
        return recipientAccountNumber;
    }

    public CurrencyType getCurrencyType() {
        return currencyType;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setTransactionKind(TransactionKind transactionKind) {
        this.transactionKind = transactionKind;
    }

    public TransactionKind getTransactionKind() {
        return transactionKind;
    }

    public void setOwner(int owner) {
        this.owner = owner;
    }

    public Integer getId() {
        return Id;
    }

    public LocalDate getCreationDate() {
        return CreationDate;
    }

    public String getDescription() {
        return description;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public TransactionState getCurrentState() {
        return currentState;
    }

    public void setCreationDate(LocalDate creationDate) {
        CreationDate = creationDate;
    }

    public Transaction copyTransactionForRecipient() {
        Transaction transaction = new TransactionDTO(senderAccountNumber, recipientAccountNumber, amount, currencyType, transactionType, description, EffectiveDate).toTransaction();
        transaction.setStatus(TransactionStatus.SUCCESSFULLY_COMPLETED);
        transaction.setReadyToPay(true);
        transaction.setTransactionKind(this.getTransactionKind());
        return  transaction;}

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public void setId(Integer id) {
        Id = id;
    }
}
