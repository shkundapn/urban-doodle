package ua.edu.ucu.apps.orders.payment;

/** TODO: accept any account that looks like an e-mail address; count what was charged. */
public class PayPalPaymentStrategy implements Payment {
    private final String email;
    private double charged;

    public PayPalPaymentStrategy(String email) {
        this.email = email;
    }

    @Override
    public boolean pay(double amount) {
        if (amount <= 0 || !isValidEmail(email)) {
            return false;
        }
        charged += amount;
        return true;
    }

    public double getCharged() {
        return charged;
    }

    private static boolean isValidEmail(String value) {
        return value != null && value.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");
    }
}
