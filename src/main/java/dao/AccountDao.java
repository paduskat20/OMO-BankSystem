package dao;
import Account.Account;

import javax.persistence.NoResultException;
import java.util.ArrayList;
import java.util.List;

public class AccountDao extends BaseDao<Account>{

    public AccountDao() {
        super("src/main/resources/data/accounts.json", Account.class);
    }

    public List<Account> getAllAccounts() {
        return readAll();
    }

    public void createAccount(Account account) {
        if (isAccountNumberUnique(account.getAccountNumber())) {
            create(account);
        } else {
            throw new IllegalArgumentException("Account with number " + account.getAccountNumber() + " already exists");
        }
    }

    private boolean isAccountNumberUnique(String accountNumber) {
        List<Account> existingAccounts = readAll();
        return existingAccounts.stream()
                .noneMatch(account -> account.getAccountNumber().equals(accountNumber));
    }

    public void updateAccount(int id, Account updatedAccount) {
        update(id, updatedAccount);
    }

    public void deleteAccount(int id) {
        delete(id);
    }

    public Account findByAccountNumber(String accountNumber) {
        List<Account> accounts = readAll();
        for (Account account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        throw new NoResultException("Account  not found");
    }
    public List<Account> findByOwner(int ownerId) {
        List<Account> clientAccount = new ArrayList<>();
        List<Account> accounts = readAll();
        for (Account account : accounts) {
            if (account.getOwner()== ownerId) {
                clientAccount.add(account);
            }
        }
        if (clientAccount.isEmpty()) {
            throw new NoResultException("Client's documents not found");

        } else {
            return clientAccount;
        }
    }


    @Override
    protected int getId(Account account) {
       return account.getId();
    }


}
