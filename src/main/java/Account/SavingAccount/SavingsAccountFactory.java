package Account.SavingAccount;

import Account.Account;
import Currency.CurrencyType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface SavingsAccountFactory {
    Account createSavingsAccount(String accountNumber, LocalDateTime openingTime, LocalDateTime closingDate, int owner, CurrencyType currencyType,
                                 BigDecimal interestRate, BigDecimal interestRateWithWithdraw, int interestCalculationPeriodInDays);

}
