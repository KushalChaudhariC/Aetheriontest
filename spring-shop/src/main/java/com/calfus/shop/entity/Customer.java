package com.calfus.shop.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "customers")
public class Customer {
    @Id
    private UUID id;
    private String email;
    private String name;
    private String country;
    private LocalDateTime createdAt;

    public UUID getId() { return id; }
    public String getEmail() { return email; }
    public String getName() { return name; }
    public String getCountry() { return country; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
