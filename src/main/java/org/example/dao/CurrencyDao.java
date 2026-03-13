package org.example.dao;

import org.example.model.Currency;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class CurrencyDao {
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("currencyPU");

    public double getRateToUsd(String abbr) throws Exception {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Double> q = em.createQuery("SELECT c.rateToUsd FROM Currency c WHERE c.abbreviation = :abbr", Double.class);
            q.setParameter("abbr", abbr);
            Double rate = q.getSingleResult();
            if (rate == null) throw new Exception("Currency not found: " + abbr);
            return rate;
        } finally {
            em.close();
        }
    }

    public Currency getByAbbreviation(String abbr) throws Exception {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Currency> q = em.createQuery("SELECT c FROM Currency c WHERE c.abbreviation = :abbr", Currency.class);
            q.setParameter("abbr", abbr);
            Currency c = q.getSingleResult();
            if (c == null) throw new Exception("Currency not found: " + abbr);
            return c;
        } finally {
            em.close();
        }
    }

    public List<Currency> getAllCurrencies() throws Exception {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Currency> q = em.createQuery("SELECT c FROM Currency c ORDER BY c.abbreviation", Currency.class);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public void insertCurrency(Currency currency) throws Exception {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(currency);
            em.getTransaction().commit();
        } catch (Exception ex) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw ex;
        } finally {
            em.close();
        }
    }
}
