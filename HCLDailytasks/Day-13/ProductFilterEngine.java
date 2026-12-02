
import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;

@FunctionalInterface
interface Discount {
    double calculate(double price);
}

public class ProductFilterEngine {

    public static void main(String[] args) {

        List<Product> products = Arrays.asList(
                new Product(1, "Laptop", "Electronics", 45000, true),
                new Product(2, "Mouse", "Electronics", 800, true),
                new Product(3, "Keyboard", "Electronics", 1500, false),
                new Product(4, "Chair", "Furniture", 4000, true),
                new Product(5, "Table", "Furniture", 6000, true),
                new Product(6, "Phone", "Electronics", 30000, true),
                new Product(7, "Bottle", "Accessories", 500, true),
                new Product(8, "Headphones", "Electronics", 2500, false),
                new Product(9, "Bag", "Accessories", 1200, true),
                new Product(10, "Monitor", "Electronics", 9000, true)
        );

        // Predicate composition
        Predicate<Product> priceFilter =
                p -> p.getPrice() < 5000;

        Predicate<Product> categoryFilter =
                p -> p.getCategory().equals("Electronics");

        Predicate<Product> stockFilter =
                Product::isInStock;

        Predicate<Product> finalFilter =
                priceFilter.and(categoryFilter).and(stockFilter);

        System.out.println("Filtered Products:");

        List<Product> filtered = products.stream()
                .filter(finalFilter)
                .collect(Collectors.toList());

        // Consumer: Print products
        Consumer<Product> printProduct =
                System.out::println;

        filtered.forEach(printProduct);

        // Function composition
        Function<Product, String> getName =
                Product::getName;

        Function<String, String> uppercase =
                String::toUpperCase;

        Function<String, String> addPrefix =
                name -> "PRODUCT: " + name;

        Function<Product, String> transform =
                getName.andThen(uppercase).andThen(addPrefix);

        System.out.println("\nTransformed Names:");

        filtered.stream()
                .map(transform)
                .forEach(System.out::println);

        // Supplier: Create default product
        Supplier<Product> defaultProduct =
                () -> new Product(11, "Default Mouse",
                        "Electronics", 1000, true);

        System.out.println("\nDefault Product:");
        printProduct.accept(defaultProduct.get());

        // Predicate or() and negate()
        Predicate<Product> expensive =
                p -> p.getPrice() > 10000;

        Predicate<Product> unavailable =
                stockFilter.negate();

        Predicate<Product> specialFilter =
                expensive.or(unavailable);

        System.out.println("\nExpensive or Out-of-Stock:");

        products.stream()
                .filter(specialFilter)
                .forEach(printProduct);

        // Custom functional interface
        Discount discount = price -> price * 0.90;

        System.out.println("\nPrice after 10% discount: ₹"
                + discount.calculate(1000));

        // Four types of method references
        Function<String, Integer> length = String::length;
        Consumer<String> printer = System.out::println;
        Supplier<ArrayList<String>> listCreator = ArrayList::new;
        Function<String, String> trim = String::trim;

        System.out.println("\nMethod Reference Tests:");
        System.out.println(length.apply("Java"));
        printer.accept("Method Reference");
        System.out.println(listCreator.get().size());
        System.out.println(trim.apply(" Java ").equals("Java"));
    }
}
