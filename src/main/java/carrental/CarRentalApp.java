package carrental;

import java.time.LocalDate;
import java.util.*;
import java.util.function.Predicate;

public class CarRentalApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        var cars = new ArrayList<Car>(); // LVTI

        // Sample fleet
        cars.add(new SUV("Toyota RAV4", 70));
        cars.add(new ElectricCar("Tesla Model 3", 100, 400));
        cars.add(new Sedan("Honda Accord", 60));

        System.out.println("Welcome to the Car Rental System 🚗");
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your license number: ");
        String license = scanner.nextLine();

        Customer customer = new Customer(name, license);

        System.out.println("\nAvailable Cars:");
        for (int i = 0; i < cars.size(); i++) {
            // display starting from 1 for user-friendliness
            System.out.println((i + 1) + ": " + cars.get(i));
        }

        System.out.print("Select a car by number (1-" + cars.size() + "): ");
        int choice = scanner.nextInt();
        if (choice < 1 || choice > cars.size()) {
            throw new CarNotAvailableException("Invalid car selection.");
        }

        // convert user choice (1-based) to list index (0-based)
        Car selectedCar = cars.get(choice - 1);

        // consume leftover newline before reading a full line
        scanner.nextLine();

        System.out.print("Enter rental start date (YYYY-MM-DD) or press Enter for today: ");
        String startInput = scanner.nextLine().trim();
        LocalDate startDate;
        try {
            if (startInput.isEmpty()) {
                startDate = LocalDate.now();
            } else {
                startDate = LocalDate.parse(startInput);
            }
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid date format. Use YYYY-MM-DD.");
        }

        System.out.print("Enter number of rental days: ");
        int days = scanner.nextInt();
        if (days <= 0) {
            throw new IllegalArgumentException("Number of rental days must be positive.");
        }

        LocalDate endDate = startDate.plusDays(days);

        Booking booking = new Booking(customer, selectedCar, startDate, endDate);
        BookingRecord record = booking.toRecord();

        System.out.println("\nBooking Summary:");
        System.out.println("Customer: " + record.customerName());
        System.out.println("Car: " + record.carModel());
        System.out.println("From: " + record.startDate());
        System.out.println("To: " + record.endDate());

        double cost = selectedCar.calculateRentalCost(days);
        System.out.println("Rental Cost: €" + cost);

        // Payment
        System.out.print("Choose payment method (1 = Card, 2 = Cash): ");
        int paymentChoice = scanner.nextInt();
        PaymentMethod payment = (paymentChoice == 1) ? new CardPayment() : new CashPayment();
        payment.pay(cost);

        // Lambda filter
        Predicate<Car> cheapCars = c -> c.calculateRentalCost(1) < 90;
        System.out.println("\nCars under €90/day:");
        cars.stream().filter(cheapCars).forEach(System.out::println);

        // Switch expression
        CarType type = switch (selectedCar.getClass().getSimpleName()) {
            case "SUV" -> CarType.SUV;
            case "ElectricCar" -> CarType.ELECTRIC;
            default -> CarType.SEDAN;
        };

        String pricingMsg = switch (type) {
            case SEDAN -> "Standard sedan pricing.";
            case SUV -> "SUV surcharge applies.";
            case ELECTRIC -> "Eco discount applied.";
        };
        System.out.println(pricingMsg);

        System.out.println("\nThank you for using the Car Rental System!");
    }
}
