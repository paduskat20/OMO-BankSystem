package Currency;

public interface CurrencyObserver {
    void update(CurrencyType currencyType, double newRate);
}
