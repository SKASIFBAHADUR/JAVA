package abstract_.checkout;

import abstract_.AbstractPaymentProcessor.AbstractPaymentProcessor;
import abstract_.payment.FraudRule;
import abstract_.payment.PaymentGateway;
import abstract_.refund.Refundable;

import java.util.List;
import java.util.Map;

public class CheckoutService {
    private final Map<String, PaymentGateway> processors;


    public CheckoutService(Map<String, PaymentGateway> processors) {
        if (processors == null || processors.isEmpty()) {
            throw new IllegalArgumentException(" processors required");
        } else {
            this.processors = processors;
        }
    }

    public boolean checkOut(double amount, String gateWay, String curerncy) {
        if (gateWay == null || gateWay.isBlank()) {
            throw new IllegalArgumentException("gateway required");
        }

        PaymentGateway paymentProcessor = processors.get(gateWay.toUpperCase());

        return paymentProcessor.processPayment(amount, curerncy);
    }

    public boolean processRefund(String gateWay, double amount, String transactionId) {
        if (gateWay == null || gateWay.isBlank()) {
            throw new IllegalArgumentException("gateway required");
        }
        PaymentGateway processor = processors.get(gateWay.toUpperCase());
        if (!(processor instanceof Refundable refundable)) {
            throw new IllegalArgumentException(gateWay + " does not support refunds");
        }

         return refundable.refund(amount,transactionId);
    }

    public boolean checkOutWithRules(double amount, String gateWay, String currency, List<FraudRule> rules){
        for(FraudRule rule: rules){
            if(!rule.isValid(amount,currency)){
                System.out.println("blocked by fraud rule");
                return false;
            }
        }
        return checkOut(amount,gateWay,currency);
    }
}
