package com.example.ecommerce.model;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;
import org.springframework.data.redis.core.index.Indexed;
import lombok.*;

@RedisHash("order")
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class Order {
  @Id private String id;
  @Indexed private String userId;
  private List<OrderItem> items;
  private BigDecimal subtotal;
  private BigDecimal total;
  private Boolean randomOrder;
  private Instant createdAt;
  private String status; // CREATED, PAID, CANCELLED
}
