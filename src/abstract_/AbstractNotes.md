abstract Classes & Methods

1. Core Purpose in Backend Architecture

An abstract class is a partial implementation blueprint. In real backend systems (payment gateways, notification engines, report exporters), you use it when multiple classes share:
• Common state (API keys, timeouts, retry counts, merchant IDs).
• Initialization rules (enforced via constructors).
• A strict execution workflow that subclasses must follow without skipping security, validation, or logging steps.

2. The Template Method Pattern (Your #1 Industry Pattern)

Use a public final method in the abstract base class to lock down the sequence of operations, delegating variable steps to protected abstract hooks.
java
public abstract class AbstractPaymentProcessor {
private final String merchantId;
protected final int timeOut;

    // 1. Protected constructor: only subclasses can chain to it
    protected AbstractPaymentProcessor(String merchantId, int timeOut) {
        if (merchantId == null || merchantId.isBlank() || timeOut <= 0) {
            throw new IllegalArgumentException("Invalid gateway configuration");
        }
        this.merchantId = merchantId;
        this.timeOut = timeOut;
    }

    // 2. Locked pipeline: 'final' prevents subclasses from bypassing security/logging
    public final boolean processPayment(double amount, String currency) {
        if (!validateRequest(amount, currency)) {
            logAudit(amount, 0, currency, false);
            return false;
        }
        if (!fraudCheck(amount, currency)) {
            logAudit(amount, 0, currency, false);
            return false;
        }
        boolean executed = executePayment(amount, currency);
        double fee = executed ? calculateGatewayFee(amount) : 0;
        logAudit(amount, fee, currency, executed);
        return executed;
    }

    // 3. Private helpers: hidden completely from subclasses
    private boolean validateRequest(double amount, String currency) {
        return amount > 0 && currency != null && !currency.isBlank();
    }

    private void logAudit(double amount, double fee, String currency, boolean success) {
        System.out.println("Merchant: " + merchantId + " | Success: " + success + " | Fee: " + fee);
    }

    // 4. Protected abstract hooks: subclasses MUST implement these
    protected abstract boolean fraudCheck(double amount, String currency);
    protected abstract boolean executePayment(double amount, String currency);

    // 5. Protected concrete hook: optional override (default 2% fee)
    protected double calculateGatewayFee(double amount) {
        return amount * 0.02;
    }
}
Use code with caution.

3. Access Modifiers & Constructors Cheat Sheet


Element                  	Recommended Modifier	Why?
Abstract Class Constructor	   protected	           Cannot be instantiated directly with new; only subclasses call super(...).
Concrete Subclass Constructor	public	             External packages (like CheckoutService or Main) need to instantiate it.
Template Pipeline Method	    public final	     Callers invoke it; subclasses cannot override or weaken the workflow.
Mandatory Subclass Hooks	   protected abstract	  Accessible across sub-packages (unlike package-private), hidden from external callers.
Shared Immutable State	    private final or protected final	  Use private if subclasses shouldn't read/touch it (merchantId); protected if they need it (timeOut).
Internal Validation/Logging 	    private                     	Subclasses cannot override or accidentally call internal helpers out of order.


4. Polymorphism: Eliminating Legacy if-else / switch Chains

Always program against the abstract parent type, never concrete subclasses, in your service layer:
java
// CheckoutService depends ONLY on AbstractPaymentProcessor
private final Map<String, AbstractPaymentProcessor> processors;

public boolean checkOut(double amount, String gateway, String currency) {
AbstractPaymentProcessor processor = processors.get(gateway.toUpperCase());
if (processor == null) {
throw new IllegalArgumentException("Unsupported gateway: " + gateway);
}
return processor.processPayment(amount, currency); // Runtime polymorphism
}
Use code with caution.
• Benefit: Adding a 3rd gateway (PayPalPaymentProcessor) requires zero changes to CheckoutService.

5. Multi-Level Abstract Hierarchies

An abstract class can extend another abstract class without implementing its parent's abstract methods:
• AbstractNotifier (handles single sends + retry loop)
• AbstractBatchNotifier extends AbstractNotifier (adds batch-send capability without implementing send(...))
• EmailNotifier extends AbstractBatchNotifier (concrete class—must implement all remaining abstract methods from both levels)
• SmsNotifier extends AbstractNotifier (gets single send + retries without batch-send bloat)

6. Compiler Rules & Production Traps (Must Remember)

1. Direct Instantiation Fails:
   • new AbstractPaymentProcessor(...) → Compile Error.
   • new AbstractPaymentProcessor(...) { /* implement all abstract methods */ }; → Compiles (creates an anonymous concrete subclass).
2. Illegal Modifier Combinations on abstract Methods:
   • private abstract → Compile Error (subclasses can't see it to override).
   • final abstract → Compile Error (final forbids overriding; abstract requires it).
   • static abstract → Compile Error (static binds to the class at compile time, not runtime instance polymorphism).
3. Constructor Chaining Trap:
   • If the parent abstract class has only parameterized constructors, every subclass constructor must explicitly call super(...) on line 1.
4. Never Call abstract Methods Inside a Constructor (Runtime Bug):
   • super() executes before child fields are initialized. Calling an overridden method inside the parent constructor executes the child method while child fields are still null or 0, causing silent bugs or NullPointerException.
5. The Single-Inheritance Wall (Why Interfaces Exist Next):
   • Java allows extends on only one class. If a subclass already extends a third-party class (e.g., BlockchainNodeClient), it cannot also extend AbstractPaymentProcessor—that is where Interfaces take over.
