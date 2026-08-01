package com.example.auth.config;

import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

   public String getApiTitle() {
      return "Auth API";
   }
}
