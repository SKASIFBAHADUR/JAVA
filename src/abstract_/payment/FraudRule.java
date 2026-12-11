package abstract_.payment;

@FunctionalInterface
public interface FraudRule {

    boolean isValid(double amount, String currency);
}
