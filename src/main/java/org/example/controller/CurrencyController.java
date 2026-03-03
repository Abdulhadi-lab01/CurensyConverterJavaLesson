package org.example.controller;

import org.example.dao.CurrencyDao;
import org.example.dao.TransactionDao;
import org.example.model.Currency;
import org.example.model.Transaction;

import java.time.LocalDateTime;
import java.util.List;

public class CurrencyController {
    private final CurrencyDao dao = new CurrencyDao();
    private final TransactionDao txDao = new TransactionDao();


    public double convert(double amount, String fromAbbr, String toAbbr) throws Exception {
        double fromRate = dao.getRateToUsd(fromAbbr);
        double toRate = dao.getRateToUsd(toAbbr);
        double amountInUsd = amount * fromRate;
        double converted = amountInUsd / toRate;

        // Persist the transaction (store original amount and currencies)
        try {
            Currency source = dao.getByAbbreviation(fromAbbr);
            Currency dest = dao.getByAbbreviation(toAbbr);
            Transaction tx = new Transaction(amount, source, dest, LocalDateTime.now());
            txDao.insert(tx);
        } catch (Exception ex) {
            // Do not fail conversion if transaction saving fails; throw to inform UI if desired
            System.err.println("Warning: failed to save transaction: " + ex.getMessage());
        }

        return converted;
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
