
Java Notes: Polymorphism


Core Purpose

Write code against a general parent type (BaseOrder, PaymentGateway) while allowing different concrete objects (FoodOrder, PharmaOrder, Stripe, Crypto) to execute their own specialized behavior at runtime—eliminating brittle if-else and switch chains.

Two Types in Java


Type	Mechanism	When Resolved	Example
Compile-Time (Static)	Method Overloading (same method name, different parameter types/counts)	Compile time (javac)	pay(double amount) vs. pay(double amount, String currency)
Runtime (Dynamic)	Method Overriding (@Override in subclass/implementation)	Runtime (JVM dynamic dispatch based on actual object)	BaseOrder order = new PharmaOrder(...); order.markDelivery();


Critical Production Traps

1. Fields Are NOT Polymorphic (Field Hiding Trap):
   • If BaseService has String type = "BASE" and PaymentService extends BaseService re-declares String type = "PAYMENT":
   • BaseService svc = new PaymentService(); → svc.type resolves at compile time to "BASE" (reference type), while svc.getName() resolves at runtime to "PaymentService" (actual object type).
   • Rule: Never re-declare parent fields in a child class.
2. private, static, and final Methods Cannot Be Overridden:
   • They are bound at compile time. Writing a private method with the same name in a child class creates an unrelated method—it does not override the parent's method.
3. Always Use @Override: Forces the compiler to verify you actually matched the parent signature instead of accidentally overloading it.
