package com.example.ecommerce.controller;

import com.example.ecommerce.audit.Audited;
import com.example.ecommerce.model.Order;
import com.example.ecommerce.model.OrderItem;
import com.example.ecommerce.model.Product;
import com.example.ecommerce.repo.OrderRepo;
import com.example.ecommerce.repo.ProductRepo;
import com.example.ecommerce.repo.UserRepo;
import com.example.ecommerce.service.MetricsService;
import com.example.ecommerce.service.PricingService;
import java.math.BigDecimal;
import java.security.Principal;
import java.time.Instant;
import java.util.*;
import java.util.stream.StreamSupport;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {
  private final OrderRepo orderRepo;
  private final ProductRepo productRepo;
  private final UserRepo userRepo;
  private final PricingService pricingService;
  private final MetricsService metricsService;

  @GetMapping
  public List<Order> list() {
    return StreamSupport.stream(orderRepo.findAll().spliterator(), false).toList();
  }

  @PostMapping("/random") @Audited
  public Order createRandom(@RequestParam(defaultValue="3") int n, Principal me) {
    List<Product> actives = StreamSupport.stream(productRepo.findByActive(true).spliterator(), false).toList();
    Collections.shuffle(actives);
    List<OrderItem> items = actives.stream().limit(Math.max(1, n)).map(p ->
        new OrderItem(p.getId(), 1, p.getPrice())
    ).toList();

    String userId = userRepo.findByEmail(me.getName()).map(u -> u.getId()).orElse("anonymous");
    Order draft = Order.builder()
        .id(UUID.randomUUID().toString())
        .userId(userId)
        .items(items)
        .subtotal(items.stream().map(i -> i.getUnitPrice().multiply(BigDecimal.valueOf(i.getQty())))
            .reduce(BigDecimal.ZERO, BigDecimal::add))
        .randomOrder(true)
        .createdAt(Instant.now())
        .status("CREATED")
        .build();

    boolean frequent = userRepo.findById(userId).map(u -> (u.getCompletedOrders() != null && u.getCompletedOrders() >= 5)).orElse(false);
    draft.setTotal(pricingService.computeTotal(draft, frequent));
    orderRepo.save(draft);
    metricsService.bump(draft);
    return draft;
  }

  @PostMapping @Audited
  public ResponseEntity<Order> create(@RequestBody Order draft, Principal me) {
    if (draft.getItems() == null || draft.getItems().isEmpty()) return ResponseEntity.badRequest().build();
    draft.setId(UUID.randomUUID().toString());
    draft.setUserId(userRepo.findByEmail(me.getName()).map(u -> u.getId()).orElse("anonymous"));
    draft.setCreatedAt(Instant.now());
    draft.setRandomOrder(Boolean.TRUE.equals(draft.getRandomOrder()));
    BigDecimal subtotal = draft.getItems().stream().map(i -> i.getUnitPrice().multiply(BigDecimal.valueOf(i.getQty())))
        .reduce(BigDecimal.ZERO, BigDecimal::add);
    draft.setSubtotal(subtotal);
    boolean frequent = userRepo.findById(draft.getUserId()).map(u -> (u.getCompletedOrders() != null && u.getCompletedOrders() >= 5)).orElse(false);
    draft.setTotal(pricingService.computeTotal(draft, frequent));
    draft.setStatus("CREATED");
    orderRepo.save(draft);
    metricsService.bump(draft);
    return ResponseEntity.ok(draft);
  }
}
