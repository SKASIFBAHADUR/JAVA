package abstract_;

import abstract_.AbstractPaymentProcessor.AbstractPaymentProcessor;
import abstract_.checkout.CheckoutService;
import abstract_.razorpay.RazorpayPaymentProcessor;
import abstract_.stripe.StripePaymentProcessor;

import java.util.HashMap;
import java.util.Map;

public class main {
    public static void main(String[] args) {

        AbstractPaymentProcessor abstractPaymentProcessor = new AbstractPaymentProcessor("m1",50) {
            @Override
            protected boolean fraudCheck(double amount, String currency) {
                return false;
            }

            @Override
            protected boolean executePayment(double amount, String currency) {
                return false;
            }
        };
        Map<String, AbstractPaymentProcessor> processorMap = new HashMap<>();

        processorMap.put("STRIPE", new StripePaymentProcessor("1223srtdf",2,"dgr6554&%agfg4"));
        processorMap.put("RAZORPAY",new RazorpayPaymentProcessor("1223srtdf",2,"dgr6554&%agfg4","!FDS#*fgrrs#&213@$"));

        CheckoutService checkoutService = new CheckoutService(processorMap);

        checkoutService.checkOut(10000,"stripe","rupees");
    }
}
