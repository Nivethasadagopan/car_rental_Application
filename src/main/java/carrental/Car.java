package carrental;

public sealed class Car permits SUV, ElectricCar, Sedan {
    private String model;
    private double baseRate;

    // Constructor chaining with this()
    public Car(String model) {
        this(model, 50.0);
    }

    public Car(String model, double baseRate) {
        this.model = model;
        this.baseRate = baseRate;
    }

    public double calculateRentalCost(int days) {
        return days * baseRate;
    }

    public String getModel() {
        return this.model; // using this
    }

    @Override
    public String toString() {
        return model + " (€" + baseRate + "/day)";
    }
}
