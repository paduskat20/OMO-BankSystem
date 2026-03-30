package Transaction.State;

import Logger.BankLogger;
import Transaction.Transaction;

public class SuccessfullyCompletedState implements TransactionState{

    @Override
    public void process(Transaction transaction) {
        System.out.println("Your transaction was successfully completed");

    }


}
