
package lawfirm;

import java.time.LocalDate;

public class Payment {

    public static final String[] PAYMENT_METHODS = {"Cash", "Credit Card", "Bank Transfer"};

    private int paymentID;
    private double paymentAmount;
    private double remainingBalance;
    private LocalDate paymentDate;
    private String paymentMethod;

    private Case legalCase;

    public Payment(int paymentID, double paymentAmount, double remainingBalance,
                   LocalDate paymentDate, String paymentMethod, Case legalCase) {
        this.paymentID = paymentID;
        this.paymentAmount = paymentAmount;
        this.remainingBalance = remainingBalance;
        this.paymentDate = paymentDate;
        this.paymentMethod = paymentMethod;
        this.legalCase = legalCase;
    }

    public static boolean isValidPaymentMethod(String method) {
        if (method == null) return false;
        for (String m : PAYMENT_METHODS) {
            if (m.equalsIgnoreCase(method)) return true;
        }
        return false;
    }

    public static Payment processPayment(int caseID, double amount, String paymentMethod) {

        Case legalCase = DataStore.findCaseByID(caseID);

        if (legalCase == null) {
            throw new IllegalArgumentException("Case not found");
        }

        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid payment amount");
        }

        if (!isValidPaymentMethod(paymentMethod)) {
            throw new IllegalArgumentException("Invalid payment method");
        }

        double remainingBalance = DataStore.getRemainingBalance(caseID);

        if (amount > remainingBalance) {
            throw new IllegalArgumentException("Payment exceeds remaining balance");
        }

        double newBalance = remainingBalance - amount;

        Payment payment = new Payment(
                DataStore.nextPaymentID(),
                amount,
                newBalance,
                LocalDate.now(),
                paymentMethod,
                legalCase
        );

        if (!DataStore.addPayment(payment)) {
            throw new IllegalStateException("Cannot save payment");
        }

        return payment;
    }

    // getters
    public int getPaymentID() { return paymentID; }
    public double getPaymentAmount() { return paymentAmount; }
    public double getRemainingBalance() { return remainingBalance; }
    public LocalDate getPaymentDate() { return paymentDate; }
    public String getPaymentMethod() { return paymentMethod; }
    public Case getCase() { return legalCase; }

    @Override
    public String toString() {
        return "Payment{id=" + paymentID + ", caseID=" + legalCase.getCaseID() + ", amount="
                + paymentAmount + ", remaining=" + remainingBalance + ", date=" + paymentDate
                + ", method=" + paymentMethod + "}";
    }
}

