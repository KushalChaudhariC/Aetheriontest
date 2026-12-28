package com.calfus.shop.repo;

import com.calfus.shop.entity.Product;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ProductRepository extends JpaRepository<Product, UUID> {

    @Query("select p from Product p order by p.price desc, p.id limit 20")
    List<Product> findAllByPrice();
}
