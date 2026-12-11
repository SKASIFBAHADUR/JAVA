
when a class extends another class wihch fileds and methods have to get inherited was totaly depended 
on access modifiers, static/ non static, constants  

## acess  modifiers

private : - any variable or method declared as private cannot be inherited  but can be accessed 
through parent methods 

default :-  if any access modifier is not mentioned for any  variable or method declared then its a default 
the variables and methods get inherited if the inherited class belongs to same  package of parent clasws 
and it cannot be  inherited  by classes of different package but can be accessed  through parent methods

protected:-  any variable or method declared as protected the variables and methods get inherited 
if the inherited class belongs to same  package or different package sub  class 
remain any class can use parent methods to access them

public :- any field or method declarted as public can be accessed any where from the codebase
but it behaves diferent when conbined with static or constant


## Constructor and inheritance
a constructor cannot be inherited but when we create object of child class parent class constructor will 
also get executed

when we declare  a non parameter constructor in superclass and did not invoked in child class when we create
object of child class jvm implicitly invokes and call parent constructor first after that it execute child
constructor 

if no construcotr was declared in parent class then jvm creates a default no parameter constructor and invoke it 

if in parent class a parameter constructor declared and its not been invoked in chil class it will givee you an error

we can call parent constructor from child constructor using super() keyword

when we create object of child class memory get allocated for object of child class including its parent
and child class instance state

first Instance fields receive their default values.Superclass initialization and constructor execution happen first.
 Subclass field initializers and instance initializer blocks execute.
 Subclass constructor body executes.

Java super Keyword — Short Notes
The super keyword is used inside a child class to access members of its immediate parent class.
Three main uses
1. Access parent variables

Used when parent and child have variables with the same name.
super.balance;


2. Call parent methods

Used to invoke the parent's method implementation, especially when the child overrides that method.
super.display();


3. Call parent constructor

Used to invoke the immediate parent's constructor.
super();
super(22);


Important points
- super refers to the immediate superclass context.
- It is not a separate parent object.
- If there is no naming conflict, inherited members can also be accessed directly.
- super() must be the first statement in a constructor in Java 21.
- You cannot explicitly use both this() and super() in the same constructor.
  Difference between this and super
  this                                 	super
  Current object/class context	Immediate parent-class context
  Accesses current class members	Accesses parent class members
  this() calls another constructor in the same class	super() calls parent constructor

Remember: super.variable accesses parent fields, super.method() calls parent methods, and super() invokes the parent constructor.


# **Java Method Overriding — Short Notes**

### **1. Definition**

Method overriding occurs when a child class provides its own implementation of an inherited instance method from its parent class using the same method signature.

**Purpose:** To provide specialized behavior in the child class.

### **2. Example**

```
class Parent {
    void display() {
        System.out.println("Parent display");
    }
}

class Child extends Parent {
    @Override
    void display() {
        System.out.println("Child display");
    }
}
```

### **3. Rules of Method Overriding**

1. Method name must be the same.
2. Parameter list must be the same.
3. Return type must be the same or covariant (a subtype).
4. Access modifier cannot be more restrictive than the parent method.
5. Static methods cannot be overridden; they are hidden.
6. Private methods cannot be overridden.
7. Final methods cannot be overridden.
8. Overriding methods cannot declare broader checked exceptions than the parent method allows.

### **4.&#x20;**`@Override`**&#x20;Annotation**

- Indicates that a method is intentionally overriding an inherited method.
- Compiler checks whether a valid overridden method exists.
- Helps catch accidental method-signature mistakes.
- Best practice: Always use `@Override` when overriding.

### **5. Runtime Polymorphism**

Method overriding enables runtime polymorphism.

Example:

```
Parent obj = new Child();
obj.display();
```

Even though the reference type is `Parent`, the actual object is `Child`.

Therefore, the child's overridden method executes.

**Important:**

- Reference type determines which members are accessible at compile time.
- Actual object type determines which overridden instance method executes at runtime.

### **6. Dynamic Method Dispatch**

Dynamic method dispatch is the mechanism through which Java determines the overridden instance method implementation at runtime based on the actual object's class.

### **7. Using&#x20;**`super`**&#x20;with Overriding**

When a child overrides a parent method, it can still invoke the parent's implementation using:

```
super.display();
```

This invokes the immediate parent's method implementation.

### **8. Overriding vs Overloading**

