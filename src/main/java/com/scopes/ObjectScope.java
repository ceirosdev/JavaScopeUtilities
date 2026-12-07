package com.scopes;

import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * Encapsula un objeto y proporciona operaciones de alcance
 * inspiradas en las scope functions de Kotlin.
 *
 * @param <T> tipo del objeto encapsulado
 */
public final class ObjectScope<T> {

  private final T object;

  private ObjectScope(T object) {
    this.object = Objects.requireNonNull(
        object,
        "The scoped object cannot be null"
    );
  }

  /**
   * Crea un ámbito a partir de un objeto existente.
   */
  public static <T> ObjectScope<T> of(T object) {
    return new ObjectScope<>(object);
  }

  /**
   * Crea un objeto y lo encapsula en un ámbito.
   */
  public static <T> ObjectScope<T> create(Supplier<T> supplier) {
    Objects.requireNonNull(supplier, "Supplier cannot be null");
    return of(supplier.get());
  }

  /**
   * Ejecuta una operación sobre el objeto y devuelve el mismo ámbito.
   */
  public ObjectScope<T> apply(Consumer<? super T> action) {
    Objects.requireNonNull(action, "Action cannot be null");
    action.accept(object);
    return this;
  }

  /**
   * Ejecuta una operación secundaria y devuelve el mismo ámbito.
   */
  public ObjectScope<T> also(Consumer<? super T> action) {
    Objects.requireNonNull(action, "Action cannot be null");
    action.accept(object);
    return this;
  }

  /**
   * Ejecuta una función sobre el objeto y devuelve su resultado.
   */
  public <R> R with(Function<? super T, ? extends R> function) {
    Objects.requireNonNull(function, "Function cannot be null");
    return function.apply(object);
  }

  /**
   * Ejecuta una función sobre el objeto y devuelve su resultado.
   */
  public <R> R run(Function<? super T, ? extends R> function) {
    Objects.requireNonNull(function, "Function cannot be null");
    return function.apply(object);
  }

  /**
   * Transforma el objeto encapsulado en otro ámbito.
   */
  public <R> ObjectScope<R> map(
      Function<? super T, ? extends R> mapper
  ) {
    Objects.requireNonNull(mapper, "Mapper cannot be null");
    return ObjectScope.of(mapper.apply(object));
  }

  /**
   * Transforma el objeto utilizando otra operación de ámbito.
   */
  public <R> ObjectScope<R> flatMap(
      Function<? super T, ObjectScope<R>> mapper
  ) {
    Objects.requireNonNull(mapper, "Mapper cannot be null");
    return Objects.requireNonNull(
        mapper.apply(object),
        "Mapped scope cannot be null"
    );
  }

  /**
   * Devuelve el objeto encapsulado.
   */
  public T get() {
    return object;
  }

  /**
   * Devuelve el objeto encapsulado.
   */
  public T build() {
    return object;
  }

  /**
   * Ejecuta una operación sin devolver el ámbito.
   */
  public void execute(Consumer<? super T> action) {
    Objects.requireNonNull(action, "Action cannot be null");
    action.accept(object);
  }

  /**
   * Ejecuta una operación secundaria y devuelve el objeto.
   */
  public T peek(Consumer<? super T> action) {
    Objects.requireNonNull(action, "Action cannot be null");
    action.accept(object);
    return object;
  }

  /**
   * Devuelve la clase del objeto encapsulado.
   */
  public Class<?> getType() {
    return object.getClass();
  }

  @Override
  public String toString() {
    return "ObjectScope{" +
        "object=" + object +
        '}';
  }
}
