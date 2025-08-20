package com.example.ecommerce.config;

import java.time.Instant;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import lombok.Data;

@Configuration
@ConfigurationProperties(prefix = "promo")
@Data
public class PromoConfig {
  private Window window = new Window();
  private Frequent frequent = new Frequent();

  @Data
  public static class Window {
    private Instant start;
    private Instant end;
  }
  @Data
  public static class Frequent {
    private int minOrders = 5;
  }
}
