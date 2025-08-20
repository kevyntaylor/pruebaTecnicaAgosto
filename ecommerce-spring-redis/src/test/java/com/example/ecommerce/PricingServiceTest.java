package com.example.ecommerce;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.example.ecommerce.config.PromoConfig;
import com.example.ecommerce.model.Order;
import com.example.ecommerce.service.PricingService;
import java.math.BigDecimal;
import java.time.Instant;
import org.junit.jupiter.api.Test;

public class PricingServiceTest {

  @Test
  void discounts_stack_in_window_random_and_frequent() {
    PromoConfig cfg = new PromoConfig();
    PromoConfig.Window w = new PromoConfig.Window();
    w.setStart(Instant.parse("2025-08-15T00:00:00Z"));
    w.setEnd(Instant.parse("2025-08-31T23:59:59Z"));
    cfg.setWindow(w);

    PricingService svc = new PricingService(cfg);
    Order o = Order.builder().subtotal(new BigDecimal("100.00")).randomOrder(true).createdAt(Instant.parse("2025-08-20T10:00:00Z")).build();
    BigDecimal total = svc.computeTotal(o, true);
    assertEquals(new BigDecimal("42.75"), total); // 100 * 0.90 * 0.50 * 0.95
  }
}
