package Account.CheckingAccount;

import Account.Account;
import Account.Adapter.CheckingAccountAdapter;
import Account.SavingAccount.AccountType;
import Currency.CurrencyType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class CheckingAccountFactoryImpl implements CheckingAccountFactory {
    @Override
    public Account createCheckingAccount(String accountNumber, LocalDateTime openingTime, LocalDateTime closingDate, int owner, CurrencyType currencyType, BigDecimal creditLimit) {
        Account checkingAccount = new CheckingAccount(AccountType.CHECKING, accountNumber, openingTime, closingDate, owner,currencyType, creditLimit);
        checkingAccount.setAdapter(new CheckingAccountAdapter(checkingAccount));
        return checkingAccount;
    }
}
