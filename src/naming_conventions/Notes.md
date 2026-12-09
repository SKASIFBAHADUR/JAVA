# Java Naming Conventions

## 1. Introduction

Naming conventions are standard guidelines used when naming classes, variables, methods, packages, interfaces, constants, and other Java elements.

They help developers write code that is:

- Readable
- Consistent
- Maintainable
- Easy to understand
- Easier to collaborate on

**Important:** Naming conventions are generally recommendations, not compiler-enforced rules.

---

## 2. Class Names — PascalCase

- Start with an uppercase letter.
- Every new word starts with an uppercase letter.
- Avoid underscores between words.

Examples:

```java
class BankAccount {
}

class EmployeeDetails {
}

class PaymentService {
}
```

Incorrect or discouraged:

```java
class bankaccount {
}

class bank_account {
}

class bankAccount {
}
```

---

## 3. Variable Names — camelCase

- Start with a lowercase letter.
- Every subsequent word starts with an uppercase letter.
- Use meaningful names that describe the stored data.

Examples:

```java
int age;

String firstName;

double accountBalance;

boolean isActive;
```

Incorrect or discouraged:

```java
int Age;

String first_name;

double ACCOUNTBALANCE;
```

---

## 4. Method Names — camelCase

- Start with a lowercase letter.
- Use uppercase letters for subsequent words.
- Prefer names that describe an action or behavior.
- Methods commonly begin with verbs.

Examples:

```java
void calculateSalary() {
}

void createUser() {
}

void sendEmail() {
}

boolean isEligible() {
}
```

A method name should communicate what the method performs.

---

## 5. Constants — UPPER_SNAKE_CASE

Constants are commonly declared using `static final`.

Naming rules:

- Use uppercase letters.
- Separate multiple words using underscores.
- Choose meaningful names.

Examples:

```java
static final int MAX_RETRY_COUNT = 3;

static final double PI = 3.14159;

static final String APPLICATION_NAME = "BankingApp";
```

---

## 6. Package Names — lowercase

- Package names should contain lowercase letters.
- Multiple words are commonly written together without spaces or underscores.
- Reverse-domain naming is commonly used to help avoid package-name conflicts.

Examples:

```java
package banking;

package com.bank.account;

package com.company.paymentservice;
```

Incorrect or discouraged:

```java
package Banking;

package com.Bank.Account;
```

---

## 7. Interface Names — PascalCase

Interface names follow the same naming convention as class names.

Examples:

```java
interface PaymentProcessor {
}

interface UserRepository {
}

interface Runnable {
}
```

Prefer names that communicate a role, capability, or contract.

---

## 8. Enum Names and Enum Constants

### Enum type — PascalCase

### Enum constants — UPPER_SNAKE_CASE

Example:

```java
enum PaymentStatus {
    PENDING,
    COMPLETED,
    FAILED
}
```

- `PaymentStatus` follows PascalCase.
- `PENDING`, `COMPLETED`, and `FAILED` follow UPPER_SNAKE_CASE.

---

## 9. Generic Type Parameters

Generic type parameters commonly use single uppercase letters.

Example:

```java
class Box<T> {

    private T value;

}
```

Common generic type parameter letters:

| Letter | Meaning |
|---|---|
| T | Type |
| E | Element |
| K | Key |
| V | Value |
| N | Number |
| R | Result |

Example:

```java
interface Converter<S, T> {

    T convert(S source);

}
```

---

## 10. Naming Convention Summary

| Java Element | Convention | Example |
|---|---|---|
| Class | PascalCase | `BankAccount` |
| Interface | PascalCase | `PaymentProcessor` |
| Variable | camelCase | `accountBalance` |
| Method | camelCase | `calculateSalary()` |
| Constant | UPPER_SNAKE_CASE | `MAX_SIZE` |
| Package | lowercase | `com.bank.account` |
| Enum | PascalCase | `PaymentStatus` |
| Enum constant | UPPER_SNAKE_CASE | `COMPLETED` |
| Generic type | Single uppercase letter | `T`, `E`, `K`, `V` |

---

## 11. Naming Convention vs Java Compiler Rules

Naming conventions are different from Java syntax rules.

Example:

```java
class bankaccount {

    int AccountBalance;

    void CalculateSalary() {

        System.out.println(AccountBalance);

    }
}
```

This is valid Java code and can compile successfully, even though its names do not follow standard Java naming conventions.

**Remember:**

- Java syntax rules determine whether code is valid.
- Naming conventions determine whether code follows standard Java style.
- Following conventions improves readability and maintainability.

---

## 12. Best Practices

1. Use meaningful and descriptive names.
2. Avoid unnecessary abbreviations.
3. Follow camelCase for variables and methods.
4. Follow PascalCase for classes and interfaces.
5. Use UPPER_SNAKE_CASE for constants and enum constants.
6. Keep package names lowercase.
7. Be consistent throughout the codebase.
8. Prefer clarity over unnecessarily short names.

### Final Takeaway

Java naming conventions establish a consistent naming style across a codebase. They make code easier to read, understand, maintain, and collaborate on, even though most naming conventions are not enforced by the compiler.