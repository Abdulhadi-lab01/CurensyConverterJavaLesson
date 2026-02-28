package org.example.model;

import java.time.LocalDateTime;

public class Currency {
    private int id;
    private String abbreviation;
    private String name;
    private double rateToUsd;
    private LocalDateTime lastUpdated;

    public Currency() {}

    public Currency(int id, String abbreviation, String name, double rateToUsd, LocalDateTime lastUpdated) {
        this.id = id;
        this.abbreviation = abbreviation;
        this.name = name;
        this.rateToUsd = rateToUsd;
        this.lastUpdated = lastUpdated;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getAbbreviation() { return abbreviation; }
    public void setAbbreviation(String abbreviation) { this.abbreviation = abbreviation; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getRateToUsd() { return rateToUsd; }
    public void setRateToUsd(double rateToUsd) { this.rateToUsd = rateToUsd; }

    public LocalDateTime getLastUpdated() { return lastUpdated; }
    public void setLastUpdated(LocalDateTime lastUpdated) { this.lastUpdated = lastUpdated; }
}
