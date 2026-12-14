package solid.single_responsibility;

public class NOtification {

    public void notifyUser(String email,String orderId, double price){
        System.out.println("order palcd "+email+"orderid"+price);
    }
}
