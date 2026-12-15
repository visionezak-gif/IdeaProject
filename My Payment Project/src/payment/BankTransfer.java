package payment;

public class BankTransfer extends PaymentMethod{
    private String bankName;

    BankTransfer(String accountHolderName, double balance, String bankName){
        super(accountHolderName, balance);
        this.bankName = bankName;
    }

    @Override
    public boolean processPayment(double amount) {

        if(getBalance() >= amount){
            setBalance(getBalance() - amount);
            System.out.println("Bank transfer via " + bankName + " successful");
            return true;
        }
        System.out.println("Insufficient funds");
         return false;
    }



}
