package carrental;

import java.time.LocalDate;

public record BookingRecord(String customerName, String carModel,
                            LocalDate startDate, LocalDate endDate) {}
