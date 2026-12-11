package abstract_.crypto;

import abstract_.payment.PaymentGateway;
import abstract_.refund.Refundable;

public class CryptoPaymentProcessor extends BlockchainClient implements PaymentGateway, Refundable {
    boolean state = false;
    @Override
    public boolean processPayment(double amount, String currency) {
        if(amount > 0 && currency!=null && !currency.isBlank()){
            super.broadcastTx("0xABC123");;
            state = true;
        }
        return state;
    }

    

    @Override
    public String getComplianceRegion() {
        return Refundable.super.getComplianceRegion();
    }

    @Override
    public boolean refund(double amount, String transactionId) {
        if(amount > 0 && transactionId!=null && !transactionId.isBlank()){
            super.broadcastTx("refund"+transactionId);
            return true;
        }
        return false;
    }
}