| Overriding                                   | Overloading                         |
| -------------------------------------------- | ----------------------------------- |
| Requires inheritance for subclass overriding | Can occur in the same class         |
| Same method name                             | Same method name                    |
| Same parameters                              | Different parameters                |
| Runtime polymorphism                         | Compile-time method selection       |
| Changes inherited implementation             | Provides multiple method signatures |

### **9. Which methods can be overridden?**

| Method                  | Overridable?                                  |
| ----------------------- | --------------------------------------------- |
| Public                  | Yes                                           |
| Protected               | Yes                                           |
| Default/package-private | Yes, subject to inheritance and package rules |
| Private                 | No                                            |
| Static                  | No, method hiding instead                     |
| Final                   | No                                            |
| Constructor             | No                                            |

**Remember these four concepts:**

1. Method overriding → Child provides its own implementation.
2. `@Override` → Compiler verifies the overriding.
3. Runtime polymorphism → Actual object determines the overridden method.
4. Dynamic method dispatch → Java selects the implementation at runtime.

# **Java Runtime Polymorphism — Short Notes**

### **1. Definition**

Runtime polymorphism is a feature of Java in which an overridden instance method is selected and executed at runtime based on the **actual object type**, rather than the reference variable type.

It is achieved through:

- Inheritance
- Method overriding
- Dynamic method dispatch

### **2. Example**

```
class Parent {
    void display() {
        System.out.println("Parent");
    }
}

class Child extends Parent {
    @Override
    void display() {
        System.out.println("Child");
    }
}

public class Main {
    public static void main(String[] args) {
        Parent obj = new Child();
        obj.display();
    }
}
```

**Output:**

```
Child
```

### **3. Reference Type vs Object Type**

```
Parent obj = new Child();
```

- **Reference type (**`Parent`**):** Determines which members can be accessed at compile time.
- **Actual object type (**`Child`**):** Determines which overridden instance method executes at runtime.

### **4. Dynamic Method Dispatch**

Dynamic method dispatch is the mechanism through which Java identifies and executes the appropriate overridden method based on the actual object's runtime class.

### **5. Why do we need runtime polymorphism?**

- Allows one parent reference to refer to different child objects.
- Supports reusable and flexible code.
- Reduces tight coupling between classes.
- Allows new implementations without changing existing code that depends on a common abstraction.
- Forms an important foundation for interface-based programming and Spring dependency injection.

### **6. Important Rules**

| Member                      | Runtime polymorphism? |
| --------------------------- | --------------------- |
| Overridden instance methods | Yes                   |
| Instance variables          | No                    |
| Static methods              | No (method hiding)    |
| Private methods             | No                    |
| Final methods               | Cannot be overridden  |

### **7. Real-world example**

A common `Payment` reference can refer to:

- `UpiPayment`
- `CardPayment`
- `WalletPayment`

Calling `payment.pay()` executes the implementation belonging to the actual payment object.

**Remember:** Runtime polymorphism allows the same parent reference and method call to produce different behavior depending on the actual child object.


# **Java Notes: Method Overriding, Runtime Polymorphism & Overloading vs Overriding**

Critical Java OOP concepts

## **1. Method Overriding**

**Definition:** Method overriding occurs when a child class provides its own implementation of an inherited instance method from its parent class using the same method signature.

### **Example**

```
class Parent {

    void display() {
        System.out.println("Parent");
    }
}

class Child extends Parent {

    @Override
    void display() {
        System.out.println("Child");
    }
}
```

### **Rules of method overriding**

