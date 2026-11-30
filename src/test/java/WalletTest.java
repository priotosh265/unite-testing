import org.junit.Test;

import static org.junit.Assert.*;

public class WalletTest {

    @Test
    public void shouldWithdrawSuccessfully() {
        Wallet wallet = new Wallet(1000);

        boolean result = wallet.withdraw(500);

        assertTrue(result);
        assertEquals(500, wallet.getBalance());
    }

    @Test
    public void shouldRejectWithdrawalWhenInsufficientBalance() {
        Wallet wallet = new Wallet(1000);

        boolean result = wallet.withdraw(1500);

        assertFalse(result);
        assertEquals(1000, wallet.getBalance());
    }
}