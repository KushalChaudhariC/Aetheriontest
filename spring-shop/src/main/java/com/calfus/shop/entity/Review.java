package com.calfus.shop.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "reviews")
public class Review {
    @Id
    private Long id;
    private UUID productId;
    private UUID customerId;
    private Integer rating;
    private String body;
    private LocalDateTime createdAt;

    public Long getId() { return id; }
    public UUID getProductId() { return productId; }
    public UUID getCustomerId() { return customerId; }
    public Integer getRating() { return rating; }
    public String getBody() { return body; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
