package com.calfus.shop.repo;

import com.calfus.shop.entity.Order;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface OrderRepository extends JpaRepository<Order, UUID> {

    @Query("select o.customer.id from Order o where o.status = 'SHIPPED' order by o.placedAt")
    List<UUID> findShippedCustomerIds();

    @Query("select o.total from Order o join Customer c on c.id = o.customer.id where o.status = 'CANCELLED'")
    List<BigDecimal> findCancelledTotals();

    @Query("select distinct o.id, o.total from Order o join o.customer c where c.country = 'IN'")
    List<Object[]> findOrdersByIndianCustomers();

    @Query("select o from Order o order by o.placedAt desc, o.id limit 200")
    List<Order> findRecentOrders();

    @Query("select c.country, count(o.id) from Order o join o.customer c where o.status = 'ON_HOLD' group by c.country order by c.country")
    List<Object[]> countOnHoldByCountry();
}
