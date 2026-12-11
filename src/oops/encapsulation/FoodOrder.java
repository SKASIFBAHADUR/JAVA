package oops.encapsulation;

public class FoodOrder extends BaseOrder{


    public FoodOrder(String orderId, double price ){
        super(orderId, price);
    }

    @Override
    public void markDelivery(){
        System.out.println("Checking hot-bag temperature for FoodOrder: " + getOrderId());
        super.markDelivery();
    }
}
