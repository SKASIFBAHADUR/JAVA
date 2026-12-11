package abstract_.payment;

public interface PaymentGateway {

    boolean processPayment(double amount, String currency);

    private boolean isPositiveAmount(double amount) { return amount > 0; }

    default boolean processPaymentWithRetry(double amount, String currency, int maxAttempts){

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

    public static boolean isSUpportCurrency(String currency){
        if ((currency != null && !currency.isBlank())
                || currency.equalsIgnoreCase("USD")
                || currency.equalsIgnoreCase("INR")
                || currency.equalsIgnoreCase("EUR")){
            return true;
        }
        return false;
    }

    default String getComplianceRegion() {
        return "GLOBAL_STANDARD";
    }

}



