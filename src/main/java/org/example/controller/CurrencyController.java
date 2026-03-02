package org.example.controller;

import org.example.dao.CurrencyDao;
import org.example.model.Currency;

import java.time.LocalDateTime;
import java.util.List;

public class CurrencyController {
    private final CurrencyDao dao = new CurrencyDao();


    public double convert(double amount, String fromAbbr, String toAbbr) throws Exception {
        double fromRate = dao.getRateToUsd(fromAbbr);
        double toRate = dao.getRateToUsd(toAbbr);
        double amountInUsd = amount * fromRate;
        return amountInUsd / toRate;
    }

    public List<Currency> getAllCurrencies() throws Exception {
        return dao.getAllCurrencies();
    }

    public void insertCurrency(String abbr, String name, double rateToUsd) throws Exception {
        Currency c = new Currency();
        c.setAbbreviation(abbr);
        c.setName(name);
        c.setRateToUsd(rateToUsd);
        c.setLastUpdated(LocalDateTime.now());
        dao.insertCurrency(c);
    }
}
