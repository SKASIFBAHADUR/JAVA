package abstract_.stripe;

import abstract_.AbstractPaymentProcessor.AbstractPaymentProcessor;
import abstract_.payment.PaymentGateway;
import abstract_.recurringbillable.RecurringBillable;
import abstract_.refund.Refundable;

public class StripePaymentProcessor extends AbstractPaymentProcessor implements RecurringBillable, Refundable {
    private final String stripeApiKey;

    public StripePaymentProcessor(String merchantId, int timeOut, String stripeApiKey){
      super(merchantId, timeOut);
      if(stripeApiKey == null || stripeApiKey.isBlank()){
          throw  new IllegalArgumentException(" wrong abstract_.stripe api key");
      }
      else {
          this.stripeApiKey=stripeApiKey;
      }
    }
    @Override
    protected boolean fraudCheck(double amount, String currency) {
        if(amount > 10000){
            return false;
        }
        return true;
    }


    @Override
    protected boolean executePayment(double amount,String currency) {
        System.out.println("charging:-"+amount+"\n currency:-"+currency+" \n merchantid:-"+this.merchantId+"\n timeout:-"+timeOut+"\n abstract_.stripe api key"+stripeApiKey);
        return true;
    }

    @Override
    public boolean chargeSubscription(String subscriptionId, double amount) {
        if(amount > 0 && subscriptionId!=null && !subscriptionId.isBlank()){
            System.out.println("refund"+subscriptionId);
            return true;
        }
        return false;
    }

    @Override
    public boolean refund(double amount, String transactionId) {
        if(amount > 0 && transactionId!=null && !transactionId.isBlank()){
            System.out.println("refund"+transactionId);
            return true;
        }
        return false;
    }


    @Override
    public String getComplianceRegion() {
        return Refundable.super.getComplianceRegion();
    }
}
