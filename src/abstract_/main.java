package abstract_;

import abstract_.AbstractPaymentProcessor.AbstractPaymentProcessor;
import abstract_.checkout.CheckoutService;
import abstract_.payment.FraudRule;
import abstract_.payment.PaymentGateway;
import abstract_.razorpay.RazorpayPaymentProcessor;
import abstract_.stripe.StripePaymentProcessor;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class main {
    public static void main(String[] args) {



        Map<String, PaymentGateway> processorMap = new HashMap<>();

        processorMap.put("STRIPE", new StripePaymentProcessor("1223srtdf",2,"dgr6554&%agfg4"));
        processorMap.put("RAZORPAY",new RazorpayPaymentProcessor("1223srtdf",2,"dgr6554&%agfg4","!FDS#*fgrrs#&213@$"));
        String currency = "INR";
        CheckoutService checkoutService = new CheckoutService(processorMap);

        List<FraudRule> rules = List.of(
                (amount, currency1) -> amount <=50000,
                (amount, currency1) -> PaymentGateway.isSUpportCurrency(currency)
        );

        checkoutService.checkOutWithRules(10000,"STRIPE",currency,rules);
        checkoutService.checkOutWithRules(70000,"STRIPE","jpy",rules);


    }
}
