package abstract_.AbstractPaymentProcessor;

import abstract_.payment.PaymentGateway;

public abstract class AbstractPaymentProcessor implements PaymentGateway {

    protected final String merchantId;

    protected final int timeOut;

    protected AbstractPaymentProcessor(String merchantId, int timeOut) {
        if(merchantId==null || merchantId.isBlank() || timeOut<=0){
            throw new IllegalArgumentException("wrong gateway configuration");
        }
        else {
            this.merchantId=merchantId;
            this.timeOut=timeOut;
        }
    }

    public final boolean processPayment(double amount, String curency){
        if(!validateRequest(amount, curency)){
            return false;
        }

        if(!fraudCheck(amount, curency)){
            return false;
        }

        boolean executed = executePayment(amount, curency);
        double gatewayFee = 0;
        if(executed){
        gatewayFee = calculateGatewayFee(amount);
        }

        logAudit(amount, gatewayFee, curency, executed);
        return executed;
    }

    private boolean validateRequest(double amount, String currency){
        if(amount<=0 || currency==null || currency.isBlank()){
            return false;
        }
        return true;
    }

    protected abstract boolean fraudCheck(double amount,String currency);

    protected abstract boolean executePayment(double amount, String currency);

    private void logAudit(double amount,double fee, String currency, boolean success){
        if(success){
            System.out.println("payment sucessfull.... \n  amount "+amount +"\n fee:-"+"\n currency "+currency+"\n merchantid"+merchantId+" \n timeout"+timeOut);
        }
        else {
            System.out.println("transaction failed");
        }
    }

    protected double calculateGatewayFee(double amoount){
        return amoount*0.02;
    }
}


