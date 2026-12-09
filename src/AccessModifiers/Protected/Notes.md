# Protected Access Modifier in Java

## 1. Definition

The `protected` access modifier allows class members (variables, methods, and constructors) to be accessed:

1. Within the same class.
2. By all classes within the same package.
3. By subclasses belonging to different packages, subject to certain restrictions.

The main purpose of protected access is to allow subclasses to access inherited implementation details while restricting unrelated classes in other packages.

## 2. Accessibility Rules

| Scenario | Accessibility |
|---|---|
| Same class | Allowed |
| Different class in the same package | Allowed |
| Subclass in the same package | Allowed |
| Non-subclass in the same package | Allowed |
| Subclass in a different package | Allowed, with restrictions |
| Non-subclass in a different package | Not allowed |

## 3. Example: Protected Access Within the Same Package

**BankAccount.java**

```java
package bank;

public class BankAccount {

    protected int balance = 5000;

    protected void displayBalance() {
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

Protected members can be accessed by every class within the same package, regardless of whether inheritance exists.

## 4. Protected Access Through Inheritance Across Packages

**BankAccount.java**

```java
package bank;

public class BankAccount {

    protected int balance = 5000;

    protected void displayBalance() {
        System.out.println(balance);
    }
}
```

**PremiumAccount.java**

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

1. PremiumAccount extends BankAccount.
2. They belong to different packages.
3. The parent class members are protected.
4. Java allows a subclass to access inherited protected members across package boundaries.

Inheritance provides this additional access.

## 5. Protected Access Without Inheritance Across Packages

Consider another class:

**Customer.java**

```java
package customer;

import bank.BankAccount;

public class Customer {

    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        System.out.println(account.balance); // ERROR

        account.displayBalance(); // ERROR
    }
}
```

**Explanation:**

Although Customer can import and instantiate the public BankAccount class, it cannot access its protected members.

Why?

- Both classes belong to different packages.
- Customer does not extend BankAccount.
- Protected access across packages is available through subclassing, not ordinary object access.

## 6. Important: Protected Access Through Different Reference Types

This is one of the most important rules of protected access in Java.

When a subclass belongs to a different package, it cannot access inherited protected instance members through an arbitrary parent-class reference.

Consider:

```java
package customer;

import bank.BankAccount;

public class PremiumAccount extends BankAccount {

    public void test() {

        System.out.println(balance);         // WORKS

        System.out.println(this.balance);    // WORKS

        BankAccount account = new BankAccount();

        System.out.println(account.balance); // ERROR
    }
}
```

### Why do the first two statements work?

**Case 1: balance**

```java
System.out.println(balance);
```

Java resolves balance to the inherited protected field from BankAccount.

PremiumAccount inherits this member, so it can access it.

**Case 2: this.balance**

```java
System.out.println(this.balance);
```

`this` represents the current PremiumAccount object.

That object inherits the protected balance field from BankAccount.

Therefore, access is allowed.

### Why does the third statement fail?

```java
BankAccount account = new BankAccount();

System.out.println(account.balance);
```

Here, the reference variable account has the compile-time type BankAccount.

Java does not allow a subclass in another package to access the protected member through an arbitrary parent-class reference.

### What if we change the reference type?

```java
PremiumAccount account = new PremiumAccount();

System.out.println(account.balance); // WORKS
```

This works because the reference type is PremiumAccount, which is the subclass accessing its inherited protected member.

### Important Rule

When accessing inherited protected instance members from a subclass in another package:

- `this.member` → Allowed.
- `member` → Allowed.
- `SubclassReference.member` → Allowed.
- `ParentReference.member` → Not allowed.

The reference's compile-time type matters, not merely the actual runtime object type.

## 7. Object Type vs Reference Type

Consider:

```java
BankAccount account1 = new PremiumAccount();

PremiumAccount account2 = new PremiumAccount();
```

| Variable | Reference type | Actual object type |
|---|---|---|
| account1 | BankAccount | PremiumAccount |
| account2 | PremiumAccount | PremiumAccount |

Inside PremiumAccount, accessing `balance` through:

```java
account1.balance; // ERROR

account2.balance; // WORKS
```

The restriction is based on the reference's compile-time type.

## 8. Does Composition Change Protected Accessibility?

No.

Composition (HAS-A relationship) does not grant access to protected members across package boundaries.

An unrelated class in another package cannot access protected members merely by holding an object of the parent class.

## 9. Default vs Protected

| Scenario | Default | Protected |
|---|---|---|
| Same class | Yes | Yes |
| Same package | Yes | Yes |
| Different package, no inheritance | No | No |
| Different package, subclass | No | Yes, with restrictions |
| Different package, composition | No | No |

The major difference is that protected allows inherited member access across package boundaries, whereas default does not.

## 10. Why Does Protected Access Exist?

Protected access supports inheritance and code reuse.

For example, a BankAccount class may contain common implementation details that its specialized subclasses, such as PremiumAccount and SavingsAccount, need to access.

Protected allows those subclasses to reuse inherited members without making them publicly accessible to the entire application.

## 11. Important Rules to Remember

1. Protected is more accessible than default but less accessible than public.
2. Every class within the same package can access protected members.
3. A subclass in a different package can access inherited protected members.
4. An unrelated class in another package cannot directly access protected members.
5. Inheritance provides additional access but does not remove all restrictions.
6. A subclass in another package cannot access protected instance members through an arbitrary parent-class reference.
7. The compile-time reference type matters for cross-package protected access.
8. Protected is not equivalent to public.

## 12. Interview-Ready Explanation

"Protected access modifier allows members to be accessed within the same package and by subclasses in different packages. However, when a subclass belongs to a different package, it can access inherited protected instance members only through itself or a reference whose compile-time type is the subclass or its subclass. It cannot access those members through an arbitrary parent-class reference."

### Core Principle

**Protected provides package-level accessibility plus controlled inheritance-based accessibility across packages.**