package com.example.ecommerce.repo;

import com.example.ecommerce.model.Product;
import java.util.Optional;
import org.springframework.data.repository.CrudRepository;

public interface ProductRepo extends CrudRepository<Product, String> {
  Iterable<Product> findByActive(Boolean active);
  Iterable<Product> findByNameContainsIgnoreCase(String q);
  Iterable<Product> findByCategory(String category);
  Optional<Product> findBySku(String sku);
}
