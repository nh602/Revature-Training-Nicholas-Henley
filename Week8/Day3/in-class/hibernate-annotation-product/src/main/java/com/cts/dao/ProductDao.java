package com.cts.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.cts.entity.Product;
import com.cts.persistence.HibernateUtility;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

public class ProductDao {

    /**
     * Runs an operation in a new session and closes the session afterwards.
     * No transaction is started, so use this for reads.
     *
     * @param <T> the type of the result
     * @param op the operation to run with the session
     * @return the value returned by {@code op}
     */
    private static <T> T fromSession(Function<Session, T> op) {
        try (Session s = HibernateUtility.getSessionFactory().openSession()) {
            return op.apply(s);
        }
    }

    /**
     * Runs an operation in a transaction and returns its result.
     * The transaction is committed on success. If a {@link RuntimeException}
     * is thrown, it is rolled back and the exception is rethrown.
     *
     * @param <T> the type of the result
     * @param op the operation to run with the session
     * @return the value returned by {@code op}
     */
    private static <T> T fromTransaction(Function<Session, T> op) {
        return fromSession(s -> {
            Transaction t = s.beginTransaction();
            try {
                T result = op.apply(s);
                t.commit();
                return result;
            } catch (RuntimeException e) {
                t.rollback();
                throw e;
            }
        });
    }

    /**
     * Runs an operation that returns no value in a transaction.
     * Commit and rollback behave as in {@link #fromTransaction}.
     *
     * @param op the operation to run with the session
     */
    private static void inTransaction(Consumer<Session> op) {
        fromTransaction(s -> {
            op.accept(s);
            return null;
        });
    }

    public void save(Product product) {
        inTransaction(s -> s.save(product));
    }

    public Product findById(int id) {
        return fromSession(s -> s.get(Product.class, id));
    }

    public List<Product> findAll() {
        return fromSession(
            s -> s.createQuery("FROM Product", Product.class).list());
    }

    public void update(Product product) {
        inTransaction(s -> s.update(product));
    }

    public void delete(Product product) {
        inTransaction(s -> s.delete(product));
    }
}
