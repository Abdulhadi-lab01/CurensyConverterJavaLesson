package org.example.controller;

import org.example.dao.CurrencyDao;
import org.example.model.Currency;

import java.sql.SQLException;
import java.util.List;

public class CurrencyController {
    private final CurrencyDao dao = new CurrencyDao();


    public double convert(double amount, String fromAbbr, String toAbbr) throws Exception {
        double fromRate = dao.getRateToUsd(fromAbbr);
        double toRate = dao.getRateToUsd(toAbbr);
        double amountInUsd = amount * fromRate;
        return amountInUsd / toRate;
    }

    public List<Currency> getAllCurrencies() throws SQLException {
        return dao.getAllCurrencies();
    }
}
