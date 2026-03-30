package Transaction.State;

import Logger.BankLogger;
import Transaction.Transaction;

public class FailedState implements TransactionState{
    private static final BankLogger logger = BankLogger.getInstance();
    @Override
    public void process(Transaction transaction) {
        System.out.println("Please check if data is correct");
        logger.info("Transaction was failed");
    }

}
