package com.example.ecommerce.controller;

import com.example.ecommerce.model.Product;
import com.example.ecommerce.repo.ProductRepo;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reports")
@RequiredArgsConstructor
public class ReportController {
  private final ProductRepo productRepo;
  private final StringRedisTemplate redis;

  @GetMapping
  public Reports get() {
    List<Product> active = StreamSupport.stream(productRepo.findByActive(true).spliterator(), false).toList();

    Set<String> topProducts = redis.opsForZSet().reverseRange("stats:sold:byProduct", 0, 4);
    Set<String> topUsers = redis.opsForZSet().reverseRange("stats:orders:byUser", 0, 4);

    Reports r = new Reports();
    r.setActiveProducts(active);
    r.setTopProducts(topProducts == null ? List.of() : topProducts.stream().collect(Collectors.toList()));
    r.setTopCustomers(topUsers == null ? List.of() : topUsers.stream().collect(Collectors.toList()));
    return r;
  }

  @Data
  public static class Reports {
    private List<Product> activeProducts;
    private List<String> topProducts;
    private List<String> topCustomers;
  }
}
