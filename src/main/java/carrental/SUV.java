package carrental;

public final class SUV extends Car {
    public SUV(String model, double baseRate) {
        super(model, baseRate);
    }

    @Override
    public double calculateRentalCost(int days) {
        return super.calculateRentalCost(days) + 20; // SUV surcharge
    }
}
