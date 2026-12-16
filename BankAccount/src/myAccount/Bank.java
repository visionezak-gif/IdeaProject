package myAccount;

import java.util.ArrayList;
import java.util.List;

public class Bank {
    private String bankName;
    private int accountNumber = 1000;
    private List<AccountCreation> accounts = new ArrayList<>();

    public Bank(String bankName){
        this.bankName = bankName;
    }


    public AccountCreation createAccount(String name, String pin) {
        AccountCreation accountCreation = new AccountCreation(name, pin);

        accountCreation.setAccountNumber(++accountNumber + "");

        accounts.add(accountCreation);

        return accountCreation;
    }

    public int getNumberOfAccount() {
        return accounts.size();
    }

    public AccountCreation findAccountByAccountNumber(String accountNumber){
        for(AccountCreation accountCreation : accounts){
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
