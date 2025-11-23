package carrental;

import java.time.LocalDate;

public class Booking {
    private Customer customer;
    private Car car;
    private LocalDate startDate;
    private LocalDate endDate;

    public Booking(Customer customer, Car car, LocalDate startDate, LocalDate endDate) {
        this.customer = customer;
        this.car = car;
        this.startDate = LocalDate.of(startDate.getYear(), startDate.getMonth(), startDate.getDayOfMonth()); // defensive copy
        this.endDate = LocalDate.of(endDate.getYear(), endDate.getMonth(), endDate.getDayOfMonth());
    }

    public BookingRecord toRecord() {
        return new BookingRecord(customer.getName(), car.getModel(), startDate, endDate);
    }
}
