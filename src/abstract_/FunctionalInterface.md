Functional Interface in Java
1. What is a Functional Interface?
   A Functional Interface is an interface that contains exactly one abstract method (SAM – Single Abstract Method).

It can contain:
- One abstract method.
- Multiple default methods.
- Multiple static methods.
- Methods overriding public methods of the Object class.
  Example:
  @FunctionalInterface
  public interface FraudRule {

  boolean isValid(double amount, String currency);

}


Here, isValid() is the only abstract method.
2. What is @FunctionalInterface?
   @FunctionalInterface is an annotation that tells the compiler that an interface must follow the functional interface rules.

If we accidentally add another abstract method, the compiler reports an error.

Note: This annotation is optional. An interface with exactly one abstract method is still a functional interface without the annotation.
3. Why only one abstract method?
   The main reason is to support Lambda Expressions.

A lambda expression provides an implementation for the single abstract method of a functional interface.

For example:
FraudRule rule = (amount, currency) -> {
return amount <= 50000 && currency.equals("INR");
};


Java understands that this lambda provides the implementation of isValid() because it is the only abstract method.

If an interface has two abstract methods, Java cannot associate a single lambda expression unambiguously with one of them.
4. Functional Interface without Lambda
   Traditionally, we implement an interface using a class.
   public class StrictFraudRule implements FraudRule {

   @Override
   public boolean isValid(double amount, String currency) {
   return amount <= 50000 && currency.equals("INR");
   }
   }


Usage:
FraudRule rule = new StrictFraudRule();


5. Functional Interface with Lambda
   Instead of creating a separate implementation class, we can directly provide the implementation using a lambda expression.
   FraudRule rule = (amount, currency) ->
   amount <= 50000 && currency.equals("INR");


Both approaches implement the same abstract method.

Main advantage: Less boilerplate code and the ability to pass behavior as an argument.
6. What can a Functional Interface contain?
   Method type	Allowed?
   One abstract method	Yes
   Two abstract methods	No
   Multiple default methods	Yes
   Multiple static methods	Yes
   Private methods	Yes
   Object class method overrides	Yes

Example:
@FunctionalInterface
public interface FraudRule {

    boolean isValid(double amount, String currency);

    default void logValidation() {
        System.out.println("Validating transaction");
    }

    static void printInfo() {
        System.out.println("Fraud Rule");
    }

    private void helper() {
        System.out.println("Internal helper");
    }
}


This is valid because only isValid() is abstract.
7. Practical Example: Payment System
   @FunctionalInterface
   public interface FraudRule {

   boolean isValid(double amount, String currency);
   }


Different fraud rules can be implemented using lambdas:
FraudRule indianRule =
(amount, currency) ->
amount <= 50000 && currency.equals("INR");

FraudRule internationalRule =
(amount, currency) ->
amount <= 1000 && currency.equals("USD");

FraudRule basicRule =
(amount, currency) -> amount > 0;


All three follow the same interface contract but implement different business rules.

This makes the payment system flexible because we can change the validation logic without changing the payment-processing code.
8. Key Advantages
1. Reduces boilerplate code.
2. Supports lambda expressions.
3. Allows behavior to be passed as method arguments.
4. Makes code more flexible and reusable.
5. Helps implement functional programming concepts in Java.
9. Important Terminology
   Term	Meaning
   Functional Interface	Interface with exactly one abstract method
   SAM	Single Abstract Method
   Lambda Expression	Concise implementation of a functional interface
   @FunctionalInterface	Annotation that enables compiler validation
   Behavior Parameterization	Passing behavior/logic as an argument

10. Important Interview Questions
1. What is a functional interface?
2. Why can a functional interface have only one abstract method?
3. Is @FunctionalInterface mandatory?
4. Can a functional interface have default and static methods?
5. Can a functional interface have private methods?
6. Can we implement a functional interface without lambda expressions?
7. What is SAM?
8. How are functional interfaces related to lambda expressions?
9. Can an interface extending another interface remain functional?
10. What is behavior parameterization?

One important distinction to remember:

A functional interface is an interface contract with one abstract method. A lambda expression is one way of providing the implementation of that method.

They are related, but they are not the same thing.

Next topic: Built-in functional interfaces in Java — Predicate, Function, Consumer, and Supplier. These are particularly useful in Java backend development.