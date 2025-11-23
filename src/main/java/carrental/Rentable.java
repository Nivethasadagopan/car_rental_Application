package carrental;

public interface Rentable {
    double calculateRentalCost(int days);

    default double insuranceCost() {
        return 20.0;
    }

    static void rentalPolicy() {
        System.out.println("All rentals require a valid license.");
    }
}
