package Account.SavingAccount;

import Account.Account;
import Account.Adapter.SavingsAccountAdapter;
import Account.CheckingAccount.CheckingAccount;
import Currency.CurrencyType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class SavingAccountFactoryImpl implements SavingsAccountFactory {
    @Override
    public Account createSavingsAccount(String accountNumber, LocalDateTime openingTime, LocalDateTime closingDate, int owner, CurrencyType currencyType,
                                        BigDecimal interestRate, BigDecimal interestRateWithWithdraw, int interestCalculationPeriodInDays) {
        Account savingsAccount = new SavingAccount(AccountType.SAVINGS,  accountNumber, openingTime, closingDate, owner, currencyType, interestRate, interestRateWithWithdraw, interestCalculationPeriodInDays);
        savingsAccount.setAdapter(new SavingsAccountAdapter(savingsAccount));
        return savingsAccount;
    }
}
