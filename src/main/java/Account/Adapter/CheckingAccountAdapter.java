package Account.Adapter;

import Account.Account;
import Account.CheckingAccount.CheckingAccount;
import Logger.BankLogger;

import java.math.BigDecimal;


public class CheckingAccountAdapter implements AccountAdapter {
    private CheckingAccount account;
    private static final BankLogger logger = BankLogger.getInstance();
    public CheckingAccountAdapter(Account account) {
        this.account = (CheckingAccount) account;
    }

    @Override
    public void deposit(BigDecimal amount) {
        account.setBalance(account.getBalance().add(amount));
        logger.info("Money came");

    }

    @Override
    public void withdraw(BigDecimal amount) {


        if (isWithdrawAvailable(amount)) {
            account.setBalance(account.getBalance().subtract(amount));
        } else {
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

    private boolean isWithdrawAvailable(BigDecimal amount) {
        if (account.isCredit()) {
            return account.getCreditLimit().compareTo(account.getBalance().subtract(amount))>=0;
        } else {
            return account.getBalance().compareTo(amount) >= 0;
        }
    }

}
