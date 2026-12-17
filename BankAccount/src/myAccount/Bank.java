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


    public Account createAccount(String name, String pin) {
        Account accountCreation = new Account(name, pin);

        accountCreation.setAccountNumber(++accountNumber + "");

        accounts.add(accountCreation);

        return accountCreation;
    }

    public int getNumberOfAccount() {
        return accounts.size();
    }

    public Account findAccountByAccountNumber(String accountNumber){
        for(Account accountCreation : accounts){
            if (accountCreation.getAccountNumber().equals(accountNumber)){
                return accountCreation;
            }
        }
        throw new IllegalArgumentException("Account not found");
    }

//    public double getBalance(String accountNumber, String pin) {
//        return 0;
//    }
}
