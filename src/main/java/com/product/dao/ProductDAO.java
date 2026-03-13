package com.product.dao;
import com.product.entity.Product;
import com.product.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.List;

public class ProductDAO {
    public void saveProduct(Product product) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(product);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
    public List<Product> getProductsSortedByPriceAsc() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Product ORDER BY price ASC", Product.class).list();
        }
    }
    public List<Product> getProductsSortedByPriceDesc() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Product ORDER BY price DESC", Product.class).list();
        }
    }
    public List<Product> getProductsSortedByQuantityDesc() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Product ORDER BY quantity DESC", Product.class).list();
        }
    }
    public List<Product> getFirstThreeProducts() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> query = session.createQuery("FROM Product", Product.class);
            query.setFirstResult(0);
            query.setMaxResults(3);
            return query.list();
        }
    }
    public List<Product> getNextThreeProducts() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> query = session.createQuery("FROM Product", Product.class);
            query.setFirstResult(3);
            query.setMaxResults(3);
            return query.list();
        }
    }
    public Long getTotalProductCount() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT COUNT(p) FROM Product p", Long.class).uniqueResult();
        }
    }
    public Long getProductCountWithQuantityGreaterThanZero() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT COUNT(p) FROM Product p WHERE p.quantity > 0", Long.class).uniqueResult();
        }
    }
    public List<Object[]> getProductCountGroupedByDescription() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT p.description, COUNT(p) FROM Product p GROUP BY p.description", Object[].class).list();
        }
    }
    public Double getMinPrice() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT MIN(p.price) FROM Product p", Double.class).uniqueResult();
        }
    }

    public Double getMaxPrice() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT MAX(p.price) FROM Product p", Double.class).uniqueResult();
        }
    }
    public List<Object[]> getProductsGroupedByDescription() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT p.description, COUNT(p), AVG(p.price) FROM Product p GROUP BY p.description", Object[].class).list();
        }
    }
    public List<Product> getProductsInPriceRange(Double minPrice, Double maxPrice) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Product p WHERE p.price BETWEEN :minPrice AND :maxPrice", Product.class)
                    .setParameter("minPrice", minPrice)
                    .setParameter("maxPrice", maxPrice)
                    .list();
        }
    }
    public List<Product> getProductsStartingWith(String prefix) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Product p WHERE p.name LIKE :pattern", Product.class)
                    .setParameter("pattern", prefix + "%")
                    .list();
        }
    }
    public List<Product> getProductsEndingWith(String suffix) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Product p WHERE p.name LIKE :pattern", Product.class)
                    .setParameter("pattern", "%" + suffix)
                    .list();
        }
    }
    public List<Product> getProductsContaining(String substring) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Product p WHERE p.name LIKE :pattern", Product.class)
                    .setParameter("pattern", "%" + substring + "%")
                    .list();
        }
    }
    public List<Product> getProductsWithExactLength(int length) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String pattern = "_".repeat(length);
            return session.createQuery("FROM Product p WHERE p.name LIKE :pattern", Product.class)
                    .setParameter("pattern", pattern)
                    .list();
        }
    }
}
