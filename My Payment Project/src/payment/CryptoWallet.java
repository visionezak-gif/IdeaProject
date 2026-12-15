package payment;


public class CryptoWallet extends PaymentMethod {
    private String walletAddress;
    private static final double TRANSACTION_FEE = 2.50;

    public CryptoWallet(String accountHolderName, double balance, String walletAddress) {

        super(accountHolderName, balance);

        this.walletAddress = walletAddress;
    }

    @Override
    public boolean processPayment(double amount) {
        if(amount > 0 && getBalance() >= amount + TRANSACTION_FEE){
            setBalance(getBalance() - amount - TRANSACTION_FEE);
            System.out.println("Crypto payment to " + walletAddress + "successful");
            return true;
        }

        System.out.println("Insufficient crypto balance");
        return false;

    }

}
