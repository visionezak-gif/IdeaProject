package payment;

public abstract class PaymentMethod {


    private String accountHolderName;
    private double balance;

   public PaymentMethod(String accountHolderName, double balance) {
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    public abstract boolean processPayment(double amount);

    public void printReceipt(double amount) {
        System.out.println("Transfer of " + amount + " was successful");
    }

    protected void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;

        }
    }

    public double getBalance() {
        return balance;
    }
}