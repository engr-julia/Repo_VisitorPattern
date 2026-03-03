# Visitor Design Pattern – Telco Promo System (Correct GoF Implementation)

## 📌 Introduction

This project demonstrates the correct implementation of the **Visitor Design Pattern (Gang of Four version)** using a Telco Promo System scenario.

Three telecommunication providers offer different mobile subscription plans. Instead of placing all operations inside the `Telco` class, we use the Visitor pattern to separate operations from the object structure.

---

## 📌 UML Diagram

![Visitor Design Pattern - Telco Promo System](telco-visitor-uml.png)

---

## 📌 Problem Scenario

A customer is choosing between three mobile network providers:

### Smart
- 15 GB data
- ₱500 per month
- No unlimited calls and texts

### Globe
- 10 GB data
- ₱450 per month
- Includes unlimited calls and texts

### Ditto
- 8 GB data
- ₱400 per month
- Includes unlimited calls and texts

We want to perform different operations (display data allowance and unlimited call offers) without modifying the `Telco` class.

---

## 📌 Design Pattern Used

### Visitor Design Pattern (GoF)

The Visitor Pattern allows us to:

- Add new operations without modifying existing classes
- Separate business logic from object structure
- Follow the Open/Closed Principle
- Implement double dispatch

---

## 📌 Pattern Structure

### Element
- `TelcoSubscription`

### Concrete Element
- `Telco`

### Visitor Interface
- `PromoOffer`

### Concrete Visitors
- `TelcoAllowance`
- `UnliCallTextPackage`

### Client
- `TelcoPromo`

---

## 📌 How It Works

1. The `Telco` class implements `TelcoSubscription`.
2. The `accept()` method allows a visitor to access the object.
3. The visitor calls `visit(Telco telco)` using double dispatch.
4. Each concrete visitor performs a different operation:
   - `TelcoAllowance` → Displays data allowance details.
   - `UnliCallTextPackage` → Displays unlimited call/text details.

This ensures that new operations can be added without modifying the `Telco` class.

---

