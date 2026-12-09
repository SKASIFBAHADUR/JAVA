package AccessModifiers.Protected.Customer;

import AccessModifiers.Protected.Bank.BankAccount;

public class PremiumCustomer extends BankAccount {

    public void test(){
        System.out.println(balance);
        System.out.println(this.balance);
        BankAccount bankAccount = new BankAccount();
        //System.out.println(bankAccount.displayBalance()); // error
    }
}
