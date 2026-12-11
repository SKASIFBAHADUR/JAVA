package abstract_.refund;

public interface Refundable {

    boolean refund(double amount, String transactionId);

    default String getComplianceRegion() {
        return "STRICT_REFUND_REGION";
    }

}
