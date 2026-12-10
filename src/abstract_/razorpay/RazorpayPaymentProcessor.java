package abstract_.razorpay;

import abstract_.AbstractPaymentProcessor.AbstractPaymentProcessor;

public class RazorpayPaymentProcessor extends AbstractPaymentProcessor {

    private final String razorPayApiKey;

    private final String secretKey;

   public RazorpayPaymentProcessor(String merchantid, int timeOut, String razorPayApiKey, String secretKey){
        super(merchantid, timeOut);
        if(razorPayApiKey == null || razorPayApiKey.isBlank()|| secretKey == null || secretKey.isBlank()){
            throw new IllegalArgumentException("wrong razorpay configuration");
        }
        else {
            this.razorPayApiKey=razorPayApiKey;
            this.secretKey=secretKey;
        }
    }
    @Override
    protected boolean fraudCheck(double amount, String currency) {
        return  amount <= 500000;
    }

    @Override
    protected boolean executePayment(double amount, String currency) {
        System.out.println("amount:-"+amount+" \n currency:-"+currency+" \n timeout:-"+timeOut);
        return true;
    }

    @Override
    protected double calculateGatewayFee(double amoount) {
        return amoount*0.015;
    }
}
