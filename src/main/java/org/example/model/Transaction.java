package org.example.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "amount")
    private double amount;

    @ManyToOne
    @JoinColumn(name = "source_currency_id", nullable = false)
    private Currency source;

    @ManyToOne
    @JoinColumn(name = "destination_currency_id", nullable = false)
    private Currency destination;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public Transaction() {}

    public Transaction(double amount, Currency source, Currency destination, LocalDateTime createdAt) {
        this.amount = amount;
        this.source = source;
        this.destination = destination;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public Currency getSource() { return source; }
    public void setSource(Currency source) { this.source = source; }

    public Currency getDestination() { return destination; }
    public void setDestination(Currency destination) { this.destination = destination; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
