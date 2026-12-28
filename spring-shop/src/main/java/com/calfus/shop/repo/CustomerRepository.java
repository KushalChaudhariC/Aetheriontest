package com.calfus.shop.repo;

import com.calfus.shop.entity.Customer;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CustomerRepository extends JpaRepository<Customer, UUID> {

    @Query("select c from Customer c where c.email = :email")
    List<Customer> findByEmailAddress(String email);
}
