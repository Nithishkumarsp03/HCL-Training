import java.util.List;
import java.util.Map;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        // 1. var keyword
        var shapes = List.of(
                new Circle(5),
                new Rectangle(10, 4),
                new Triangle(8, 6)
        );

        System.out.println("=== Shape Areas ===");

        for (var shape : shapes) {
            System.out.println(
                    shape + " -> Area: "
                            + calculateArea(shape)
            );
        }

        // 2. List.of(), Set.of(), Map.of()
        List<String> items = List.of(
                "Laptop", "Mouse", "Keyboard"
        );

        Set<String> categories = Set.of(
                "Electronics", "Accessories"
        );

        Map<String, Double> prices = Map.of(
                "Laptop", 55000.0,
                "Mouse", 750.0,
                "Keyboard", 1500.0
        );

        System.out.println("\n=== Invoice Items ===");
        items.forEach(item ->
                System.out.println(
                        item + ": Rs. " + prices.get(item)
                )
        );

        System.out.println("Categories: " + categories);

        // 3. Demonstrate immutable List
        try {
            items.add("Monitor");
        } catch (UnsupportedOperationException e) {
            System.out.println(
                    "\nCannot modify List.of(): "
                            + e.getClass().getSimpleName()
            );
        }

        // 4. String methods
        String customerName = "   Nithish Krishna   ";
        String email = "   nithish@example.com   ";
        String emptyInput = "     ";

        String cleanName = customerName.strip();
        String cleanEmail = email.strip();

        System.out.println("\n=== Input Validation ===");

        System.out.println("Name: " + cleanName);
        System.out.println("Email: " + cleanEmail);

        if (emptyInput.isBlank()) {
            System.out.println("Input cannot be blank.");
        }

        // 5. Invoice email using text block
        String invoiceEmail = """
                Hello %s,

                Thank you for your purchase!

                Invoice Details:
                Product: Laptop
                Amount: Rs. %.2f
                Status: Paid

                Regards,
                Billing Team
                """.formatted(cleanName, prices.get("Laptop"));

        System.out.println("\n=== Invoice Email ===");
        System.out.println(invoiceEmail);

        // 6. lines() and repeat()
        System.out.println("=== Email Lines ===");

        invoiceEmail.lines()
                .forEach(System.out::println);

        System.out.println("\n" + "-".repeat(40));

        // 7. Switch expression with pattern matching
        System.out.println("=== Shape Description ===");

        for (var shape : shapes) {
            String description = switch (shape) {
                case Circle c ->
                        "Circle with radius " + c.radius();

                case Rectangle r ->
                        "Rectangle: " + r.length()
                                + " x " + r.width();

                case Triangle t ->
                        "Triangle: base " + t.base()
                                + ", height " + t.height();
            };

            System.out.println(description);
        }
    }

    // Pattern matching switch calculates area
    static double calculateArea(Shape shape) {

        return switch (shape) {
            case Circle c ->
                    Math.PI * c.radius() * c.radius();

            case Rectangle r ->
                    r.length() * r.width();

            case Triangle t ->
                    0.5 * t.base() * t.height();
        };
    }
}