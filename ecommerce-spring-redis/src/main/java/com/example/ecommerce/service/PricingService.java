package com.example.ecommerce.service;

import com.example.ecommerce.config.PromoConfig;
import com.example.ecommerce.model.Order;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Clock;
import java.time.Instant;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PricingService {
  private final PromoConfig cfg;
  private final Clock clock = Clock.systemUTC();

  public BigDecimal computeTotal(Order draft, boolean isFrequent) {
    BigDecimal total = draft.getSubtotal();
    Instant now = draft.getCreatedAt() != null ? draft.getCreatedAt() : Instant.now(clock);

    boolean inWindow = false;
    if (cfg.getWindow() != null && cfg.getWindow().getStart() != null && cfg.getWindow().getEnd() != null) {
      inWindow = now.isAfter(cfg.getWindow().getStart()) && now.isBefore(cfg.getWindow().getEnd());
    }

    if (inWindow) {
      total = total.multiply(BigDecimal.valueOf(0.90)); // 10%
      if (Boolean.TRUE.equals(draft.getRandomOrder())) {
        total = total.multiply(BigDecimal.valueOf(0.50)); // extra 50%
      }
    }
    if (isFrequent) total = total.multiply(BigDecimal.valueOf(0.95)); // +5%
    return total.setScale(2, RoundingMode.HALF_UP);
  }
}
