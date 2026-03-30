import Currency.CurrencyChange;
import Currency.CurrencyObserver;
import Currency.CurrencyType;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.math.RoundingMode;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CurrencyTypeTest {

    @Test
    void testExchangeCurrency() {
        BigDecimal amount = BigDecimal.valueOf(100);

        // from USD to EUR
        assertEquals(BigDecimal.valueOf(80.00).setScale(2, RoundingMode.HALF_EVEN),
                CurrencyType.USD.exchangeCurrency(CurrencyType.USD, CurrencyType.EUR, amount).setScale(2, RoundingMode.HALF_EVEN));


        //from USD to CZK
        assertEquals(BigDecimal.valueOf(1600).setScale(2, RoundingMode.HALF_EVEN),
                CurrencyType.USD.exchangeCurrency(CurrencyType.USD, CurrencyType.CZK, amount).setScale(2, RoundingMode.HALF_EVEN));

        // from EUR to CZK
        assertEquals(BigDecimal.valueOf(2000.00).setScale(2, RoundingMode.HALF_EVEN),
                CurrencyType.USD.exchangeCurrency(CurrencyType.EUR, CurrencyType.CZK, amount).setScale(2, RoundingMode.HALF_EVEN));

        amount = BigDecimal.valueOf(2400);
        //from CZK to GBP
        assertEquals(BigDecimal.valueOf(100.00).setScale(2, RoundingMode.HALF_EVEN),
                CurrencyType.USD.exchangeCurrency(CurrencyType.CZK, CurrencyType.GBP, amount).setScale(2, RoundingMode.HALF_EVEN));


        amount = BigDecimal.valueOf(120);
        //from USD to GBP
         assertEquals(BigDecimal.valueOf(80.00).setScale(2, RoundingMode.HALF_EVEN),
            CurrencyType.USD.exchangeCurrency(CurrencyType.USD, CurrencyType.GBP, amount).setScale(2, RoundingMode.HALF_EVEN));


    }
    @Test
    void testCurrencyChange() {
        // Создаем экземпляр CurrencyChange для отслеживания изменений курсов
        CurrencyObserver currencyChange = new CurrencyChange();

        // Добавляем observer к каждой валюте
        for (CurrencyType currency : CurrencyType.values()) {
            currency.addObserver(currencyChange);
        }

        //USD rate change
        CurrencyType.USD.setRateToUSD(2.0);

        assertEquals(2.5, CurrencyType.EUR.getRateToUSD());

        assertEquals(3.0, CurrencyType.GBP.getRateToUSD());

        assertEquals(0.125, CurrencyType.CZK.getRateToUSD());

        //Another currency rate change
        CurrencyType.EUR.setRateToUSD(2.0);

        assertEquals(2.0, CurrencyType.EUR.getRateToUSD());

        assertEquals(3.0, CurrencyType.GBP.getRateToUSD());
        assertEquals(0.125, CurrencyType.CZK.getRateToUSD());
    }
}
