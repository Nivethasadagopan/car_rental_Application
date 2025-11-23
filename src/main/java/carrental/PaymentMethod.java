package carrental;

public sealed interface PaymentMethod permits CardPayment, CashPayment {
    void pay(double amount);
}
