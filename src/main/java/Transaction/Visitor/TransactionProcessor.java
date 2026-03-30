package Transaction.Visitor;

import Account.Account;
import Transaction.State.TransactionStatus;
import Transaction.Transaction;
import Transaction.Type.AtmTransaction;
import Transaction.Type.PaymentTransaction;
import Transaction.Type.TransferTransaction;
import service.AccountService;
import service.TransactionService;

import java.time.LocalDate;

public class TransactionProcessor implements TransactionVisitor {
    @Override
    public void visit(AtmTransaction transaction, TransactionService transactionService, AccountService accountService) {
        transaction.setOwner(ownerForTransaction(transaction.getSenderAccountNumber(), accountService));
        transaction.setStatus(TransactionStatus.SUCCESSFULLY_COMPLETED);
        transactionService.createTransaction(transaction);





    }

    @Override
    public void visit(PaymentTransaction transaction,TransactionService transactionService, AccountService accountService) {

        transaction.setOwner(ownerForTransaction(transaction.getSenderAccountNumber(), accountService));
        transaction.setStatus(TransactionStatus.SUCCESSFULLY_COMPLETED);

        transactionService.createTransaction(transaction);
        createTransactionForRecipient(transaction, accountService, transactionService);


    }

    @Override
    public void visit(TransferTransaction transaction,TransactionService transactionService, AccountService accountService) {

        transaction.setOwner(ownerForTransaction(transaction.getSenderAccountNumber(), accountService));
        transaction.setStatus(TransactionStatus.SUCCESSFULLY_COMPLETED);

        transactionService.createTransaction(transaction);
        createTransactionForRecipient(transaction, accountService, transactionService);


    }

    private int ownerForTransaction(String accountNumber, AccountService accountService) {
        return accountService.getAccountByAccountNumber(accountNumber).getOwner();
    }
    private void createTransactionForRecipient(Transaction transaction, AccountService accountService, TransactionService transactionService){
        Transaction transactionForRecipient = transaction.copyTransactionForRecipient();
        transactionForRecipient.setCreationDate(LocalDate.now());
        transactionForRecipient.setOwner(ownerForTransaction(transactionForRecipient.getRecipientAccountNumber(),accountService));

        Account recipientAccount = accountService.getAccountByAccountNumber(transaction.getRecipientAccountNumber());
        recipientAccount.deposit(recipientAccount.getCurrencyType().exchangeCurrency(transaction.getCurrencyType(), recipientAccount.getCurrencyType(), transaction.getAmount()));
        accountService.updateAccount(recipientAccount.getId(), recipientAccount);
        transactionService.createTransaction(transactionForRecipient);



    }


}

