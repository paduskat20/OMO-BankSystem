package Account.Adapter;

import Account.Account;
import Account.SavingAccount.SavingAccount;
import Logger.BankLogger;

import java.math.BigDecimal;

public class SavingsAccountAdapter implements AccountAdapter {
    private SavingAccount account;
    private static final BankLogger logger = BankLogger.getInstance();

    public SavingsAccountAdapter(Account account) {
        this.account = (SavingAccount) account;
    }

    @Override
    public void deposit(BigDecimal amount) {
        account.setBalance(account.getBalance().add(amount));
    }

    @Override
    public void withdraw(BigDecimal amount) {
        if(account.getBalance().compareTo(amount) >= 0){
            account.setBalance(account.getBalance().subtract(amount));
            account.setWasWithdraw(true);
        }else{
            logger.error("Account is blocked.", new IllegalStateException("Withdraw is not available."));
        }
    }

    @Override
    public void freeze() {
        account.setDisabled(true);
        logger.info("Account was blocked");
    }

    @Override
    public void unfreeze() {
        account.setDisabled(false);
        logger.info("Account was unblocked");
    }
}
