package com.example.ecommerce.model;

import java.math.BigDecimal;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;
import org.springframework.data.redis.core.index.Indexed;
import lombok.*;

@RedisHash("product")
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class Product {
  @Id private String id;
  @Indexed private String sku;
  @Indexed private String name;
  @Indexed private String category;
  @Indexed private Boolean active;
  private BigDecimal price;
  private Integer stock;
}
