package com.calfus.shop.web;

import com.calfus.shop.service.CatalogService;
import com.calfus.shop.service.OrderReportService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ShopController {
    private final OrderReportService reports;
    private final CatalogService catalog;

    public ShopController(OrderReportService reports, CatalogService catalog) {
        this.reports = reports;
        this.catalog = catalog;
    }

    @GetMapping("/reports/shipped-customers") public Object shipped() { return reports.shippedCustomers(); }
    @GetMapping("/reports/cancelled-value") public Object cancelled() { return reports.cancelledValue(); }
    @GetMapping("/reports/indian-orders") public Object indian() { return reports.indianOrderValue(); }
    @GetMapping("/reports/recent-orders") public Object recent() { return reports.recentOrders(); }
    @GetMapping("/reports/on-hold") public Object onHold() { return reports.onHoldByCountry(); }
    @GetMapping("/reports/revenue") public Object revenue() { return reports.revenueByCategory(); }
    @GetMapping("/reports/bulk-lines") public Object bulk() { return reports.bulkLines(); }
    @GetMapping("/products/most-expensive") public Object expensive() { return catalog.mostExpensive(); }
    @GetMapping("/products/top-rated") public Object topRated() { return catalog.topRated(); }
    @GetMapping("/reviews/negative") public Object negative() { return catalog.negativeReviewsPerProduct(); }
    @GetMapping("/audit/history") public Object audit(@RequestParam(defaultValue = "4242") long entityId) { return catalog.auditHistory(entityId); }
    @GetMapping("/customers/by-email") public Object byEmail(@RequestParam(defaultValue = "user4242@example.com") String email) { return catalog.customerByEmail(email); }
    @GetMapping("/stats") public Object stats() { return catalog.stats(); }
}
