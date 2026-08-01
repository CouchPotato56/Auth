package com.example.auth.controller;

import com.example.auth.AuthService;
import com.example.auth.model.LoginRequest;
import com.example.auth.model.TokenValidationRequest;
import com.example.auth.model.TokenValidationResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

   private final AuthService authService;

   @Autowired
   public AuthController(AuthService authService) {
      this.authService = authService;
   }

   @PostMapping("/login")
   public ResponseEntity<String> login(@RequestBody LoginRequest request) {
      String token = authService.login(request.getUsername(), request.getPassword());
      if (token == null) {
         return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
      }
      return ResponseEntity.ok(token);
   }

   @PostMapping("/validate-token")
   public ResponseEntity<TokenValidationResponse> validateToken(@RequestBody TokenValidationRequest request) {
      boolean valid = authService.validateToken(request.getToken());
      String username = valid ? authService.getUsernameForToken(request.getToken()) : null;
      return ResponseEntity.ok(new TokenValidationResponse(valid, username));
   }
}
