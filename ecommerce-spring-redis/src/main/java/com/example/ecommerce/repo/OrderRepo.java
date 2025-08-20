package com.example.ecommerce.repo;

import com.example.ecommerce.model.Order;
import org.springframework.data.repository.CrudRepository;

public interface OrderRepo extends CrudRepository<Order, String> {
  Iterable<Order> findByUserId(String userId);
}
