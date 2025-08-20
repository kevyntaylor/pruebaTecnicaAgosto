package com.example.ecommerce.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;
import org.springframework.data.redis.core.index.Indexed;
import lombok.*;

@RedisHash("user")
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class User {
  @Id private String id;
  @Indexed private String email;
  private String passwordHash;
  @Indexed private String role; // ADMIN, USER
  private Integer completedOrders;
}
