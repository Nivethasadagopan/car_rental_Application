package carrental;

public final class CashPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Paid €" + amount + " in cash.");
    }
}
