package com.example.auth;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {
   private static final String SECRET = "changeit-changeit-changeit-changeit";
   private static final long EXPIRATION_MS = 3600_000; // 1 hour

   private final Key signingKey = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
   private final Map<String, String> users = new HashMap<>();

   public AuthService() {
      register("admin", "password");
   }

   public void register(String username, String password) {
      if (users.containsKey(username)) {
         throw new IllegalArgumentException("User already exists");
      }
      users.put(username, password);
   }

   public String login(String username, String password) {
      if (users.containsKey(username) && users.get(username).equals(password)) {
         Date now = new Date();
         Date expiry = new Date(now.getTime() + EXPIRATION_MS);

         return Jwts.builder()
               .setSubject(username)
               .setIssuedAt(now)
               .setExpiration(expiry)
               .signWith(signingKey, SignatureAlgorithm.HS256)
               .compact();
      }
      return null;
   }

   public boolean validateToken(String token) {
      if (token == null) {
         return false;
      }
      try {
         Jwts.parserBuilder()
               .setSigningKey(signingKey)
               .build()
               .parseClaimsJws(token);
         return true;
      } catch (Exception e) {
         return false;
      }
   }

   public String getUsernameForToken(String token) {
      if (token == null) {
         return null;
      }
      try {
         Claims claims = Jwts.parserBuilder()
               .setSigningKey(signingKey)
               .build()
               .parseClaimsJws(token)
               .getBody();
         return claims.getSubject();
      } catch (Exception e) {
         return null;
      }
   }
}
