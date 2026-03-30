package Account.CheckingAccount;

import Account.Account;
import Account.Adapter.CheckingAccountAdapter;
import Account.SavingAccount.AccountType;
import Currency.CurrencyType;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeName;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@JsonTypeName("CHECKING")
@JsonIgnoreProperties(ignoreUnknown = true)
public class CheckingAccount extends Account {

    private boolean isCredit;
    private BigDecimal creditLimit;


    public CheckingAccount(AccountType type, String accountNumber, LocalDateTime openingTime, LocalDateTime closingDate, int owner, CurrencyType currencyType, BigDecimal creditLimit) {
        super(type, accountNumber, openingTime, closingDate, owner, currencyType);
        this.creditLimit = creditLimit.abs();
        setCredit();
    }

    @JsonCreator
    public CheckingAccount(
            @JsonProperty("accountNumber") String accountNumber,
            @JsonProperty("owner") int owner,
            @JsonProperty("currencyType") CurrencyType currencyType,
            @JsonProperty("creditLimit") BigDecimal creditLimit,
            @JsonProperty("balance") BigDecimal balance) {
        super(AccountType.CHECKING, accountNumber, LocalDateTime.now(), null, owner, currencyType);
        this.creditLimit = creditLimit.abs();
        setBalance(balance);
        setCredit();
        setAdapter(new CheckingAccountAdapter(this));
    }
    public void setCreditLimit(BigDecimal creditLimit) {
        if (creditLimit.compareTo(BigDecimal.ZERO) == 0) {
            if (balance.compareTo(BigDecimal.ZERO) >= 0) {
                this.creditLimit = creditLimit.abs();
                setCredit();
            } else {
                throw new RuntimeException("You can not set account to debit");
            }
        } else {
            this.creditLimit = creditLimit.abs();
            setCredit();
        }
    }

    private void setCredit() {
        isCredit = creditLimit.compareTo(BigDecimal.ZERO) != 0;
    }

    public boolean isCredit() {
        return isCredit;
    }

    public BigDecimal getCreditLimit() {
        return creditLimit;
    }
}
