package com.calfus.shop.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "orders")
public class Order {
    @Id
    private UUID id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false) @JoinColumn(name = "customer_id")
    private Customer customer;
    private String status;
    private BigDecimal total;
    private LocalDateTime placedAt;
    private LocalDateTime shippedAt;

    public UUID getId() { return id; }
    public Customer getCustomer() { return customer; }
    public String getStatus() { return status; }
    public BigDecimal getTotal() { return total; }
    public LocalDateTime getPlacedAt() { return placedAt; }
    public LocalDateTime getShippedAt() { return shippedAt; }
}
