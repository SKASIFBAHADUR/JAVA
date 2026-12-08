package AccessModifiers.Private;



public class BankAccount {

    public String AccountHolderName;

    private double Balance;

    public BankAccount(String AccountHOlderName){
        this.AccountHolderName=AccountHOlderName;
    }

    public void setBalance(double balance){
        this.Balance=balance;
    }

    public  double getBalance(){
        return Balance;
    }

    public double anotherMEthod(){
        return Balance;
    }
      class NestedClass  {

        public double getBalanceFromNestedClass(){
            return Balance;
        }
    }
}
