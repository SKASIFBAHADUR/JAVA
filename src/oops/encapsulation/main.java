package oops.encapsulation;

import java.util.ArrayList;
import java.util.List;

public class main {
    public static void main(String[] args) {

        List<BaseOrder> baseOrders = new ArrayList<>();

        baseOrders.add(new FoodOrder("ord-1",400));
        baseOrders.add(new PharmaORder("ord-2",200,false));

        for (BaseOrder order: baseOrders){
            try {
                order.markDelivery();
            }
            catch (Exception e){
                System.out.println(e.getMessage());
            }
        }

    }
}
