package com.scopes;

import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * Funciones de alcance estáticas inspiradas en Kotlin.
 *
 * Permite ejecutar operaciones sobre objetos sin necesidad
 * de crear explícitamente un ObjectScope.
 */
public final class ScopeFunctions {

  private ScopeFunctions() {
    // Evita la instanciación de esta clase utilitaria.
  }

  /**
   * Ejecuta una operación sobre el objeto y devuelve el mismo objeto.
   *
   * Equivalente conceptual a Kotlin apply.
   */
  public static <T> T apply(T object, Consumer<? super T> action) {
    Objects.requireNonNull(object, "Object cannot be null");
    Objects.requireNonNull(action, "Action cannot be null");

    action.accept(object);
    return object;
  }

  /**
   * Ejecuta una operación secundaria y devuelve el mismo objeto.
   *
   * Equivalente conceptual a Kotlin also.
   */
  public static <T> T also(T object, Consumer<? super T> action) {
    Objects.requireNonNull(object, "Object cannot be null");
    Objects.requireNonNull(action, "Action cannot be null");

    action.accept(object);
    return object;
  }

  /**
   * Ejecuta una función sobre el objeto y devuelve el resultado.
   *
   * Equivalente conceptual a Kotlin with.
   */
  public static <T, R> R with(
      T object,
      Function<? super T, ? extends R> function
  ) {
    Objects.requireNonNull(object, "Object cannot be null");
    Objects.requireNonNull(function, "Function cannot be null");

    return function.apply(object);
  }

  /**
   * Ejecuta una función sobre el objeto y devuelve el resultado.
   *
   * Equivalente conceptual a Kotlin run.
   */
  public static <T, R> R run(
      T object,
      Function<? super T, ? extends R> function
  ) {
    Objects.requireNonNull(object, "Object cannot be null");
    Objects.requireNonNull(function, "Function cannot be null");

    return function.apply(object);
  }

  /**
   * Ejecuta una función sobre el objeto y devuelve el resultado.
   *
   * Equivalente conceptual a Kotlin let.
   */
  public static <T, R> R let(
      T object,
      Function<? super T, ? extends R> function
  ) {
    Objects.requireNonNull(object, "Object cannot be null");
    Objects.requireNonNull(function, "Function cannot be null");

    return function.apply(object);
  }

  /**
   * Crea un objeto mediante un Supplier.
   */
  public static <T> T create(Supplier<T> supplier) {
    Objects.requireNonNull(supplier, "Supplier cannot be null");

    return Objects.requireNonNull(
        supplier.get(),
        "Created object cannot be null"
    );
  }

  /**
   * Envuelve un objeto en un ObjectScope.
   */
  public static <T> ObjectScope<T> scope(T object) {
    return ObjectScope.of(object);
  }
}
