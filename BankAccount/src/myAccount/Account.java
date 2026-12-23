package myAccount;

//package myAccount;

import exceptions.IncorrectPinException;
import exceptions.InsufficientFundException;

public class Account {
    private double balance = 0.0;
    private String pin;
    private String accountName;
    private String accountNumber;

        public Account(String accountName, String pin){
            this.pin = pin;
            this.accountName = accountName;
//            this.accountNumber = accountNumber;
        }

        public String getAccountName() {
            return accountName;
        }

        public void setAccountName(String accountName) {
            this.accountName = accountName;
        }


        public double getBalance(String passcode) {
            if (!passcode.equals(pin)) {
                throw new IncorrectPinException("Incorrect pin");
            }
            return balance;
        }

        public void deposit(int amount) {
            if(amount <= 0) throw new IllegalArgumentException("Amount must be greater than zero (0)");

            balance+=amount;

        }

        public void withdrawal(int amount, String password) {
            if (!password.equals(pin)) {
                throw new IncorrectPinException("Wrong pin");
            }
            if (balance >= amount){ balance -= amount;

             }else{
                throw new InsufficientFundException("Insufficient funds");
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

        public String getPin(){
            return this.pin;
        }
}
