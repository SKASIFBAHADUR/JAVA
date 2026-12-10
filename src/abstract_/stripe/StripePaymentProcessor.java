package abstract_.stripe;

import abstract_.AbstractPaymentProcessor.AbstractPaymentProcessor;

public class StripePaymentProcessor extends AbstractPaymentProcessor {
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
}
