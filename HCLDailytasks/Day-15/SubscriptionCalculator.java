
import java.time.*;
import java.time.format.DateTimeFormatter;

public class SubscriptionCalculator {

    public static void main(String[] args) {

        // Subscription details
        String customer = "Arun";
        LocalDate startDate = LocalDate.now();
        Period subscriptionPeriod = Period.ofMonths(1);

        // 1. Calculate expiry date
        LocalDate expiryDate = startDate.plus(subscriptionPeriod);

        // 2. Calculate days remaining
        long daysRemaining = ChronoUnit.DAYS.between(
                LocalDate.now(), expiryDate
        );

        // 3. Calculate grace period
        LocalDate graceDate = expiryDate.plusDays(7);

        // 4. LocalDateTime
        LocalDateTime currentDateTime = LocalDateTime.now();

        // 5. IST and UTC conversion
        ZonedDateTime istTime = expiryDate
                .atStartOfDay(ZoneId.of("Asia/Kolkata"));

        ZonedDateTime utcTime = istTime.withZoneSameInstant(
                ZoneId.of("UTC")
        );

        // 6. Format date
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        // 7. Duration calculation
        LocalDateTime start = LocalDateTime.now();
        LocalDateTime end = start.plusHours(5);

        Duration duration = Duration.between(start, end);

        // Display subscription report
        System.out.println("===== SUBSCRIPTION REPORT =====");
        System.out.println("Customer: " + customer);
        System.out.println("Start Date: " + startDate.format(formatter));
        System.out.println("Expiry Date: " + expiryDate.format(formatter));
        System.out.println("Days Remaining: " + daysRemaining);
        System.out.println("Grace Period Ends: " + graceDate.format(formatter));

        System.out.println("\nCurrent DateTime: " + currentDateTime);
        System.out.println("IST Expiry: " + istTime);
        System.out.println("UTC Expiry: " + utcTime);

        System.out.println("\nDuration: " + duration.toHours() + " hours");
    }
}
