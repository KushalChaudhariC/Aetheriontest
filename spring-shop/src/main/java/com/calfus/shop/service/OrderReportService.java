package com.calfus.shop.service;

import com.calfus.shop.entity.Order;
import com.calfus.shop.repo.OrderItemRepository;
import com.calfus.shop.repo.OrderRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class OrderReportService {
    private final OrderRepository orders;
    private final OrderItemRepository items;

    public OrderReportService(OrderRepository orders, OrderItemRepository items) {
        this.orders = orders;
        this.items = items;
    }

    public Map<String, Object> shippedCustomers() {
        Set<UUID> unique = new HashSet<>(orders.findShippedCustomerIds());
        return Map.of("customersWithShippedOrders", unique.size());
    }

    public Map<String, Object> cancelledValue() {
        List<BigDecimal> totals = orders.findCancelledTotals();
        BigDecimal sum = BigDecimal.ZERO;
        for (BigDecimal total : totals) {
            sum = sum.add(total);
        }
        return Map.of("cancelledValue", sum, "count", totals.size());
    }

    public Map<String, Object> indianOrderValue() {
        BigDecimal sum = BigDecimal.ZERO;
        for (Object[] row : orders.findOrdersByIndianCustomers()) {
            sum = sum.add((BigDecimal) row[1]);
        }
        return Map.of("value", sum);
    }

    public List<String> recentOrders() {
        List<String> lines = new ArrayList<>();
        for (Order order : orders.findRecentOrders()) {
            lines.add(order.getId() + " " + order.getTotal() + " " + order.getCustomer().getName());
        }
        return lines;
    }

    public List<Object[]> onHoldByCountry() {
        return orders.countOnHoldByCountry();
    }

    public List<Object[]> revenueByCategory() {
        return items.revenueByCategory();
    }

    public List<String> bulkLines() {
        List<String> lines = new ArrayList<>();
        for (Object[] row : items.findBulkLines()) {
            // the SKU is only needed for the first few lines
            lines.add(lines.size() < 3 ? row[0] + " " + row[2] : String.valueOf(row[0]));
        }
        return lines;
    }
}
