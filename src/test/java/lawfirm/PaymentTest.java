
package lawfirm;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class PaymentTest {

    @Before
    public void setUp() {
        DataStore.reset();
    }

    // Test successful payment
    @Test
    public void testProcessPayment() {
        Payment result = Payment.processPayment(1, 1000, "Cash");

        assertNotNull(result);
        assertEquals(1000, result.getPaymentAmount(), 0.001);
        assertEquals(5000, result.getRemainingBalance(), 0.001);
        assertEquals(5, DataStore.paymentCount);
    }

    // Test full payment
    @Test
    public void testFullPayment() {
        Payment result = Payment.processPayment(1, 6000, "Credit Card");

        assertNotNull(result);
        assertEquals(0, result.getRemainingBalance(), 0.001);
    }

    // Test zero payment
    @Test(expected = IllegalArgumentException.class)
    public void testZeroPayment() {
        Payment.processPayment(1, 0, "Cash");
    }

    // Test negative payment
    @Test(expected = IllegalArgumentException.class)
    public void testNegativePayment() {
        Payment.processPayment(1, -500, "Cash");
    }

    // Test payment exceeds remaining balance
    @Test(expected = IllegalArgumentException.class)
    public void testPaymentExceedsBalance() {
        Payment.processPayment(1, 7000, "Cash");
    }

    // Test invalid payment method
    @Test(expected = IllegalArgumentException.class)
    public void testInvalidPaymentMethod() {
        Payment.processPayment(1, 1000, "PayPal");
    }
}

