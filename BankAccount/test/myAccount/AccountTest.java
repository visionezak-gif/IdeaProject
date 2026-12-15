package myAccount;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class AccountTest {


    @Test
    public void testThatAccountIsZero() {

        AccountCreation account = new AccountCreation();

        Assertions.assertEquals(0, account.getBalance());

    }

    @Test
    public void testThatICanDeposit5KTMyAccountBalance() {
        AccountCreation account = new AccountCreation();
        Assertions.assertEquals(0, account.getBalance());


        account.deposit(5000);
        Assertions.assertEquals(5000, account.getBalance());

    }


    @Test
    public void testThatIwithdrew2K_balanceIs3K() {
        AccountCreation account = new AccountCreation();
        account.setPin("7768");
        account.deposit(5000);
        Assertions.assertEquals(5000, account.getBalance());


        account.withdrawal(2000, "7768");
        Assertions.assertEquals(3000, account.getBalance());


    }


    @Test
    public void testThatYouCannotWithdrawMoneyLowerThanZero() {
        AccountCreation account = new AccountCreation();

        Assertions.assertEquals(0, account.getBalance());

        account.deposit(5000);
        Assertions.assertEquals(5000, account.getBalance());


        account.smallWithdrawal(-5000);
        Assertions.assertEquals(0, account.getBalance());


    }


    @Test
    public void testThatYouCannotWithdrawMoneyWithoutPin() {
        AccountCreation account = new AccountCreation();

        account.setPin("9261");


        assertThrows(IllegalArgumentException.class, () -> account.withdrawal(10_000, "9251"));


    }

    @Test
    public void testThatYouCannotWithdrawMoreThanWhatYouHaveWithCorrectPin() {
        AccountCreation account = new AccountCreation();

        account.setPin("9261");

        account.deposit(5000);

        assertThrows(IllegalArgumentException.class, () -> account.withdrawal(10_000, "9261"));

    }


    @Test
    public void testThatYouCannotWithdrawMoreThanWhatYouHaveWithWrongPin() {
        AccountCreation account = new AccountCreation();

        account.setPin("9261");

        account.deposit(50_000);

        assertThrows(IllegalArgumentException.class, () -> account.withdrawal(10_000, "9266"));

    }

//    @Test
//    public void testThatYouCannotCheckBalanceWithWrongPin() {
//        AccountCreation account = new AccountCreation();
//
//        account.setPin("9261");
//
//        account.getBalance();
//
//        assertThrows(IllegalArgumentException.class, () -> account.withdrawal(10_000, "9266"));
//
//    }




}