
Java Mastery Notes: interface & Functional Pipelines


1. Core Purpose in Backend Architecture

An interface defines a pure behavioral contract ("what a class can do") without dictating its inheritance tree or internal state. In real backend systems, you use interfaces to:
• Break Java's single-inheritance limit: A class can extends only one class, but it can implements multiple interfaces (class CryptoPaymentProcessor extends BlockchainClient implements PaymentGateway, Refundable).
• Segregate optional capabilities (ISP): Split features into small, focused contracts (PaymentGateway, Refundable, RecurringBillable) so classes aren't forced to implement unsupported methods.
• Decouple services from concrete classes: CheckoutService depends on Map<String, PaymentGateway>, allowing Stripe, Razorpay, and Crypto to plug in seamlessly.

2. Implicit Modifiers & Member Rules (Java 8–21)


Member Type	Implicit Modifiers	Rules & Restrictions
Variables / Fields	public static final	Always constants. Must be initialized at declaration; cannot be reassigned (MAX_RETRIES = 5; fails to compile).
Abstract Methods	public abstract	Bodyless methods; implementing classes must declare them public (cannot narrow visibility to protected or package-private).
default Methods	public	Provide backward-compatible implementations inherited by all implementing classes; cannot be final or protected.
static Methods	public	Utility/factory helpers scoped to the interface. Not inherited by implementing classes—must be called via PaymentGateway.isSupportedCurrency("INR").
private Methods	private (or private static)	Added in Java 9 to share helper logic between default methods inside the same interface without exposing them publicly.


3. Modern Interface Anatomy (Code Reference)

java
public interface PaymentGateway {

    // 1. Constant (implicitly public static final)
    int DEFAULT_MAX_RETRIES = 3;

    // 2. Core contract method (implicitly public abstract)
    boolean processPayment(double amount, String currency);

    // 3. Private helper (Java 9+ — hidden from implementing classes)
    private boolean isPositiveAmount(double amount) {
        return amount > 0;
    }

    // 4. Default method (Java 8+ — inherited by all implementations)
    default boolean processPaymentWithRetry(double amount, String currency, int maxAttempts) {
        if (!isPositiveAmount(amount) || maxAttempts <= 0) {
            return false;
        }
        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            if (processPayment(amount, currency)) {
                return true;
            }
        }
        return false;
    }

    // 5. Static helper (Java 8+ — called on the interface name only)
    static boolean isSupportedCurrency(String currency) {
        return currency != null && (
            currency.equalsIgnoreCase("USD") ||
            currency.equalsIgnoreCase("INR") ||
            currency.equalsIgnoreCase("EUR")
        );
    }

    default String getComplianceRegion() {
        return "GLOBAL_STANDARD";
    }
}
Use code with caution.

4. Resolving the Diamond Problem (InterfaceName.super.method())

When a class implements two interfaces that declare the exact same default method signature (e.g., PaymentGateway and Refundable both defining default String getComplianceRegion()), Java refuses to compile until the class explicitly resolves the conflict:
java
public class CryptoPaymentProcessor extends BlockchainClient implements PaymentGateway, Refundable {

    @Override
    public String getComplianceRegion() {
        // Explicitly pick which parent interface's default implementation to invoke
        return Refundable.super.getComplianceRegion();
    }
    // ...
}
Use code with caution.

5. Capability Checking with Pattern Matching (instanceof)

When holding a base interface (PaymentGateway), check optional capabilities safely at runtime before invoking specialized methods:
java
PaymentGateway processor = processors.get(gateWay.toUpperCase());
if (!(processor instanceof Refundable refundable)) {
throw new IllegalArgumentException(gateWay + " does not support refunds");
}
return refundable.refund(amount, transactionId);
Use code with caution.

6. Functional Interfaces (@FunctionalInterface) & Lambdas

• A Functional Interface has strictly ONE abstract method (Single Abstract Method / SAM), though it can still contain any number of default, static, or private methods.
• Always add @FunctionalInterface so the compiler blocks teammates from accidentally adding a second abstract method.
• Pass behavior inline using lambdas instead of creating boilerplate classes:
java
@FunctionalInterface
public interface FraudRule {
boolean isValid(double amount, String currency);
}

// Usage in CheckoutService / Main:
List<FraudRule> rules = List.of(
(amount, curr) -> amount <= 50000,
(amount, curr) -> PaymentGateway.isSupportedCurrency(curr)
);
Use code with caution.
• Lambda Variable Trap: Always reference the lambda's own parameters (curr) inside the lambda body—never accidentally capture an outer variable with a similar name!

7. Quick Decision Matrix: abstract class vs interface


Scenario	Choose abstract class	Choose interface
Classes share mutable or private/protected instance state	Yes	No
You must enforce a constructor (super(...))	Yes	No
You must lock down a workflow with public final methods	Yes	No
Subclass already extends another parent class	No	Yes
Mix-and-match optional capabilities (Refundable, Retryable)	No	Yes
Passing inline lambda expressions (@FunctionalInterface)	No	Yes
