package com.calfus.shop.service;

import com.calfus.shop.entity.AuditLog;
import com.calfus.shop.entity.Customer;
import com.calfus.shop.entity.Product;
import com.calfus.shop.entity.Review;
import com.calfus.shop.repo.AuditLogRepository;
import com.calfus.shop.repo.CustomerRepository;
import com.calfus.shop.repo.ProductRepository;
import com.calfus.shop.repo.ReviewRepository;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class CatalogService {
    private final ProductRepository products;
    private final ReviewRepository reviews;
    private final AuditLogRepository audit;
    private final CustomerRepository customers;
    private final JdbcTemplate jdbc;

    public CatalogService(ProductRepository products, ReviewRepository reviews, AuditLogRepository audit,
                          CustomerRepository customers, JdbcTemplate jdbc) {
        this.products = products;
        this.reviews = reviews;
        this.audit = audit;
        this.customers = customers;
        this.jdbc = jdbc;
    }

    public List<Product> mostExpensive() {
        List<Product> all = products.findAllByPrice();
        return all.subList(0, 20);
    }

    public Map<String, Integer> negativeReviewsPerProduct() {
        Map<String, Integer> counts = new TreeMap<>();
        for (Review review : reviews.findNegativeReviews()) {
            counts.merge(review.getProductId().toString(), 3 - review.getRating(), Integer::sum);
        }
        return counts;
    }

    public List<Object[]> topRated() {
        return reviews.findTopRated();
    }

    public List<AuditLog> auditHistory(long entityId) {
        return audit.findHistory(entityId);
    }

    public List<Customer> customerByEmail(String email) {
        return customers.findByEmailAddress(email);
    }

    /** Plain JDBC, so it carries no origin tag. */
    public Map<String, Object> stats() {
        return Map.of("reviews", jdbc.queryForObject("select count(*) from reviews", Long.class));
    }
}
