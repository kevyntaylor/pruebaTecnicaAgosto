package com.example.ecommerce.controller;

import com.example.ecommerce.model.User;
import com.example.ecommerce.repo.UserRepo;
import com.example.ecommerce.security.JwtUtil;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.util.Map;
import java.util.UUID;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Validated
public class AuthController {
  private final UserRepo userRepo;
  private final PasswordEncoder encoder;
  private final AuthenticationManager authManager;
  private final JwtUtil jwt;

  @PostMapping("/register")
  public ResponseEntity<?> register(@RequestBody @Validated RegisterReq req) {
    if (userRepo.findByEmail(req.getEmail()).isPresent()) {
      return ResponseEntity.badRequest().body(Map.of("error", "email already registered"));
    }
    User u = User.builder()
        .id(UUID.randomUUID().toString())
        .email(req.getEmail())
        .passwordHash(encoder.encode(req.getPassword()))
        .role(req.getRole() == null ? "USER" : req.getRole())
        .completedOrders(0)
        .build();
    userRepo.save(u);
    return ResponseEntity.ok(Map.of("id", u.getId(), "email", u.getEmail(), "role", u.getRole()));
  }

  @PostMapping("/login")
  public ResponseEntity<?> login(@RequestBody @Validated LoginReq req) {
    Authentication auth = authManager.authenticate(new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword()));
    String token = jwt.generate(req.getEmail(), Map.of("role", "USER"));
    return ResponseEntity.ok(Map.of("token", token));
  }

  @Data
  public static class RegisterReq {
    @Email @NotBlank private String email;
    @NotBlank private String password;
    private String role;
  }

  @Data
  public static class LoginReq {
    @Email @NotBlank private String email;
    @NotBlank private String password;
  }
}
