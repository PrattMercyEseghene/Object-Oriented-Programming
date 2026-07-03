package Accouny;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class AccountTest {

    private Account newAccount;

    @BeforeEach
    public void setUp() {
        newAccount = new Account();
        assertEquals(0, newAccount.checkBalance());
    }

    @Test
    public void testThatIHaveAnAccount_BalanceIsZero_IDeposit200_BalanceIs200() {

        newAccount.deposit(200);
        assertEquals(200, newAccount.checkBalance());
    }

    @Test
    public void testThatIHaveAnAccount_BalanceIsZero_IDepositMinus50_BalanceIsZero() {

        newAccount.deposit(-50);
        assertEquals(0, newAccount.checkBalance());
    }

    @Test
    public void testThatIHaveAnAccount_BalanceIsZero_IDeposit200_IDeposit500Again_BalanceIs700() {

        newAccount.deposit(200);
        newAccount.deposit(500);
        assertEquals(700, newAccount.checkBalance());
    }

    @Test
    public void testThatIHaveAnAccount_BalanceIsZero_IWithdraw50_BalanceIsZero() {
        newAccount.deposit(50);
        newAccount.withdraw(1234, 50);
        assertEquals(0, newAccount.checkBalance());
    }

    @Test
    public void testThatIHaveAnAccount_BalanceIsZero_IDeposit500_BalanceIs500_IWithdraw300_Balance200() {

        newAccount.deposit(500);
        assertEquals(500, newAccount.checkBalance());

        newAccount.withdraw(1234, 300);
        assertEquals(200, newAccount.checkBalance());
    }

    @Test
    public void testThatIHaveAnAccount_BalanceIsZero_IWithdrawMinus50_BalanceZero() {
        newAccount.deposit(50);
        newAccount.withdraw(1234, 50);
        assertEquals(0, newAccount.checkBalance());
    }

    @Test
    public void testThatIHaveAnAccount_BalanceIsZero_ICannotWithdrawWithWrongPin() {
        newAccount.deposit(300);
        assertEquals(300, newAccount.checkBalance());
        assertThrows(IllegalArgumentException.class, () -> newAccount.withdraw(1244, 200));
    }
}
//    @Test
//    public void