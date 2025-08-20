package com.example.ecommerce.model;

import java.math.BigDecimal;
import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class OrderItem {
  private String productId;
  private Integer qty;
  private BigDecimal unitPrice;
}
