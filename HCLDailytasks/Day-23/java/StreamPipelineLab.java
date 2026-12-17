
import java.util.*;
import java.util.stream.Collectors;

public class StreamPipelineLab {

    record Sale(
            String product,
            String category,
            int quantity,
            double unitPrice,
            String status
    ) {
        double revenue() {
            return quantity * unitPrice;
        }
    }

    public static void main(String[] args) {

        List<Sale> sales = List.of(
                new Sale("Laptop", "Electronics", 1, 1000, "COMPLETED"),
                new Sale("Mouse", "Electronics", 2, 25, "COMPLETED"),
                new Sale("Chair", "Furniture", 2, 150, "COMPLETED"),
                new Sale("Desk", "Furniture", 1, 400, "PENDING"),
                new Sale("Keyboard", "Electronics", 1, 75, "COMPLETED"),
                new Sale("Lamp", "Furniture", 3, 30, "CANCELLED")
        );

        // Pipeline 1: Find completed products with revenue >= 100.
        List<String> highValueProducts = sales.stream()
                .filter(sale -> sale.status().equals("COMPLETED"))
                .filter(sale -> sale.revenue() >= 100)
                .map(Sale::product)
                .sorted()
                .toList();

        System.out.println("Pipeline 1: " + highValueProducts);

        // Pipeline 2: Calculate completed revenue by category.
        Map<String, Double> revenueByCategory = sales.stream()
                .filter(sale -> sale.status().equals("COMPLETED"))
                .collect(Collectors.groupingBy(
                        Sale::category,
                        TreeMap::new,
                        Collectors.summingDouble(Sale::revenue)
                ));

        System.out.println("Pipeline 2: " + revenueByCategory);

        // Pipeline 3: Partition sales and calculate total revenue.
        Map<Boolean, Double> revenueByCompletion = sales.stream()
                .collect(Collectors.partitioningBy(
                        sale -> sale.status().equals("COMPLETED"),
                        Collectors.summingDouble(Sale::revenue)
                ));

        System.out.println("Pipeline 3: " + revenueByCompletion);

        // Validation against manually calculated expected results.
        if (!highValueProducts.equals(List.of("Chair", "Laptop"))) {
            throw new AssertionError("Pipeline 1 validation failed");
        }

        Map<String, Double> expectedCategoryRevenue = Map.of(
                "Electronics", 1125.0,
                "Furniture", 300.0
        );

        if (!revenueByCategory.equals(expectedCategoryRevenue)) {
            throw new AssertionError("Pipeline 2 validation failed");
        }

        if (revenueByCompletion.get(true) != 1475.0
                || revenueByCompletion.get(false) != 490.0) {
            throw new AssertionError("Pipeline 3 validation failed");
        }

        System.out.println("All Java Stream pipeline validations passed.");
    }
}
