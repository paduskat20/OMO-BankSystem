package Account;

import Account.Adapter.AccountAdapter;
import Account.CheckingAccount.CheckingAccount;
import Account.SavingAccount.AccountType;
import Account.SavingAccount.SavingAccount;
import Currency.CurrencyType;
import MyGenerator.IdGenerator;
import Transaction.Type.AtmTransaction;
import Transaction.Type.PaymentTransaction;
import Transaction.Type.TransferTransaction;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import javax.validation.constraints.Pattern;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = CheckingAccount.class, name = "CHECKING"),
        @JsonSubTypes.Type(value = SavingAccount.class, name = "SAVINGS")
})

public abstract class Account {

    private IdGenerator idGenerator = IdGenerator.getInstance();
    protected Integer Id;
    protected AccountType type; // Используем enum вместо строки
    @Pattern(regexp = "\\d{10}", message = "Account number must consist of 10 digits")
    protected String accountNumber;

    protected LocalDateTime openingTime;
    protected LocalDateTime closingDate;
    protected boolean isDisabled;
    protected int owner;
    @JsonIgnore
    protected AccountAdapter processes;
    protected BigDecimal balance;
    protected CurrencyType currencyType;

    public Account(AccountType type, String accountNumber, LocalDateTime openingTime, LocalDateTime closingDate, int owner, CurrencyType currencyType) {
        this.Id = idGenerator.generateId();
        this.type = type;
        this.accountNumber = accountNumber;
        this.openingTime = openingTime;
        this.closingDate = closingDate;
        this.isDisabled = false;
        this.owner = owner;
        this.balance = BigDecimal.valueOf(0.0);
        this.currencyType = currencyType;
    }

    public Account() {}

    public void deposit(BigDecimal amount) {
        processes.deposit(amount);
    }

    public void withdraw(BigDecimal amount) {
        processes.withdraw(amount);
    }

    public void freeze() {
        processes.freeze();
    }

    public void unfreeze() {
        processes.unfreeze();
    }

    public void setAdapter(AccountAdapter state) {
        this.processes = state;
    }

    public void setDisabled(boolean disabled) {
        isDisabled = disabled;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public int getOwner() {
        return owner;
    }

    public boolean isDisabled() {
        return isDisabled;
    }

    public CurrencyType getCurrencyType() {
        return currencyType;
    }

    public Integer getId() {
        return Id;
    }

    public void setId(Integer id) {
        Id = id;
    }

    public AccountType getType() {
        return type;
    }

    public void setType(AccountType type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "Account{" +
                "type=" + type +
                ", accountNumber='" + accountNumber + '\'' +
                ", openingTime=" + openingTime +
                ", closingDate=" + closingDate +
                ", isDisabled=" + isDisabled +
                ", balance=" + balance +
                ", currencyType=" + currencyType +
                '}';
    }
}
