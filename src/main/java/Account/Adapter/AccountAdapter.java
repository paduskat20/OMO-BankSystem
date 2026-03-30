package Account.Adapter;

import java.math.BigDecimal;

public interface AccountAdapter {
    void deposit(BigDecimal amount);
    void withdraw(BigDecimal amount);
    void freeze();
    void unfreeze();
}
