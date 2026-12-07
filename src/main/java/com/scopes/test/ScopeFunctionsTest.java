package com.scopes.test;

import com.scopes.ObjectScope;
import com.scopes.ScopeFunctions;

public class ScopeFunctionsTest {

  public static void main(String[] args) {

    System.out.println("=== TEST OBJECT SCOPE ===");

    User user = ObjectScope
        .create(User::new)
        .apply(u -> u.setName("Daniel"))
        .apply(u -> u.setEmail("daniel@example.com"))
        .also(u -> System.out.println("Usuario configurado"))
        .get();

    System.out.println(user);

    String description = ObjectScope
        .of(user)
        .with(u -> u.getName() + " - " + u.getEmail());

    System.out.println("Descripción: " + description);

    System.out.println("\n=== TEST SCOPE FUNCTIONS ===");

    User anotherUser = ScopeFunctions.apply(
        new User(),
        u -> {
          u.setName("Ana");
          u.setEmail("ana@example.com");
        }
    );

    System.out.println(anotherUser);

    String name = ScopeFunctions.let(
        anotherUser,
        User::getName
    );

    System.out.println("Nombre obtenido: " + name);

    System.out.println("\n=== TEST COMPLETADO ===");
  }

  private static class User {

    private String name;
    private String email;

    public void setName(String name) {
      this.name = name;
    }

    public void setEmail(String email) {
      this.email = email;
    }

    public String getName() {
      return name;
    }

    public String getEmail() {
      return email;
    }

    @Override
    public String toString() {
      return "User{" +
          "name='" + name + '\'' +
          ", email='" + email + '\'' +
          '}';
    }
  }
}
