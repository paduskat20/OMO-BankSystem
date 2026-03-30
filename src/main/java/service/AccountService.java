package service;

import Account.CheckingAccount.CheckingAccount;
import Account.SavingAccount.AccountType;
import Account.SavingAccount.SavingAccount;
import IdentityDocument.IdentityDocument;
import Logger.BankLogger;
import Transaction.*;
import dao.AccountDao;
import Account.Account;
import dao.IdentityDocumentDao;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;


public class AccountService {
    private final AccountDao accountDao;
    private static final BankLogger logger = BankLogger.getInstance();

    public AccountService(AccountDao accountDao) {
        this.accountDao = accountDao;
    }


    public void createAccount(Account account) {
        accountDao.create(account);
        logger.info("Account was added to bank system successfully");
    }

    public Account getAccountById(int id) {
        return accountDao.read(id);
    }

    public List<Account> getAllAccounts() {
        return accountDao.getAllAccounts();
    }


    public Account getAccountByAccountNumber(String accountNumber) {
        return accountDao.findByAccountNumber(accountNumber);
    }

    public List<Account> getAccountsByOwnerId(int ownerId) {
        return accountDao.findByOwner(ownerId);
    }

    public void updateAccount(int id, Account updatedAccount) {
        accountDao.update(id, updatedAccount);
    }

    public void deleteAccount(int id) {
        accountDao.delete(id);
    }

    public boolean doesAccountExist(String accountNumber) {

        if (accountNumber == "ATM") {
            return true;
        }
        return getAllAccounts().stream()
                .filter(account -> !account.isDisabled())
                .anyMatch(account -> account.getAccountNumber().equals(accountNumber));
    }

    public boolean enoughMoney(Transaction transaction) {
        Account senderAccount = getAccountByAccountNumber(transaction.getSenderAccountNumber());
        BigDecimal amountForSenderWithdraw = transaction.getCurrencyType().exchangeCurrency(transaction.getCurrencyType(), senderAccount.getCurrencyType(), transaction.getAmount());
        if (transaction.getTransactionKind() == TransactionKind.CREDIT) {
            Account account = senderAccount;
            return ((CheckingAccount) account).getCreditLimit().compareTo(account.getBalance().subtract(amountForSenderWithdraw)) >= 0;
        } else if (transaction.getTransactionKind() == TransactionKind.DEBIT) {
            return senderAccount.getBalance().compareTo(amountForSenderWithdraw) >= 0;
        }
        logger.error("Not enough money for the transaction.", new RuntimeException("Not enough money"));
        return false;
    }



    public List<SavingAccount> getSavingAccounts() {
        return null;
//                getAllAccounts().stream()
//                .filter(account -> account.getType().equals(AccountType.SAVINGS)
//                .map(account -> (SavingAccount) account)
//                .collect(Collectors.toList());
    }
    public boolean isAccountAvailable(String accountNumber, int clientID) {
        return getAccountsByOwnerId(clientID).stream()
                .filter(account -> !account.isDisabled())
                .anyMatch(account -> account.getAccountNumber().equals(accountNumber));
    }

}
