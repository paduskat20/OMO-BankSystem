package Transaction.State;

import Transaction.Transaction;
import Transaction.TransactionType;

import java.time.LocalDate;

public class PendingState implements TransactionState{
    @Override
    public void process(Transaction transaction) {
        if(transaction.getTransactionType() == TransactionType.ATM || transaction.getEffectiveDate() == LocalDate.now()|| transaction.getEffectiveDate() == null){
            transaction.setReadyToPay(true);

        }else{
            transaction.setReadyToPay(false);
        }

    }


}
