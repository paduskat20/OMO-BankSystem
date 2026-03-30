package Transaction.Visitor;

import Transaction.Type.AtmTransaction;
import Transaction.Type.PaymentTransaction;
import Transaction.Type.TransferTransaction;
import service.AccountService;
import service.TransactionService;


public interface TransactionVisitor {
    void visit(AtmTransaction transaction, TransactionService transactionService, AccountService accountService);

    void visit(PaymentTransaction transaction,TransactionService transactionService, AccountService accountService);

    void visit(TransferTransaction transaction, TransactionService transactionService, AccountService accountService);

}
