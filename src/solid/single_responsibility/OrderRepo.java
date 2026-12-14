package solid.single_responsibility;

import java.util.ArrayList;
import java.util.List;

public class OrderRepo {

    List<Order> orderList = new ArrayList<>();

    public boolean saveORder(String  orderId, double price){
        Order order = new Order(orderId, price);
        orderList.add(order);
        return true;
    }
}
