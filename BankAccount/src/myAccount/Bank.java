package myAccount;

import java.util.ArrayList;
import java.util.List;

public class Bank {
    private String bankName;
    private int accountNumber = 1000;
    private List<Account> accounts = new ArrayList<>();

    public Bank(String bankName){
        this.bankName = bankName;
    }


    public void createAccount(Account account) {

        account.setAccountNumber( "" + (++accountNumber) );

        accounts.add(account);


    }

    public int getNumberOfAccount() {
        return accounts.size();
    }

    public Account findAccountByAccountNumber(String accountNumber){

        for(Account account : accounts){

            if (account.getAccountNumber().equals(accountNumber)){
                return account;
               }

              }

        throw new IllegalArgumentException("Account not found");
    }

    public double getBalance(String accountNumber, String pin) {


        Account account = findAccountByAccountNumber(accountNumber);

            return account.getBalance(pin);

    }

    public void withdrawal(String accountNumber, int amount, String pin ) {
        Account account = findAccountByAccountNumber(accountNumber);
        account.withdrawal(amount, pin);
    }

    public void deposit(String accountNumber, int amount){

        Account account = findAccountByAccountNumber(accountNumber);
        account.deposit(amount);
    }


    public void transfer( String sender,  String receiver, int amount, String pin) {
        Account senderAccount = findAccountByAccountNumber(sender);
        Account recieverAccount = findAccountByAccountNumber(receiver);


        senderAccount.withdrawal(amount, pin);

            recieverAccount.deposit(amount);



    }
}
