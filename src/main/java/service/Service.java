package service;

import Account.Account;
import Account.CheckingAccount.CheckingAccount;
import Client.Client;
import Logger.BankLogger;
import Transaction.State.TransactionStatus;
import Transaction.Transaction;
import Transaction.Visitor.TransactionProcessor;
import dao.AccountDao;
import dao.ClientDao;
import dao.TransactionDao;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class Service {
    private static final BankLogger logger = BankLogger.getInstance();
    private ClientService clientService;
    private String email;
    private TransactionService transactionService;
    private AccountService accountService = new AccountService(new AccountDao());
    private Client currentClient;


    public Service(String email) {
        this.clientService = new ClientService(new ClientDao(), accountService);
        this.email = email;
        this.transactionService = new TransactionService(new TransactionDao(), accountService);
        currentClient = clientService.getClientByEmail(email);
    }


    public String clientInfo() {
        return currentClient.toString();
    }

    public String identityDocumentInfo() {
        return clientService.getIdentityDocumentService().getIdentityDocumentsByOwner(currentClient.getId())
                .stream()
                .map(identityDocument -> identityDocument.getStrategy().getClientDocInfo())
                .collect(Collectors.joining("\n"));
    }

    public String clientsAccountsInfo() {
        return accountService.getAccountsByOwnerId(currentClient.getId())
                .stream()
                .map(Account::toString)
                .collect(Collectors.joining("\n"));
    }

    public String clientsAccountInfoByAccountNumber(String accountNumber) {
        for (Account account : accountService.getAccountsByOwnerId(currentClient.getId())) {
            if (accountNumber == account.getAccountNumber()) {
                return account.toString();
            }
        }
        throw new IllegalArgumentException("Account with id " + accountNumber + " not found");
    }

    public void settingCreditLimit(BigDecimal creditLimit, String accountNumber) {
        Account account = accountService.getAccountByAccountNumber(accountNumber);
        if (accountService.isAccountAvailable(accountNumber, currentClient.getId())
               // && account.getType() == CheckingAccount.class.getTypeName()
                && ((CheckingAccount) account).getCreditLimit().compareTo(BigDecimal.ZERO) == 0) {
            ((CheckingAccount) account).setCreditLimit(creditLimit);
            accountService.updateAccount(account.getId(), account);

        }else{
            System.out.println("You can not set credit limit to this account");

        }


    }

    public void resetPassword(String oldPassword, String newPassword) {
        if(oldPassword.equals(currentClient.getPassword())){
            currentClient.setPassword(newPassword);
            clientService.updateClient(currentClient.getId(), currentClient);
        }else{
            System.out.println("Check your old password");
        }
    }

    public List<Transaction> clientsTransactionsForPeriod(LocalDate startDate, LocalDate endDate) {
        List<Transaction> transactions = transactionService.getTransactionsByDate(currentClient.getId(), startDate, endDate);
        if(!transactions.isEmpty()){
            return transactions ;
        }
        System.out.println("You have no transactions for this period");
        return null;
    }

    public void newTransaction(TransactionDTO dto) {
        Transaction transaction = dto.toTransaction();
        newTransactionProcess(transaction);
    }


    private void newTransactionProcess(Transaction transaction) {
        if (isValidTransaction(transaction)) {
            transaction.setStatus(TransactionStatus.PENDING);
            transactionService.settingTransactionKind(transaction);

            if (accountService.enoughMoney(transaction)) {
                transaction.stateProcess();
                if (transaction.isReadyToPay()) {
                    transaction.execute(new TransactionProcessor(), accountService, transactionService);
                } else {
                    transaction.setOwner(currentClient.getId());
                    transactionService.createTransaction(transaction);
                    logger.info("Transaction is waiting for Effective date == now");
                }
            } else {
                handleInsufficientFunds(transaction);
            }
        } else {
            handleInvalidTransaction(transaction);
        }
    }

    private boolean isValidTransaction(Transaction transaction) {
        return !transaction.getSenderAccountNumber().equals(transaction.getRecipientAccountNumber())
                && transaction.getAmount().compareTo(BigDecimal.ZERO) > 0
                && accountService.isAccountAvailable(transaction.getSenderAccountNumber(), currentClient.getId())
                && accountService.doesAccountExist(transaction.getRecipientAccountNumber());
    }

    private void handleInsufficientFunds(Transaction transaction) {
        transaction.setStatus(TransactionStatus.CANCELLED);
        transaction.stateProcess();
        transaction.setOwner(currentClient.getId());
        transactionService.createTransaction(transaction);
        transaction.stateProcess();
    }

    private void handleInvalidTransaction(Transaction transaction) {
        transaction.setStatus(TransactionStatus.FAILED);
        transaction.stateProcess();
        logger.info("Transaction was failed");
    }

}
