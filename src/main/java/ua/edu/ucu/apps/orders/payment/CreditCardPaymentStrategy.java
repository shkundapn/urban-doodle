package ua.edu.ucu.apps.orders.payment;

/** TODO: accept a 16-digit card number (spaces allowed) that passes the Luhn check; count what was charged. */
public class CreditCardPaymentStrategy implements Payment {
    private final String cardNumber;
    private double charged;

    public CreditCardPaymentStrategy(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public boolean pay(double amount) {
        if (amount <= 0 || !isValidCard(cardNumber)) {
            return false;
        }
        charged += amount;
        return true;
    }

    public double getCharged() {
        return charged;
    }

    private static boolean isValidCard(String card) {
        if (card == null) {
            return false;
        }
        String digits = card.replace(" ", "");
        if (!digits.matches("\\d{16}")) {
            return false;
        }
        int sum = 0;
        for (int i = digits.length() - 1; i >= 0; i--) {
            int d = digits.charAt(i) - '0';
            if ((digits.length() - 1 - i) % 2 == 1) {
                d *= 2;
                if (d > 9) {
                    d -= 9;
                }
            }
            sum += d;
        }
        return sum % 10 == 0;
    }
}
