package carrental;

public final class ElectricCar extends Car {
    private double batteryRange;

    public ElectricCar(String model, double baseRate, double batteryRange) {
        super(model, baseRate);
        this.batteryRange = batteryRange;
    }

    @Override
    public double calculateRentalCost(int days) {
        return super.calculateRentalCost(days) * 0.9; // discount for electric
    }
}
