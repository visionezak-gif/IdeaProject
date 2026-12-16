package myAccount;

//package myAccount;

public class AccountCreation {
    private double balance = 0.0;
    private String pin;
    private String accountName;
    private String accountNumber;

        public AccountCreation(String accountName, String pin){
            this.pin = pin;
            this.accountName = accountName;
        }

        public String getAccountName() {
            return accountName;
        }

        public void setAccountName(String accountName) {
            this.accountName = accountName;
        }


        public double getBalance(String passcode) {
            if (!passcode.equals(pin)) {
                throw new IllegalArgumentException("Incorrect pin");
            }
            return balance;
        }

        public void deposit(int amount) {
            if(amount > balance) balance += amount;

        }

        public void withdrawal(int amount, String password) {
            if(!password.equals(pin)){
                throw new IllegalArgumentException("Wrong pin");
            }
            if(amount < balance) balance -= amount;

            if(amount > balance){
                throw new IllegalArgumentException("Insufficient funds");
            }
        }

        public void smallWithdrawal(int amount) {
            if(amount < balance) balance+= amount;

        }

        public void setPin(String pin) {
        this.pin = pin;
    }

        public String getAccountNumber(){
            return accountNumber;
        }

        public void setAccountNumber(String accountNumber){
            this.accountNumber = accountNumber;
        }
}
