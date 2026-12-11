
Java Notes: Encapsulation


Core Purpose

Bundle state (data) and behavior (validation rules) inside a single class, locking down direct field access so an object can never enter an invalid state (no negative balances, no cancelling delivered orders, no corrupted lists).

Industry Rules & Patterns

1. Lock All Fields (private): Never expose public or package-private mutable fields. Use private final for identity fields (orderId, walletId) that must never change after creation.
2. Validate in the Constructor (Fail Fast): Reject invalid inputs (null, blank strings, negative amounts) immediately with IllegalArgumentException so a broken object can never exist in memory.
3. Avoid "Dumb Setters" (No Anemic Models): Instead of setPrice(double) or setStatus(Status), expose domain behavior methods (applyDiscount(double), markDelivered(), cancel()) that enforce business rules before changing state.
4. Defensive Copying for Mutable Objects (List, Map, Date):
   • Even if private final List<String> items is final, returning return items; directly leaks the internal memory reference—callers can run getItems().clear() or .add(null).
   • Fix: Return Collections.unmodifiableList(items) or List.copyOf(items).

Production Code Reference

java
public class FoodOrder {
private final String orderId;
private double price;
private Status status;
private final List<String> auditLog = new ArrayList<>();

    public FoodOrder(String orderId, double price) {
        if (orderId == null || orderId.isBlank() || price <= 0) {
            throw new IllegalArgumentException("Invalid order details");
        }
        this.orderId = orderId;
        this.price = price;
        this.status = Status.PLACED;
    }

    public void applyDiscount(double discount) {
        if (discount <= 0 || discount >= price) {
            throw new IllegalArgumentException("Invalid discount");
        }
        this.price -= discount;
    }

    public List<String> getAuditLog() {
        return List.copyOf(auditLog); // Prevents external mutation
    }
}
