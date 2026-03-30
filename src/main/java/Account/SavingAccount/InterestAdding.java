package Account.SavingAccount;


import Logger.BankLogger;
import service.AccountService;


import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class InterestAdding {
    private static AccountService accountService;
    private static final BankLogger logger = BankLogger.getInstance();
    private static final int ACCRUAL_PERIOD_IN_DAYS = 1;

    public InterestAdding(AccountService accountService) {
        this.accountService = accountService;
    }

    // Метод, который будет выполняться при каждом запуске задачи
    private static void accrueInterestForSavingsAccounts() {
        try {
            List<SavingAccount> savingAccounts = getAllSavingAccounts();
            for (SavingAccount savingAccount : savingAccounts) {
                savingAccount.calculateInterest();
                logger.info("Interest accrued for account: " + savingAccount.getAccountNumber());
            }
        } catch (Exception e) {
            logger.error("Error during interest accrual task", e);
        }
    }

    // Получение всех сберегательных счетов
    private static List<SavingAccount> getAllSavingAccounts() {
        List<SavingAccount> accounts = accountService.getSavingAccounts();
       return null;
    }

    public static void startAccrualTask() {
        ScheduledExecutorService executor = Executors.newSingleThreadScheduledExecutor();

        // Запуск задачи по начислению процентов с периодичностью в ACCRUAL_PERIOD_IN_DAYS дней
        executor.scheduleAtFixedRate(
                InterestAdding::accrueInterestForSavingsAccounts,
                0,
                ACCRUAL_PERIOD_IN_DAYS,
                TimeUnit.DAYS
        );
    }
}


