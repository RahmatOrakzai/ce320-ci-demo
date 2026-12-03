import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Account: balance 100, created on day 31, rate 0.0001 per pound per day. */
class BankAccountTest {
    private static final float DELTA = 0.00001f;
    private BankAccount account;

    @BeforeEach
    void setUp() {
        account = new BankAccount(100.0f, 31, 0.0001f);
    }

    @Test
    void creationStoresInitialState() {
        assertEquals(100.0f, account.balance, DELTA);
        assertEquals(0.0f, account.interestEarned, DELTA);
        assertEquals(31, account.dayLastOp);
    }

    @Test
    void depositUpdatesBalanceInterestAndDay() {
        account.deposit(50.0f, 61);
        assertEquals(150.0f, account.balance, DELTA);
        assertEquals(0.3f, account.interestEarned, DELTA);   // 100 x 30 days x 0.0001
        assertEquals(61, account.dayLastOp);
    }

    @Test
    void withdrawUpdatesBalanceInterestAndDay() {
        account.withdraw(50.0f, 61);
        assertEquals(50.0f, account.balance, DELTA);
        assertEquals(0.3f, account.interestEarned, DELTA);
        assertEquals(61, account.dayLastOp);
    }

    @Test
    void creditInterestMovesInterestIntoBalance() {
        account.deposit(50.0f, 61);
        account.creditInterest();
        assertEquals(150.3f, account.balance, DELTA);
        assertEquals(0.0f, account.interestEarned, DELTA);
    }
}
