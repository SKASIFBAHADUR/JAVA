package design_pattrens.command;

public class RefundCreditsCommand  implements GatewayCommand{

    private final TenantWalletService walletService;
    private final double amount;
    private final String tenantId;

    public RefundCreditsCommand(TenantWalletService walletService, double amount, String tenantId) {
        this.walletService = walletService;
        this.amount = amount;
        this.tenantId = tenantId;
    }

    @Override
    public void execute() {

    }

}
