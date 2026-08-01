package com.example.auth;

public class Main {
   public static void main(String[] args) {
      AuthService authService = new AuthService();

      authService.register("user1", "password1");
      authService.register("user2", "password2");

      System.out.println(authService.login("user1", "password1"));
      System.out.println(authService.login("user2", "wrongpassword"));
   }
}
