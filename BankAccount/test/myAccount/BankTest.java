package myAccount;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BankTest {
    Account accountOne;
    Account accountTwo;
    Account accountThree;

    @BeforeEach
    public void setup(){
        accountOne = new Account("Vision", "1234");
        accountTwo = new Account("Gbemi", "1334");
        accountThree = new Account("Odili", "7234");
    }

    @Test
    public void testThatIhaveABankAndICanCreateAccount(){
        Bank bank = new Bank("GTB");

         bank.createAccount(accountOne);

        assertEquals("Vision", accountOne.getAccountName());
    }

    @Test
    public void testThatIhaveABankAndICreateAccountAndIAmGivenAccountNumber(){
        Bank bank = new Bank("GTB");

         bank.createAccount(accountOne);

        assertEquals("Vision", accountOne.getAccountName());

        assertEquals("1001", accountOne.getAccountNumber());
    }

    @Test
    public void testThatMultipleBankAccountCanCreated(){
        Bank bank = new Bank("GTB");

       bank.createAccount(accountOne);

       bank.createAccount(accountTwo);

        assertEquals(2, bank.getNumberOfAccount());
    }


    @Test
    public void testThatThreeBankAccountCreated_IneedToFindTheSecondAccountByItsAccountNumber(){
        Bank bank = new Bank("GTB");

       bank.createAccount(accountOne);

        bank.createAccount(accountTwo);

        bank.createAccount(accountThree);

        assertEquals(3, bank.getNumberOfAccount());

        Account account = bank.findAccountByAccountNumber(accountTwo.getAccountNumber());

        assertEquals("Gbemi", account.getAccountName());
    }



    @Test
    public void testThatIHaveABankAndMyAccountIsZero(){
        Bank bank = new Bank("GTB");

        bank.createAccount(accountOne);

        assertEquals(0, bank.getBalance(accountOne.getAccountNumber(), "1234"));

    }

    @Test
    public void testThatIHaveABankAndMyAccountIsZero_IDepositIntoMyAccount(){
        Bank bank = new Bank("GTB");

        bank.createAccount(accountOne);

        accountOne.deposit(500);

        assertEquals(500, bank.getBalance(accountOne.getAccountNumber(), "1234"));

    }

    @Test
    public void testThatIHaveABankAndMyAccountIsZero_IDepositIntoMyAccountAndICanWithdrawMyMoney(){
        Bank bank = new Bank("GTB");

        bank.createAccount(accountOne);

        accountOne.deposit(500);

        accountOne.withdrawal(500, "1234");

        assertEquals(0, bank.getBalance(accountOne.getAccountNumber(), "1234"));

    }

    @Test
    public void testThatIHaveABankAndMyAccountIsZero_IDepositIntoMyAccountAndICanTransferMyMoneyToAnotherAccount(){
        Bank bank = new Bank("GTB");

        bank.createAccount(accountOne);

        accountOne.deposit(5_000);

        bank.createAccount(accountTwo);

        bank.transfer("1001", "1002", 2000, "1234");

        assertEquals(3000, bank.getBalance(accountOne.getAccountNumber(), "1234"));

    }



}

