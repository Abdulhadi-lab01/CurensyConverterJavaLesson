package org.example.dao;

import org.example.model.Transaction;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class TransactionDao {
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("currencyPU");

    public void insert(Transaction tx) throws Exception {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            // Ensure managed references for currencies (merge)
            if (!em.contains(tx.getSource())) {
                tx.setSource(em.merge(tx.getSource()));
            }
            if (!em.contains(tx.getDestination())) {
                tx.setDestination(em.merge(tx.getDestination()));
            }
            em.persist(tx);
            em.getTransaction().commit();
        } catch (Exception ex) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw ex;
        } finally {
            em.close();
        }
    }
}
