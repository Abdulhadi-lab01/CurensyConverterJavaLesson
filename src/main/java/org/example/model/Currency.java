package org.example.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "currency")
public class Currency {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "abbreviation", nullable = false, unique = true)
    private String abbreviation;

    @Column(name = "name")
    private String name;

    @Column(name = "rate_to_usd")
    private double rateToUsd;

    @Column(name = "last_updated")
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
