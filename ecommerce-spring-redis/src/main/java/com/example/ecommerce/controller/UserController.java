package com.example.ecommerce.controller;

import com.example.ecommerce.audit.Audited;
import com.example.ecommerce.model.User;
import com.example.ecommerce.repo.UserRepo;
import jakarta.validation.Valid;
import java.util.*;
import java.util.stream.StreamSupport;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
  private final UserRepo repo;

  @GetMapping
  public List<User> list() {
    return StreamSupport.stream(repo.findAll().spliterator(), false).toList();
  }

  @GetMapping("/me")
  public ResponseEntity<User> me(@AuthenticationPrincipal UserDetails me) {
    return repo.findByEmail(me.getUsername()).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
  }

  @GetMapping("/{id}")
  public ResponseEntity<User> get(@PathVariable String id) {
    return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
  }

  @PostMapping @Audited
  public User create(@RequestBody @Valid User u) {
    if (u.getId() == null || u.getId().isBlank()) u.setId(UUID.randomUUID().toString());
    if (u.getCompletedOrders() == null) u.setCompletedOrders(0);
    return repo.save(u);
  }

  @PutMapping("/{id}") @Audited
  public ResponseEntity<User> update(@PathVariable String id, @RequestBody @Valid User u) {
    if (!repo.existsById(id)) return ResponseEntity.notFound().build();
    u.setId(id);
    return ResponseEntity.ok(repo.save(u));
  }

  @DeleteMapping("/{id}") @Audited
  public ResponseEntity<?> delete(@PathVariable String id) {
    if (!repo.existsById(id)) return ResponseEntity.notFound().build();
    repo.deleteById(id);
    return ResponseEntity.noContent().build();
  }
}
