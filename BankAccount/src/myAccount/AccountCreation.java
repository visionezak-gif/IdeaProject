package myAccount;

//package myAccount;

public class AccountCreation {

        public int balance = 0;
        private String pin;


        public int getBalance() {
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
}
