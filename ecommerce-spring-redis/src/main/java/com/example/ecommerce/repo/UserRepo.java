package com.example.ecommerce.repo;

import com.example.ecommerce.model.User;
import java.util.Optional;
import org.springframework.data.repository.CrudRepository;

public interface UserRepo extends CrudRepository<User, String> {
  Optional<User> findByEmail(String email);
}
