package com.example.ecommerce.service;

import com.example.ecommerce.model.Order;
import com.example.ecommerce.model.OrderItem;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MetricsService {
  private final StringRedisTemplate redis;

  public void bump(Order order) {
    // top sold products by qty
    for (OrderItem it : order.getItems()) {
      redis.opsForZSet().incrementScore("stats:sold:byProduct", it.getProductId(), it.getQty());
    }
    // frequent customers by orders count
    redis.opsForZSet().incrementScore("stats:orders:byUser", order.getUserId(), 1.0);
  }
}
