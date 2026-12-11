package abstract_.recurringbillable;

public interface RecurringBillable {

    boolean chargeSubscription(String subscriptionId, double amount);

}
