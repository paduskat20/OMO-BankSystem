package Currency;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public enum CurrencyType {
    USD("US Dollar", "$", 1.0),
    EUR("Euro", "€", 1.25),
    GBP("British Pound", "£", 1.5),
    CZK("Czech koruna", "Kč", 0.0625);

    private final String name;
    private final String symbol;
    private double rateToUSD;
    private final List<CurrencyObserver> observers;

    CurrencyType(String name, String symbol, double rateToUSD) {
        this.name = name;
        this.symbol = symbol;
        this.rateToUSD = rateToUSD;
        this.observers = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getSymbol() {
        return symbol;
    }

    public double getRateToUSD() {
        return rateToUSD;
    }

    public void setRateToUSD(double newRate) {
        double oldRate = this.rateToUSD;
        this.rateToUSD = newRate;
        notifyObservers();

        // Если изменен курс доллара, обновим курсы других валют
        if (this == USD) {
            for (CurrencyType currency : values()) {
                if (currency != USD) {
                    double oldCurrencyRate = currency.rateToUSD;
                    currency.rateToUSD = (newRate * oldCurrencyRate) / oldRate;
                    currency.notifyObservers();
                }
            }
        }
    }

    public void addObserver(CurrencyObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(CurrencyObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers() {
        for (CurrencyObserver observer : observers) {
            observer.update(this, rateToUSD);
        }
    }

   //returning amount in currency toCurrency
    public BigDecimal exchangeCurrency(CurrencyType fromCurrency, CurrencyType toCurrency, BigDecimal amountFrom) {
        if(fromCurrency.equals(toCurrency)){
            return amountFrom;
        }
        BigDecimal amountInUSD;
        if(fromCurrency.getRateToUSD() > 1 && fromCurrency.getRateToUSD() < 2 || fromCurrency.getRateToUSD() < 1){
            amountInUSD = amountFrom.multiply(BigDecimal.valueOf(fromCurrency.getRateToUSD()));

            //return  amountInUSD.multiply(BigDecimal.valueOf(toCurrency.getRateToUSD()));
        } else if (fromCurrency.getRateToUSD() ==1) {
            if(toCurrency.getRateToUSD() > 1 && toCurrency.getRateToUSD() < 2 || toCurrency.getRateToUSD() < 1){
                return amountFrom.divide(BigDecimal.valueOf(toCurrency.getRateToUSD()));

            }else{

                return  amountFrom.multiply(BigDecimal.valueOf(toCurrency.getRateToUSD()));

            }
        } else{
            amountInUSD = amountFrom.divide(BigDecimal.valueOf(fromCurrency.getRateToUSD()));

        }
        if(toCurrency.getRateToUSD() > 1 && toCurrency.getRateToUSD() < 2 || toCurrency.getRateToUSD() < 1){

            return amountInUSD.divide(BigDecimal.valueOf(toCurrency.getRateToUSD()));

        }else{
            return  amountInUSD.multiply(BigDecimal.valueOf(toCurrency.getRateToUSD()));
        }


    }
}
