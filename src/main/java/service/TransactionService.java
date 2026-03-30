package service;

import Account.Account;
import Account.CheckingAccount.CheckingAccount;
import Account.SavingAccount.AccountType;
import Transaction.Transaction;
import dao.AccountDao;
import dao.TransactionDao;
import Transaction.TransactionKind;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


public class TransactionService {
    private TransactionDao transactionDao;

    private AccountService accountService;

    public TransactionService(TransactionDao transactionDao, AccountService accountService) {
        this.transactionDao = transactionDao;
        this.accountService = accountService;
    }

    public void createTransaction(Transaction transaction) {
        transactionDao.create(transaction);
    }

    public Transaction getTransactionById(int id) {
        return transactionDao.read(id);
    }

    public List<Transaction> getAllTransactions() {
        return transactionDao.readAll();
    }

    public List<Transaction> getTransactionsByOwner(int ownerId) {
        return transactionDao.findByOwner(ownerId);
    }

    public void updateTransaction(int id, Transaction updatedTransaction) {
        transactionDao.update(id, updatedTransaction);
    }

    public void deleteTransaction(int id) {
        transactionDao.delete(id);
    }

    public void settingTransactionKind(Transaction transaction) {
        Account senderAccount = accountService.getAccountByAccountNumber(transaction.getSenderAccountNumber());
        if (senderAccount.getType().equals(AccountType.CHECKING)) {
            CheckingAccount account = (CheckingAccount) senderAccount;
            if (account.isCredit()) {
                transaction.setTransactionKind(TransactionKind.CREDIT);
            } else {
                transaction.setTransactionKind(TransactionKind.DEBIT);
            }
        } else if (senderAccount.getType().equals(AccountType.SAVINGS)) {
            transaction.setTransactionKind(TransactionKind.DEBIT);
        }
    }
    public List<Transaction> getTransactionsByDate(int ownerId, LocalDate startDate, LocalDate endDate) {
        List<Transaction> transactionsByOwner = getTransactionsByOwner(ownerId);

        return transactionsByOwner.stream()
                .filter(transaction -> transaction.getCreationDate().isAfter(startDate)
                        && transaction.getCreationDate().isBefore(endDate))
                .collect(Collectors.toList());
    }



}
