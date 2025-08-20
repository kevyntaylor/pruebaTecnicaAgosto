package com.example.ecommerce.controller;

import com.example.ecommerce.audit.Audited;
import com.example.ecommerce.model.Product;
import com.example.ecommerce.repo.ProductRepo;
import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.StreamSupport;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {
  private final ProductRepo repo;

  @GetMapping
  public List<Product> list() {
    return StreamSupport.stream(repo.findAll().spliterator(), false).toList();
  }

  @GetMapping("/{id}")
  public ResponseEntity<Product> get(@PathVariable String id) {
    return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
  }

  @PostMapping @Audited
  public Product create(@RequestBody @Valid Product p) {
    if (p.getId() == null || p.getId().isBlank()) p.setId(UUID.randomUUID().toString());
    return repo.save(p);
  }

  @PutMapping("/{id}") @Audited
  public ResponseEntity<Product> update(@PathVariable String id, @RequestBody @Valid Product p) {
    if (!repo.existsById(id)) return ResponseEntity.notFound().build();
    p.setId(id);
    return ResponseEntity.ok(repo.save(p));
  }

  @DeleteMapping("/{id}") @Audited
  public ResponseEntity<?> delete(@PathVariable String id) {
    if (!repo.existsById(id)) return ResponseEntity.notFound().build();
    repo.deleteById(id);
    return ResponseEntity.noContent().build();
  }

  @GetMapping("/search")
  public List<Product> search(@RequestParam Optional<String> q,
                              @RequestParam Optional<String> category,
                              @RequestParam Optional<Boolean> active,
                              @RequestParam Optional<BigDecimal> minPrice,
                              @RequestParam Optional<BigDecimal> maxPrice) {
    Iterable<Product> base = q.<Iterable<Product>>map(repo::findByNameContainsIgnoreCase)
        .orElseGet(() -> repo.findAll());
    return StreamSupport.stream(base.spliterator(), false)
        .filter(p -> category.map(c -> c.equalsIgnoreCase(p.getCategory())).orElse(true))
        .filter(p -> active.map(a -> a.equals(p.getActive())).orElse(true))
        .filter(p -> minPrice.map(m -> p.getPrice().compareTo(m) >= 0).orElse(true))
        .filter(p -> maxPrice.map(M -> p.getPrice().compareTo(M) <= 0).orElse(true))
        .toList();
  }
}
