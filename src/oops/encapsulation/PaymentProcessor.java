package oops.encapsulation;

public class PaymentProcessor {

    public  boolean processORderPayment(FoodOrder foodOrder){
       if(foodOrder == null) return false;
        if(!checkFraud(foodOrder)){
          return false;
      }

      String token = generateBankToken();

      return transferFund(foodOrder, token);

    }

    private boolean checkFraud(FoodOrder foodOrder){
        if(foodOrder.getOrderId()==null || foodOrder.getPrice()<=0 || foodOrder.getStatus().equals(Status.CANCELLED)){
            return false;
        }
        return true;
    }

    private String generateBankToken(){
        System.out.println("generating bank token ");
        return "TOKEN_999";
    }

    private boolean transferFund(FoodOrder foodOrder, String token){
        System.out.println("charging "+foodOrder.getPrice()+" using "+token);
        return true;
    }
}
