# JavaScopeUtilities

**Java utilities inspired by Kotlin scope functions.**

JavaScopeUtilities is a lightweight Java library that provides utility methods inspired by Kotlin's scope functions, such as `apply`, `also`, `with`, `run`, and `let`.

The library offers a fluent API for configuring objects, executing operations, transforming values, and obtaining results through Java functional interfaces.

## Features

- Utility methods inspired by Kotlin scope functions.
- Fluent API through the `ObjectScope<T>` class.
- Static utility methods through `ScopeFunctions`.
- Uses Java functional interfaces (`Consumer`, `Function`, and `Supplier`).
- Compatible with Java 8 and later.
- No external runtime dependencies.

## Project structure

```text
JavaScopeUtilities/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── scopes/
│                   ├── test/
│                   │   └── ScopeFunctionsTest.java
│                   ├── ObjectScope.java
│                   └── ScopeFunctions.java
├── README.md
├── LICENSE
└── .gitignore
```

## Requirements

- Java 8 or later.
- A JDK to compile the source code.

## Main components

### ObjectScope<T>

`ObjectScope<T>` provides a fluent API for operating on an object through chained method calls.

| Method | Description |
|---|---|
| `of(T object)` | Creates a scope around an existing object. |
| `create(Supplier<T> supplier)` | Creates an object using a supplier and wraps it in a scope. |
| `apply(Consumer<? super T> block)` | Executes an operation on the object and returns the current scope. |
| `also(Consumer<? super T> block)` | Executes an additional operation and returns the current scope. |
| `with(Function<? super T, ? extends R> block)` | Executes an operation and returns its result. |
| `run(Function<? super T, ? extends R> block)` | Executes an operation and returns its result. |
| `map(Function<? super T, ? extends R> mapper)` | Transforms the wrapped object into a new scope. |
| `flatMap(Function<? super T, ObjectScope<R>> mapper)` | Transforms the wrapped object into another scope. |
| `get()` | Returns the wrapped object. |
| `build()` | Returns the wrapped object. |
| `execute(Consumer<? super T> action)` | Executes an operation on the wrapped object. |
| `peek(Consumer<? super T> action)` | Executes an operation and returns the wrapped object. |
| `getType()` | Returns the runtime class of the wrapped object. |

### ScopeFunctions

`ScopeFunctions` provides static utility methods for working with objects without explicitly creating an `ObjectScope` instance.

| Method | Description |
|---|---|
| `apply(T object, Consumer<? super T> block)` | Executes an operation and returns the original object. |
| `also(T object, Consumer<? super T> block)` | Executes an additional operation and returns the original object. |
| `with(T object, Function<? super T, ? extends R> block)` | Executes an operation and returns its result. |
| `run(T object, Function<? super T, ? extends R> block)` | Executes an operation and returns its result. |
| `let(T object, Function<? super T, ? extends R> block)` | Transforms an object and returns the function result. |
| `create(Supplier<T> supplier)` | Creates and returns an object using a supplier. |
| `scope(T object)` | Creates an `ObjectScope<T>` around an existing object. |

## Usage

### Using ObjectScope

```java
import com.scopes.ObjectScope;

public class Main {

    public static void main(String[] args) {

        User user = ObjectScope.create(User::new)
                .apply(u -> u.setName("Ceiro"))
                .also(u -> u.setEmail("ceiro@example.com"))
                .get();

        System.out.println(user);

        String description = ObjectScope.of(user)
                .with(u -> u.getName() + " - " + u.getEmail());

        System.out.println(description);
    }

    static class User {

        private String name;
        private String email;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        @Override
        public String toString() {
            return "User{name='" + name + "', email='" + email + "'}";
        }
    }
}
```

### Using ScopeFunctions

```java
import com.scopes.ScopeFunctions;

public class Main {

    public static void main(String[] args) {

        User user = new User();

        ScopeFunctions.apply(user, u -> {
            u.setName("Laura");
            u.setEmail("laura@example.com");
        });

        String description = ScopeFunctions.with(
                user,
                u -> u.getName() + " - " + u.getEmail()
        );

        System.out.println(description);
    }
}
```

## Important considerations

### Kotlin compatibility

This library is inspired by Kotlin scope functions, but it does not reproduce Kotlin's receiver-lambda mechanism.

Java requires explicitly referencing the object inside lambda expressions.

For example:

```java
user -> user.setName("Ceiro")
```

Unlike Kotlin, Java does not implicitly expose the object as the lambda receiver.

Furthermore, methods such as `apply` and `also`, as well as `with` and `run`, have equivalent execution behavior in this Java implementation. Their separate names are retained to provide a familiar API for developers coming from Kotlin.

### Object references and mutability

`ObjectScope<T>` wraps an existing object; it does not automatically create a copy.

Consequently:

- Changes made through the scope affect the original object when it is mutable.
- Other references to the same object observe those changes.
- `map()` does not automatically clone objects.
- Copying, when required, must be implemented explicitly by the supplied function.

### Null handling

The library uses `Objects.requireNonNull()` to validate required objects, suppliers, consumers, and functions.

Null wrapped objects and null results where a new scope is required are not supported.

### Thread safety

The library does not provide synchronization or thread-safety guarantees for wrapped objects.

Thread safety depends on the object being operated on and how it is accessed.

## Compilation

The source code can be compiled using a JDK 8 or later.

To compile the library targeting Java 8, use:

```powershell
javac --release 8 -encoding UTF-8 -d build/classes `
    src/main/java/com/scopes/ObjectScope.java `
    src/main/java/com/scopes/ScopeFunctions.java
```

To generate the JAR:

```powershell
jar --create `
    --file build/java-scope-utilities-1.0.0.jar `
    -C build/classes .
```

The resulting JAR contains the compiled library classes and can be added to another Java project's classpath.

## Integration

### Using the JAR directly

Add `java-scope-utilities-1.0.0.jar` to your project's classpath or configure it as a library in your IDE.

Then import the required classes:

```java
import com.scopes.ObjectScope;
import com.scopes.ScopeFunctions;
```

### Using Gradle

If the library is available in your local Maven repository, add the following dependency to your `build.gradle.kts`:

```kotlin
repositories {
    mavenLocal()
    mavenCentral()
}

dependencies {
    implementation("com.scopes:java-scope-utilities:1.0.0")
}
```

This configuration assumes the library has been installed in the local Maven repository. It does not imply that the artifact is published to Maven Central.

## Testing

The project includes a test class, `ScopeFunctionsTest.java`, containing examples for testing the library's functionality.

The library has also been tested from independent Java and Gradle projects to verify that its generated JAR can be consumed outside the original IntelliJ IDEA project.

## Version

**Current version:** `1.0.0`

## License

This project is licensed under the **MIT License**.

You are free to use, copy, modify, merge, publish, distribute, sublicense, and/or sell copies of this software, subject to the conditions of the MIT License.

See the [LICENSE](LICENSE) file for the complete license text.

---

**JavaScopeUtilities** — Kotlin-inspired scope utilities for Java.