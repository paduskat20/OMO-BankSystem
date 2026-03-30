package Account.SavingAccount;

import Account.Account;
import Account.Adapter.CheckingAccountAdapter;
import Account.Adapter.SavingsAccountAdapter;
import Currency.CurrencyType;
import Logger.BankLogger;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeName;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@JsonTypeName("SAVINGS")
@JsonIgnoreProperties(ignoreUnknown = true)
public class SavingAccount extends Account {

    private BigDecimal interestRate;
    private BigDecimal interestRateWithWithdraw;
    private int interestCalculationPeriodInDays;
    private boolean wasWithdraw;
    private static final BankLogger logger = BankLogger.getInstance();

    public SavingAccount(AccountType type, String accountNumber, LocalDateTime openingTime, LocalDateTime closingDate, int owner, CurrencyType currencyType,
                         BigDecimal interestRate, BigDecimal interestRateWithWithdraw, int interestCalculationPeriodInDays) {
        super(type, accountNumber, openingTime, closingDate, owner, currencyType);
        this.interestRate = interestRate;
        this.interestRateWithWithdraw = interestRateWithWithdraw;
        this.interestCalculationPeriodInDays = interestCalculationPeriodInDays;
        this.wasWithdraw = false;
    }

    @JsonCreator
    public SavingAccount(
        @JsonProperty("accountNumber") String accountNumber,
        @JsonProperty("owner") int owner,
        @JsonProperty("currencyType") CurrencyType currencyType,
        @JsonProperty("interestRate") BigDecimal interestRate,
        @JsonProperty("interestRateWithWithdraw") BigDecimal interestRateWithWithdraw,
        @JsonProperty("interestCalculationPeriodInDays") int interestCalculationPeriodInDays,
        @JsonProperty("balance") BigDecimal balance) {
            super(AccountType.SAVINGS, accountNumber, LocalDateTime.now(), null, owner, currencyType);
            this.interestRate = interestRate;
            this.interestRateWithWithdraw = interestRateWithWithdraw;
            this.interestCalculationPeriodInDays = interestCalculationPeriodInDays;
            this.wasWithdraw = false;
            setBalance(balance);
        setAdapter(new SavingsAccountAdapter(this));
    }

    public void calculateInterest() {
        BigDecimal currentInterestRate = isWasWithdraw() ? interestRateWithWithdraw : interestRate;
        BigDecimal interest = balance.multiply(currentInterestRate);
        deposit(interest);
        logger.info("Interest has been accrued.");
    }

    public BigDecimal getInterestRate() {
        return interestRate;
    }

    public BigDecimal getInterestRateWithWithdraw() {
        return interestRateWithWithdraw;
    }

    public int getInterestCalculationPeriodInDays() {
        return interestCalculationPeriodInDays;
    }

    public boolean isWasWithdraw() {
        return wasWithdraw;
    }

    public void setWasWithdraw(boolean wasWithdraw) {
        this.wasWithdraw = wasWithdraw;
    }
}
