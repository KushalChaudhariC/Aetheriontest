package com.calfus.shop.repo;

import com.calfus.shop.entity.OrderItem;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    @Query("select i.id, i.quantity, p.sku from OrderItem i join Product p on p.id = i.productId where i.quantity = 10 order by i.id limit 5000")
    List<Object[]> findBulkLines();

    @Query("select c.name, sum(i.quantity * i.unitPrice) from OrderItem i join Product p on p.id = i.productId join Category c on c.id = p.categoryId group by c.name order by c.name")
    List<Object[]> revenueByCategory();
}
