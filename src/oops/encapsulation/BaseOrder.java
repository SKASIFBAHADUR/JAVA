package oops.encapsulation;

public class BaseOrder {
    private final String orderId;

    private double price;

    private Status status;

    public BaseOrder(String orderId, double price ){

        if(orderId==null || orderId.isBlank() || price <=0){
            throw new IllegalArgumentException("wrong data ");
        }

        this.orderId=orderId;
        this.price=price;
        this.status=Status.PLACED;
    }

    public void discount(double discount){
        if(discount <= 0){
            throw new IllegalArgumentException("wrong discount amount");
        }

        if(discount > price){
            throw new IllegalArgumentException("discount greater than price");
        }

        price=price-discount;
    }

    public void markDelivery(){
        if(status.equals(Status.CANCELLED)){
            throw new IllegalArgumentException("order cancelled");
        }
        status=Status.DELIVERED;
    }

    public void cancel(){
        if(status.equals(Status.DELIVERED)){
            throw new IllegalArgumentException("order delivered");
        }

        status=Status.CANCELLED;
    }

    public String getOrderId() {
        return orderId;
    }

    public double getPrice() {
        return price;
    }

    public Status getStatus() {
        return status;
    }
}
