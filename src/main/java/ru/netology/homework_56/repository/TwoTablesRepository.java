package ru.netology.homework_56.repository;

import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TwoTablesRepository {
    private final EntityManager db;

    public TwoTablesRepository(EntityManager manager) {
        this.db = manager;
    }

    public List<String> getProductsNames(String customerName) {
        var query = db.createQuery("select o.productName from Order o join Customer c on o.customer = c where c.name = :customer_name", String.class);

        query.setParameter("customer_name", customerName);

        return query.getResultList();
    }
}
