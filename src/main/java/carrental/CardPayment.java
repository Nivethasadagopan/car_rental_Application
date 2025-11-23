package carrental;

public final class CardPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Paid €" + amount + " by card.");
    }
}
