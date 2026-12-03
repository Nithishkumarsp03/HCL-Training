
import java.util.*;
import java.util.stream.*;

record Order(
        int orderId,
        String customer,
        String category,
        List<String> products,
        int quantity,
        double price,
        String status
) {
    double total() {
        return quantity * price;
    }
}

public class SalesAnalytics {

    public static void main(String[] args) {

        String[] customers = {"Arun", "Bala", "Charan", "David", "Ezhil"};
        String[] categories = {"Electronics", "Furniture", "Clothing"};
        String[] productNames = {"Laptop", "Mouse", "Chair", "Shirt", "Phone"};
        String[] statuses = {"COMPLETED", "PENDING"};

        // Generate 1,000 sample orders
        List<Order> orders = new ArrayList<>();
        Random random = new Random(42);

        for (int i = 1; i <= 1000; i++) {
            String product1 = productNames[random.nextInt(productNames.length)];
            String product2 = productNames[random.nextInt(productNames.length)];

            orders.add(new Order(
                    i,
                    customers[random.nextInt(customers.length)],
                    categories[random.nextInt(categories.length)],
                    List.of(product1, product2),
                    random.nextInt(5) + 1,
                    random.nextInt(900) + 100,
                    statuses[random.nextInt(statuses.length)]
            ));
        }

        // 1. Revenue by category
        Map<String, Double> revenueByCategory = orders.stream()
                .collect(Collectors.groupingBy(
                        Order::category,
                        Collectors.summingDouble(Order::total)
                ));

        System.out.println("Revenue by Category:");
        revenueByCategory.forEach(
                (category, revenue) ->
                        System.out.printf("%s: %.2f%n", category, revenue)
        );

        // 2. Top 3 customers by total purchase
        Map<String, Double> customerRevenue = orders.stream()
                .collect(Collectors.groupingBy(
                        Order::customer,
                        Collectors.summingDouble(Order::total)
                ));

        System.out.println("\nTop 3 Customers:");

        customerRevenue.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .limit(3)
                .forEach(System.out::println);

        // 3. Partition orders by status
        Map<Boolean, List<Order>> partitioned = orders.stream()
                .collect(Collectors.partitioningBy(
                        order -> order.status().equals("COMPLETED")
                ));

        System.out.println("\nCompleted Orders: " + partitioned.get(true).size());
        System.out.println("Pending Orders: " + partitioned.get(false).size());

        // 4. Average basket size
        double averageBasket = orders.stream()
                .collect(Collectors.averagingInt(
                        order -> order.products().size()
                ));

        System.out.println("\nAverage Basket Size: " + averageBasket);

        // 5. Comma-separated distinct product list using flatMap
        String productList = orders.stream()
                .flatMap(order -> order.products().stream())
                .distinct()
                .sorted()
                .collect(Collectors.joining(", "));

        System.out.println("\nProducts: " + productList);

        // 6. Sales summary
        DoubleSummaryStatistics summary = orders.stream()
                .collect(Collectors.summarizingDouble(Order::total));

        System.out.println("\nSales Summary:");
        System.out.println(summary);

        // 7. Other Stream operations
        System.out.println("\nFirst 5 completed orders:");

        orders.stream()
                .filter(order -> order.status().equals("COMPLETED"))
                .map(Order::customer)
                .distinct()
                .sorted()
                .limit(5)
                .forEach(System.out::println);

        // 8. Sequential vs Parallel performance
        // Warm up both pipelines before measuring.
        orders.stream().mapToDouble(o -> cpuHeavy(o.total())).sum();
        orders.parallelStream().mapToDouble(o -> cpuHeavy(o.total())).sum();

        long start = System.nanoTime();
        double sequentialResult = orders.stream()
                .mapToDouble(o -> cpuHeavy(o.total()))
                .sum();
        long sequentialTime = System.nanoTime() - start;

        start = System.nanoTime();
        double parallelResult = orders.parallelStream()
                .mapToDouble(o -> cpuHeavy(o.total()))
                .sum();
        long parallelTime = System.nanoTime() - start;

        System.out.println("\nPerformance Comparison:");
        System.out.println("Sequential: " + sequentialTime / 1_000_000 + " ms");
        System.out.println("Parallel: " + parallelTime / 1_000_000 + " ms");
        System.out.println("Results approximately equal: " +
                (Math.abs(sequentialResult - parallelResult) < 0.01));
    }

    // Simulates CPU-intensive work
    static double cpuHeavy(double value) {
        double result = value;

        for (int i = 0; i < 10000; i++) {
            result = Math.sqrt(result * result + 1);
        }

        return result;
    }
}
