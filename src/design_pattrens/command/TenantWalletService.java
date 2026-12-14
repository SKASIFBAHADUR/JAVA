package design_pattrens.command;

public class TenantWalletService {

    public void deductCredits(String tenantId, double amount){
        System.out.println("debited sucessfully");
    }

    public void refundCredit(String tenantId, double amount){
        System.out.println("refunded sucessfully");
    }
}
