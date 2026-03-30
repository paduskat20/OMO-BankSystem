package Currency;

public class CurrencyChange implements CurrencyObserver {
    @Override
    public void update(CurrencyType currencyType, double newRate) {
        System.out.println("Currency rate updated. " + currencyType.getName() + " rate to USD: " + newRate);
    }
}
