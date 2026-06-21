# Amazon OOP Store (Java Swing)

A self-contained desktop e-commerce demo built with **plain Java + Swing/AWT** for the
Fundamentals of OOP course. No Spring Boot, no Firebase, no Stripe, and no third-party
libraries — only the standard JDK.

It mirrors the same domain as the web project (users, products, cart, orders) and adds a
hand-rolled **JWT (HS256)** auth flow plus **basic CRUD** for products.

## Features

- Sign in / register with salted SHA-256 password hashing
- JWT issued on login (HMAC-SHA256, signed and verified with the standard `javax.crypto` API)
- Role based access: `USER` shops, `ADMIN` also manages the catalogue
- Shop tab: browse products, choose a quantity, add to cart
- Cart tab: review lines, remove items, see the running total, pay now
- Orders tab: every checkout becomes an order tied to the signed-in user
- Manage Products tab (admin only): create, update and delete products

## Architecture

```
model       domain types (User, Product, CartItem, Order, OrderItem) + Identifiable
repository  generic Repository<T> + in-memory base + concrete repositories
auth        Jwt, PasswordHasher, Session, minimal Json helper
service     AuthService, ProductService, CartService, OrderService
ui          Swing frames and panels (Refreshable tabs)
app         AppContext composition root with seed data
```

The design leans on core OOP ideas: interfaces (`Repository`, `Identifiable`,
`Refreshable`), an abstract base class (`InMemoryRepository`), generics, encapsulation,
and polymorphic tab refreshing.

## Requirements

- JDK 17 or newer (`java` and `javac` on your PATH)

## Run

On macOS / Linux / Git Bash:

```bash
./run.sh
```

On Windows (cmd):

```bat
run.bat
```

Or manually:

```bash
javac -d out $(find src -name "*.java")
java -cp out com.wabi.amazon.swing.Main
```

## Demo accounts

| Email             | Password | Role  |
|-------------------|----------|-------|
| admin@amazon.com  | admin123 | ADMIN |
| user@amazon.com   | user123  | USER  |

Data is kept in memory, so it resets every time the app starts.
