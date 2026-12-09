# Public Access Modifier in Java

## 1. Definition

The `public` access modifier provides the widest accessibility in Java.

A public class or member can be accessed from anywhere in the codebase, provided the declaring type is accessible and other Java language and module restrictions are satisfied.

Its primary purpose is to expose functionality that needs to be accessible to other classes and packages.

## 2. Accessibility Rules

| Scenario | Accessibility |
|---|---|
| Same class | Allowed |
| Different class in the same package | Allowed |
| Subclass in the same package | Allowed |
| Non-subclass in the same package | Allowed |
| Subclass in a different package | Allowed |
| Non-subclass in a different package | Allowed |

**Important:** Public accessibility does not depend on inheritance, composition, or package boundaries.

## 3. Example: Public Access Within the Same Package

**BankAccount.java**

```java
package bank;

public class BankAccount {

    public int balance = 5000;

    public void displayBalance() {
        System.out.println(balance);
    }
}
```

**ATM.java**

```java
package bank;

public class ATM {

    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        System.out.println(account.balance);

        account.displayBalance();
    }
}
```

Output:

```text
5000
5000
```

**Explanation:**

Both classes belong to the same package.

Since the class, variable, and method are public, they are accessible.

## 4. Example: Public Access Across Different Packages

**BankAccount.java**

```java
package bank;

public class BankAccount {

    public int balance = 5000;

    public void displayBalance() {
        System.out.println(balance);
    }
}
```

**Customer.java**

```java
package customer;

import bank.BankAccount;

public class Customer {

    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        System.out.println(account.balance);

        account.displayBalance();
    }
}
```

Output:

```text
5000
5000
```

**Explanation:**

1. BankAccount belongs to the `bank` package.
2. Customer belongs to the `customer` package.
3. BankAccount is declared public.
4. Its variable and method are also public.
5. Customer can import and access the class and its public members.

Public members can be accessed across package boundaries without requiring inheritance.

## 5. Does Inheritance Affect Public Accessibility?

No.

Public members are accessible to subclasses regardless of package boundaries.

Example:

```java
package bank;

public class BankAccount {

    public int balance = 5000;

    public void displayBalance() {
        System.out.println(balance);
    }
}
```

```java
package customer;

import bank.BankAccount;

public class PremiumAccount extends BankAccount {

    public void showDetails() {

        System.out.println(balance);

        displayBalance();
    }
}
```

Both statements work.

**Explanation:**

PremiumAccount inherits from BankAccount, and its members are public.

However, inheritance is not required for accessing public members.

## 6. Does Composition Affect Public Accessibility?

No.

Public members can also be accessed through composition.

Example:

```java
package customer;

import bank.BankAccount;

public class Customer {

    private BankAccount account = new BankAccount();

    public void display() {

        System.out.println(account.balance);

        account.displayBalance();
    }
}
```

Both statements work.

**Explanation:**

Customer has a BankAccount object.

Since the members are public, Customer can access them even though there is no inheritance relationship.

## 7. Important: Public Class vs Public Members

A public class does not automatically make all its members public.

Each class member has its own access modifier.

Example:

```java
package bank;

public class BankAccount {

    int balance = 5000; // Default access

    private int accountId = 101;

    public void displayBalance() {
        System.out.println(balance);
    }
}
```

From another package:

```java
package customer;

import bank.BankAccount;

public class Customer {

    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        account.displayBalance(); // WORKS

        System.out.println(account.balance); // ERROR

        System.out.println(account.accountId); // ERROR
    }
}
```

**Explanation:**

- BankAccount is public, so it can be accessed from another package.
- `displayBalance()` is public, so it can be called.
- `balance` has default access, so it cannot be accessed directly from another package.
- `accountId` is private, so it cannot be accessed directly outside its declaring class.

Therefore, class accessibility and member accessibility are independent.

## 8. Public Top-Level Classes

A top-level class can be declared using either:

1. `public`
2. No explicit access modifier (package-private).

Example:

```java
public class BankAccount {

}
```

A Java source file containing a public top-level class must have the same name as that public class.

Example:

```text
BankAccount.java
```

```java
public class BankAccount {

}
```

You cannot declare multiple public top-level classes in one source file.

**Note:** Nested classes can use all four access modifiers.

## 9. Why Does Public Access Exist?

Public access allows developers to expose functionality to other parts of an application.

For example, in a banking application:

- BankAccount exposes a public `deposit()` method.
- PaymentService can call that method.
- TransactionService can also call that method.
- Other packages can reuse the exposed functionality.

Public access is commonly used for reusable classes, service methods, APIs, and application entry points.

## 10. Comparison of All Four Access Modifiers

| Scenario | Private | Default | Protected | Public |
|---|---|---|---|---|
| Same class | Yes | Yes | Yes | Yes |
| Same package | No* | Yes | Yes | Yes |
| Different package, subclass | No | No | Yes** | Yes |
| Different package, non-subclass | No | No | No | Yes |

*Private members are accessible within their declaring class, including permitted nested-class access.

**Protected access across packages has additional restrictions involving inheritance and reference types.

## 11. Important Rules to Remember

1. Public provides the widest accessibility in Java.
2. Public members can be accessed from different packages.
3. Inheritance is not required to access public members.
4. Composition is not required to access public members.
5. A public class can contain private, default, protected, and public members.
6. Making a class public does not automatically make its members public.
7. A public top-level class must have the same name as its source file.
8. A source file cannot contain multiple public top-level classes.
9. Module-system restrictions and type accessibility can still affect whether public members are reachable.

## 12. Interview-Ready Explanation

"Public is the widest access modifier in Java. It allows classes and members to be accessed from anywhere, provided their declaring types are accessible and other language and module restrictions are satisfied. Its accessibility is independent of package boundaries, inheritance, and composition."

### Core Principle

**Public means unrestricted access at the Java access-modifier level, subject to the accessibility of the declaring type and other language or module restrictions.**