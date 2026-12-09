# Default Access Modifier (Package-Private) in Java

## 1. Definition

Default access modifier is applied automatically when a developer does not explicitly specify an access modifier (`public`, `private`, or `protected`) for a class member.

It is also called **package-private access**.

Its primary purpose is to restrict accessibility to classes belonging to the same package.

**Important:** `default` is not a keyword used to declare package-private access. It simply means no explicit access modifier is specified.

## 2. Accessibility Rules

A member with default access can be accessed by every class within the same package, regardless of whether the classes have an inheritance relationship.

| Scenario | Accessibility |
|---|---|
| Same class | Allowed |
| Different class in the same package | Allowed |
| Subclass in the same package | Allowed |
| Different package, no inheritance | Not allowed |
| Subclass in a different package | Not allowed |
| Different package using composition | Not allowed |

## 3. Example: Same Package

**BankAccount.java**

```java
package bank;

public class BankAccount {

    int balance = 5000;

    void displayBalance() {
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

Both classes belong to the `bank` package. Therefore, ATM can access the default-access variable and method of BankAccount.

## 4. Example: Different Package Without Inheritance

**BankAccount.java**

```java
package bank;

public class BankAccount {

    int balance = 5000;

    void displayBalance() {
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

        System.out.println(account.balance); // Compilation error

        account.displayBalance(); // Compilation error
    }
}
```

**Explanation:**

Although BankAccount is public and can be imported, its default-access members cannot be accessed from another package.

Remember that class accessibility and member accessibility are two separate things.

## 5. Does Inheritance Change Default Accessibility?

No.

Inheritance does not bypass package-private access restrictions.

Example:

```java
// Package: bank
package bank;

public class BankAccount {

    int balance = 5000;

    void displayBalance() {
        System.out.println(balance);
    }
}
```

```java
// Package: customer
package customer;

import bank.BankAccount;

public class PremiumAccount extends BankAccount {

    public void display() {

        System.out.println(balance); // Compilation error

        displayBalance(); // Compilation error
    }
}
```

**Explanation:**

Although PremiumAccount extends BankAccount, they belong to different packages.

Therefore, PremiumAccount cannot directly access the default-access members of BankAccount.

Inheritance does not override access-modifier restrictions.

## 6. Can We Access Default Members Through Public Methods?

Yes.

```java
// Package: bank
package bank;

public class BankAccount {

    int balance = 5000;

    public void displayBalance() {
        System.out.println(balance);
    }
}
```

```java
// Package: customer
package customer;

import bank.BankAccount;

public class Customer {

    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        account.displayBalance(); // Works
    }
}
```

Output:

```text
5000
```

**Why does this work?**

- `displayBalance()` is public, so another package can call it.
- The method executes inside BankAccount.
- Therefore, it can access its own default-access variable.
- Customer can invoke the public method but cannot directly access the default variable.

This demonstrates the difference between direct and indirect access.

## 7. Does Composition Change Default Accessibility?

No.

Composition (HAS-A relationship) does not grant access to default members across package boundaries.

The same package-access restrictions apply whether classes use inheritance, composition, or no relationship.

## 8. Default Access vs Other Access Modifiers

| Modifier | Same class | Same package | Different package subclass | Different package non-subclass |
|---|---|---|---|---|
| private | Yes | No | No | No |
| default | Yes | Yes | No | No |
| protected | Yes | Yes | Yes* | No |
| public | Yes | Yes | Yes | Yes |

*Protected access in another package has additional restrictions involving inheritance and reference types.

## 9. Why Does Default Access Exist?

Default access provides package-level encapsulation.

It allows related classes within a package to collaborate while preventing unrelated classes in other packages from directly accessing implementation details.

For example, a banking package may contain internal helper classes and methods that should not be exposed to the rest of the application.

## 10. Important Rules to Remember

1. Default access is applied when no explicit access modifier is specified.
2. It is also called package-private.
3. All classes within the same package can access default-access members.
4. Classes outside the package cannot directly access default-access members.
5. Inheritance does not bypass default-access restrictions.
6. Composition does not bypass default-access restrictions.
7. A public class can contain default-access variables, methods, and constructors.
8. A top-level class can have either public or package-private access.

## 11. Interview-Ready Explanation

"Default access modifier, also known as package-private, restricts the accessibility of class members to classes within the same package. Every class in that package can access those members regardless of inheritance or composition. Classes outside the package cannot directly access them. The relationship between classes does not change the accessibility rules of default access."

### Core Principle

**Access modifiers define accessibility independently of the relationship between classes. Inheritance and composition do not automatically grant access to restricted members.**