1. Requires inheritance.
2. Method name must be the same.
3. Parameter list must be exactly the same.
4. Return type must be the same or covariant (a subtype of the parent's return type).
5. The overriding method cannot have more restrictive access.
6. Static methods cannot be overridden; they are hidden.
7. Private methods cannot be overridden.
8. Final methods cannot be overridden.
9. An overriding method cannot declare broader checked exceptions than the parent method.
10. Constructors cannot be overridden.

### `@Override`**&#x20;annotation**

- Informs the compiler that the method is intended to override a parent method.
- Compiler checks whether a valid override exists.
- Helps prevent accidental mistakes.
- Recommended practice when overriding methods.

### **Why do we need overriding?**

It allows child classes to provide specialized behavior while maintaining the common contract inherited from the parent.

## **2. Runtime Polymorphism**

**Definition:** Runtime polymorphism occurs when a parent-class reference refers to a child-class object, and an overridden instance method is selected based on the actual object's type at runtime.

### **Example**

```
class Animal {

    void sound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {

    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}

public class Main {

    public static void main(String[] args) {

        Animal animal1 = new Dog();
        Animal animal2 = new Cat();

        animal1.sound();
        animal2.sound();
    }
}
```

**Output:**

```
Dog barks
Cat meows
```

### **How does it work?**

There are two important types to understand:

- **Reference type (**`Animal`**):** Determines which members are accessible and which method signatures can be called at compile time.
- **Actual object type (**`Dog`**&#x20;or&#x20;**`Cat`**):** Determines which overridden instance method implementation executes at runtime.

### **Why do we need runtime polymorphism?**

1. **Flexibility:** One parent reference can represent different child objects.
2. **Code reusability:** Common code can work with different implementations.
3. **Loose coupling:** Code depends on abstractions rather than concrete classes.
4. **Extensibility:** New child implementations can be introduced without changing existing calling code.

### **Important limitations**

Runtime polymorphism applies to overridden instance methods.

| Member                      | Behavior                                     |
| --------------------------- | -------------------------------------------- |
| Overridden instance methods | Runtime method dispatch                      |
| Fields                      | Resolved using reference type                |
| Static methods              | Method hiding, resolved using reference type |
| Private methods             | Cannot be overridden                         |
| Final methods               | Cannot be overridden                         |

**Remember:** A parent reference cannot directly access child-specific methods that are not declared in the parent type.

## **3. Method Overloading vs Method Overriding**

### **Method Overloading**

**Definition:** Method overloading occurs when multiple methods have the same name but different parameter lists.

Example:

```
class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }
}
```

**Key points:**

- Same method name.
- Different number, types, or order of parameters.
- Can happen within the same class.
- Does not require inheritance.
- Resolved at compile time.
- Return type alone cannot distinguish overloaded methods.
- Static and private methods can also be overloaded.

### **Comparison**

| Feature         | Overloading                            | Overriding                       |
| --------------- | -------------------------------------- | -------------------------------- |
| Purpose         | Different ways to perform an operation | Specialized child implementation |
| Inheritance     | Not required                           | Required                         |
| Method name     | Same                                   | Same                             |
| Parameters      | Must differ                            | Must be identical                |
| Return type     | Can differ, but not alone              | Same or covariant                |
| Binding         | Compile time                           | Runtime dispatch                 |
| Access modifier | No overriding restriction              | Cannot reduce visibility         |
| Static methods  | Can be overloaded                      | Cannot be overridden             |
| Private methods | Can be overloaded                      | Cannot be overridden             |
| `@Override`     | Not applicable                         | Recommended                      |

### **Important example: Both concepts together**

```
class Parent {

    void display() {
        System.out.println("Parent");
    }

    void display(int age) {
        System.out.println("Age: " + age);
    }
}

class Child extends Parent {

    @Override
    void display() {
        System.out.println("Child");
    }
}

public class Main {

    public static void main(String[] args) {

        Parent obj = new Child();

        obj.display();
        obj.display(22);
    }
}
```

**Output:**

```
Child
Age: 22
```

**Explanation:**

- `display()` is overridden in Child, so the child's implementation executes.
- `display(int)` is overloaded in Parent and inherited by Child.
- Child does not override `display(int)`, so the parent's implementation executes.

**Important rule:**

> Compile-time method overloading determines which method signature is selected. Runtime polymorphism determines which implementation of that signature executes.

## **4. Quick Revision**

| Concept               | Remember                                                             |
| --------------------- | -------------------------------------------------------------------- |
| Method overriding     | Child provides a new implementation of an inherited instance method. |
| Runtime polymorphism  | Actual object type determines the overridden method implementation.  |
| Method overloading    | Same method name, different parameter lists.                         |
| Covariant return type | Overriding method can return a subtype of the parent's return type.  |
| `@Override`           | Compiler verifies the intended override.                             |
| Static method         | Can be hidden, not overridden.                                       |
| Private method        | Cannot be overridden.                                                |
| Final method          | Cannot be overridden.                                                |

## **5. Interview Self-Assessment**

Try answering these without looking at the notes:

1. Why can't Java override static methods?
2. Why can an overriding method return `Dog` when the parent method returns `Animal`?
3. Can we overload a method by changing only its return type?
4. What is the difference between compile-time binding and runtime method dispatch?
5. Why do we use a parent reference instead of always using child references?
6. Can a private method be overloaded?
7. What happens when a child class does not override an inherited method?

**My recommendation:** Before moving to the next inheritance topic, make sure you can explain the difference between overloading, overriding, and runtime polymorphism without referring to these notes. These three concepts are foundational for understanding interfaces, abstraction, and Spring dependency injection.

# **Java Notes: Static Methods & Method Hiding**

High priority

## **1. What is a static method?**

A static method is a method that belongs to a **class rather than an individual object**.

- It can be called without creating an object.
- It is associated with the class.
- It does not have access to `this` or `super`.
- It cannot directly access instance variables or instance methods.
- It can directly access other accessible static members.

### **Example**

```
class Calculator {

    static int add(int a, int b) {
        return a + b;
    }
}

public class Main {

    public static void main(String[] args) {
        System.out.println(Calculator.add(10, 20));
    }
}
```

Output:

```
30
```

**Why do we use static methods?**

When a method's behavior does not depend on the state of an individual object, it can be designed as a static method.

Examples:

- `Math.max()`
- `Integer.parseInt()`
- Utility/helper methods.

## **2. Static method inheritance**

Static methods can be inherited by child classes, provided they are accessible.

```
class Parent {

    static void display() {
        System.out.println("Parent");
    }
}

class Child extends Parent {
}

public class Main {

    public static void main(String[] args) {
        Child.display();
    }
}
```

Output:

```
Parent
```

The child can access the inherited static method without declaring it again.

## **3. Static Method Hiding**

**Definition:** When a child class declares a static method with the same signature as an inherited static method in its parent class, the child method hides the parent method.

### **Example**

```
class Parent {

    static void display() {
        System.out.println("Parent");
    }
}

class Child extends Parent {

    static void display() {
        System.out.println("Child");
    }
}
```

Here, `Child.display()` hides `Parent.display()`.

### **Why is it called hiding instead of overriding?**

- Overriding applies to instance methods and supports runtime polymorphism.
- Static methods belong to classes, not individual objects.
- Static methods are resolved using the reference type at compile time.
- Therefore, static methods do not participate in runtime polymorphism.

## **4. How Java resolves static method calls**

Consider:

```
Parent obj = new Child();

obj.display();
```

There are two types to understand:

| Type               | Value  |
| ------------------ | ------ |
| Reference type     | Parent |
| Actual object type | Child  |

For a static method:

1. Compiler checks the declared reference type (`Parent`).
2. It looks for an accessible static `display()` method.
3. It resolves the call to `Parent.display()`.
4. At runtime, the JVM executes the selected method.

Output:

```
Parent
```

**Important:** Static method selection happens at compile time, but execution happens at runtime.

### **Static vs overridden instance methods**

| Feature              | Static method      | Overridden instance method |
| -------------------- | ------------------ | -------------------------- |
| Belongs to           | Class              | Object behavior            |
| Selection            | Compile time       | Runtime dispatch           |
| Depends on           | Reference type     | Actual object type         |
| Runtime polymorphism | No                 | Yes                        |
| Inheritance          | Yes, if accessible | Yes, if accessible         |

## **5. Static methods and null references**

A static method does not require an actual object to execute.

```
class Parent {

    static void display() {
        System.out.println("Parent");
    }
}

public class Main {

    public static void main(String[] args) {

        Parent obj = null;

        obj.display();
    }
}
```

Output:

```
Parent
```

**Why?**

- `obj` has reference type `Parent`.
- `display()` is static.
- Java resolves the call using the reference type.
- No object dereferencing is required.

Compare:

```
obj.display(); // Static method: no NullPointerException
```

An instance method called through `obj` would throw `NullPointerException` because the reference is null.

**Best practice:** Call static methods using the class name:

```
Parent.display();
```

Avoid calling them through object references because it can be misleading.

## **6. Static method hiding vs method overriding**

| Feature              | Method hiding                     | Method overriding    |
| -------------------- | --------------------------------- | -------------------- |
| Method type          | Static                            | Instance             |
| Inheritance required | Yes                               | Yes                  |
| Method name          | Same                              | Same                 |
| Parameters           | Same                              | Same                 |
| Return type          | Same or compatible covariant type | Same or covariant    |
| Selection            | Compile time                      | Runtime dispatch     |
| Depends on           | Reference type                    | Actual object type   |
| Polymorphism         | No runtime polymorphism           | Runtime polymorphism |

### **Example**

```
class Parent {

    static void show() {
        System.out.println("Parent static");
    }

    void display() {
        System.out.println("Parent instance");
    }
}

class Child extends Parent {

    static void show() {
        System.out.println("Child static");
    }

    @Override
    void display() {
        System.out.println("Child instance");
    }
}

public class Main {

    public static void main(String[] args) {

        Parent obj = new Child();

        obj.show();
        obj.display();
    }
}
```

Output:

```
Parent static
Child instance
```

Explanation:

- `show()` is static, so the reference type determines the selected method.
- `display()` is overridden, so the actual object type determines the implementation.

## **7. Important rules to remember**

1. Static methods belong to classes, not individual objects.
2. Static methods can be inherited.
3. Static methods can be hidden, not overridden.
4. Static methods do not participate in runtime polymorphism.
5. Static method selection is based on reference type at compile time.
6. Static methods can be overloaded.
7. Static methods cannot directly access instance members.
8. Static methods cannot use `this` or `super`.
9. A static method cannot hide an instance method with the same signature, or vice versa.
10. Prefer calling static methods using the class name.

## **8. Quick revision**

**Three rules to remember**

# **Class → Static**

Static methods belong to classes.

# **Compile time → Selection**

Static method calls are resolved using the reference type.

# **Runtime → Execution**

The JVM executes the already-selected method.

**Interview checkpoint:** You should be able to explain why static methods are hidden instead of overridden, why `Parent obj = new Child()` calls the parent's static method, and why calling a static method through a null reference doesn't throw `NullPointerException`.

These are the important concepts to retain before moving to the next inheritance topic.

# **Java Notes:&#x20;**`final`**&#x20;Keyword**

High priority

## **1. What is the&#x20;**`final`**&#x20;keyword?**

The `final` keyword in Java is used to restrict modification, method overriding, and class inheritance.

It has three major uses:

1. Final variables
2. Final methods
3. Final classes

## **2. Final Variables**

A variable declared with `final` can be assigned only once.

After initialization, its value cannot be reassigned.

### **Example**

```
class Parent {

    final int MAX_LIMIT = 100;
}
```

```
Parent obj = new Parent();

// obj.MAX_LIMIT = 200; // Compilation error
```

### **Final variables in inheritance**

- Child classes can inherit accessible final fields.
- Child classes can read them.
- Child classes cannot reassign them.

### **Final reference vs final object**

```
final StringBuilder builder = new StringBuilder("Java");

builder.append(" Backend"); // Allowed

// builder = new StringBuilder("Python"); // Error
```

**Remember:**

A final reference cannot point to another object, but the referenced object's internal state may still be modified if its class allows it.

## **3. Final Methods**

A method declared with `final` cannot be overridden by a child class.

### **Example**

```
class Parent {

    final void display() {
        System.out.println("Parent");
    }
}

class Child extends Parent {

    // Cannot override display()
}
```

### **Why use final methods?**

- To prevent subclasses from changing a particular implementation.
- To preserve important behavior defined by the parent class.
- To maintain specific rules and constraints across subclasses.

### **Important points**

- Final methods can be inherited.
- Child classes can call final methods.
- Child classes cannot override final methods.
- Final methods can be overloaded.

## **4. Final Classes**

A class declared with `final` cannot be extended by another class.

### **Example**

```
final class Parent {

    void display() {
        System.out.println("Parent");
    }
}

// Compilation error
class Child extends Parent {
}
```

### **Why use final classes?**

- To prevent inheritance.
- To prevent subclasses from modifying or extending the class's behavior.
- To protect the intended design of a class.

**Example:** Java's `String` class is final.

## **5. Comparison of final variable, method and class**

| Declaration    | Restriction          |
| -------------- | -------------------- |
| Final variable | Cannot be reassigned |
| Final method   | Cannot be overridden |
| Final class    | Cannot be extended   |

## **6. Important interview points**

1. Final variables can be initialized only once.
2. Final fields can be inherited but cannot be reassigned.
3. Final methods can be inherited but cannot be overridden.
4. Final classes cannot be extended.
5. A final reference does not make its referenced object immutable.
6. Constructors cannot be declared final.
7. Final methods can be overloaded.
8. Final classes can contain non-final methods.
9. Final classes can implement interfaces.
10. A final method cannot be overridden, even if the child class belongs to the same package.

## **7. Quick revision**

# **final variable**

Cannot reassign the variable.

# **final method**

Cannot override the method.

# **final class**

Cannot extend the class.

**One important distinction to remember:**

`final` does not mean the same thing in all three cases. Its restriction depends on whether it is applied to a variable, method, or class.