
import java.util.concurrent.ThreadLocalRandom;

public class SupplierService {

    public static double fetchPrice(String supplierName) {

        try {
            // Simulate slow network/API response
            int delay = ThreadLocalRandom.current()
                    .nextInt(1000, 2001);

            Thread.sleep(delay);

            // Simulate one supplier failure
            if (supplierName.equals("Supplier-B")) {
                throw new RuntimeException(
                        "Supplier-B API is unavailable"
                );
            }

            double price = ThreadLocalRandom.current()
                    .nextDouble(1000, 2000);

            System.out.println(
                    supplierName + " returned price: "
                            + String.format("%.2f", price)
                            + " (delay: " + delay + " ms)"
            );

            return price;

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(
                    "Price fetching interrupted", e
            );
        }
    }
}
