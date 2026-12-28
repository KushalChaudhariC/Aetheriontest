package com.calfus.shop.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "categories")
public class Category {
    @Id
    private Integer id;
    private String name;
    private Integer parentId;

    public Integer getId() { return id; }
    public String getName() { return name; }
    public Integer getParentId() { return parentId; }
}
