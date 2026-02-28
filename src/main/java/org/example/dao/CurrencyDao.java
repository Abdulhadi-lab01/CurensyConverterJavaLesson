package org.example.dao;

import org.example.datasource.MariaDbDataSource;
import org.example.model.Currency;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CurrencyDao {


    public double getRateToUsd(String abbr) throws SQLException {
        String sql = "SELECT rate_to_usd FROM currency WHERE abbreviation = ?";
        try (Connection conn = MariaDbDataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, abbr);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble("rate_to_usd");
                } else {
                    throw new SQLException("Currency not found: " + abbr);
                }
            }
        }
    }


    public List<Currency> getAllCurrencies() throws SQLException {
        String sql = "SELECT id, abbreviation, name, rate_to_usd, last_updated FROM currency";
        List<Currency> list = new ArrayList<>();
        try (Connection conn = MariaDbDataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String abbreviation = rs.getString("abbreviation");
                String name = rs.getString("name");
                double rate = rs.getDouble("rate_to_usd");
                Timestamp ts = rs.getTimestamp("last_updated");
                LocalDateTime lastUpdated = ts != null ? ts.toLocalDateTime() : null;
                list.add(new Currency(id, abbreviation, name, rate, lastUpdated));
            }
        }
        return list;
    }
}
