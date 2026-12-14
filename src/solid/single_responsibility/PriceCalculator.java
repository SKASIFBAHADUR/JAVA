package solid.single_responsibility;

public class PriceCalculator {
    private final double gst =5;
    private final String coupon = "save10";
    private double price;

    public double calculatePrice(double basePrice, String userCoupon){

            if(userCoupon.equalsIgnoreCase(coupon)){
                price-=basePrice%10;
            }

            price = price*gst;

            return price;
    }
}
