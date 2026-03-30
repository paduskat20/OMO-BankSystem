package Account.CheckingAccount;

import Account.Account;
import Currency.CurrencyType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface CheckingAccountFactory {
    Account createCheckingAccount(String accountNumber, LocalDateTime openingTime, LocalDateTime closingDate, int owner, CurrencyType currencyType, BigDecimal creditLimit);

}
