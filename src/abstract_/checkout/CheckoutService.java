package abstract_.checkout;

import abstract_.AbstractPaymentProcessor.AbstractPaymentProcessor;

import java.util.Map;

public class CheckoutService {
    private final Map<String, AbstractPaymentProcessor> processors;


    public CheckoutService(Map<String, AbstractPaymentProcessor> processors){
        if(processors == null || processors.isEmpty()){
            throw  new IllegalArgumentException(" processors required");
        }
        else {
            this.processors=processors;
        }
    }

    public boolean checkOut(double amount, String gateWay, String curerncy){
        if(gateWay == null || gateWay.isBlank()){
            throw new IllegalArgumentException("gateway required");
        }

        AbstractPaymentProcessor paymentProcessor = processors.get(gateWay.toUpperCase());

        return paymentProcessor.processPayment(amount,curerncy);
    }
}
