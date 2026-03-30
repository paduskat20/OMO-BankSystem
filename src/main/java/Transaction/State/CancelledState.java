package Transaction.State;

import Logger.BankLogger;
import Transaction.Transaction;

public class CancelledState implements TransactionState{
    private static final BankLogger logger = BankLogger.getInstance();
    @Override
    public void process(Transaction transaction) {
        System.out.println("Your transaction was canceled");
        logger.info("Transaction was cancelled");
    }
}
