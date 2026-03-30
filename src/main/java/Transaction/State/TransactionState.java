package Transaction.State;


import Transaction.Transaction;

public interface TransactionState {
    void process(Transaction transaction);

}
