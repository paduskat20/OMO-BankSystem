package dao;
import IdentityDocument.IdentityDocument;
import Transaction.Transaction;

import javax.persistence.NoResultException;
import java.util.ArrayList;
import java.util.List;

public class TransactionDao extends BaseDao<Transaction>{
    public TransactionDao() {
        super("src/main/resources/data/transactions.json", Transaction.class);
    }
    public List<Transaction> findByOwner(int ownerId) {
        List<Transaction> clientTransactions = new ArrayList<>();
        List<Transaction> transactions = readAll();
        for (Transaction identityDocument : transactions) {
            if (identityDocument.getOwner()== ownerId) {
                clientTransactions.add(identityDocument);
            }
        }
        if (clientTransactions.isEmpty()) {
            throw new NoResultException("Client's transactions not found");

        } else {
            return clientTransactions;
        }
    }

    @Override
    protected int getId(Transaction transaction) {
        return transaction.getId();
    }
    public List<Transaction> getAllTransactions() {
        return readAll();
    }

    public void createTransaction(Transaction transaction) {
        create(transaction);
    }

    public void updateTransaction(int id, Transaction updatedTransaction) {
        update(id, updatedTransaction);
    }

    public void deleteTransaction(int id) {
        delete(id);
    }

    public List<Transaction> getTransactionsByOwner(int ownerId) {
        return findByOwner(ownerId);
    }

    public Transaction getTransactionById(int id) {
        return read(id);
    }

}
