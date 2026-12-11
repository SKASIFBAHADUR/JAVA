package oops.encapsulation;

public class PharmaORder extends BaseOrder {

    private final boolean presecription;

    public PharmaORder(String orderId, double price, boolean presecription) {
        super(orderId, price);
        this.presecription=presecription;
    }

    @Override
    public void markDelivery() {
        if(!presecription){
            throw new IllegalArgumentException("prescription failed");
        }
        super.markDelivery();
    }
}
