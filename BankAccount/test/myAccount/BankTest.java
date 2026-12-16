package myAccount;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BankTest {

    @Test
    public void testThatIhaveABankAndICanCreateAccount(){
        Bank bank = new Bank("GTB");


        AccountCreation account = bank.createAccount("Vision", "2234");

        assertEquals("Vision", account.getAccountName());
    }

    @Test
    public void testThatIhaveABankAndICreateAccountAndIAmGivenAccountNumber(){
        Bank bank = new Bank("GTB");


        AccountCreation account = bank.createAccount("Vision", "2234");

        assertEquals("Vision", account.getAccountName());

        assertEquals("1001", account.getAccountNumber());
    }

    @Test
    public void testThatMultipleBankAccountCanCreated(){
        Bank bank = new Bank("GTB");


       bank.createAccount("Vision", "2234");


       bank.createAccount("Gbemi", "2634");

        assertEquals(2, bank.getNumberOfAccount());
    }


    @Test
    public void testThatThreeBankAccountCreated_IneedToFindTheSecondAccountByItsAccountNumber(){
        Bank bank = new Bank("GTB");


        AccountCreation accountOne =  bank.createAccount("Vision", "2234");


        AccountCreation accountTwo =  bank.createAccount("Gbemi", "2634");

        AccountCreation accountThree =  bank.createAccount("Cl", "3634");

        assertEquals(3, bank.getNumberOfAccount());

        AccountCreation account = bank.findAccountByAccountNumber(accountTwo.getAccountNumber());
        assertEquals("Gbemi", account.getAccountName());
    }

    @Test
    public void testThatIHaveABankAndMyAccountIsZero(){
        Bank bank = new Bank("GTB");

        AccountCreation accountOne =  bank.createAccount("Vision", "2234");

        assertEquals(0, bank.getBalance(accountOne.getAccountNumber(), "2234"));

    }

}

