package AccessModifiers.Private;

public class main {
    public static void main(String[] args) {

        BankAccount bankAccount = new BankAccount("SHAIK BAHADUR");
        BankAccount.NestedClass  nestedClass= bankAccount.new NestedClass();

        bankAccount.setBalance(100000);
        System.out.println(bankAccount.getBalance());

        System.out.println(bankAccount.anotherMEthod());

        System.out.println(nestedClass.getBalanceFromNestedClass());
    }
}