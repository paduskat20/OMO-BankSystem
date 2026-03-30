package Logger;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BankLogger {
    private static final Logger LOGGER = LoggerFactory.getLogger(BankLogger.class);
    private static BankLogger instance;

    private BankLogger() {
    }

    public static BankLogger getInstance() {
        if (instance == null) {
            synchronized (BankLogger.class) {
                if (instance == null) {
                    instance = new BankLogger();
                }
            }
        }
        return instance;
    }

    public void info(String message) {
        LOGGER.info(message);
    }

    public void error(String message, Throwable throwable) {
        LOGGER.error(message, throwable);
    }

}
