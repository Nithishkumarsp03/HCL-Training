
import java.util.*;

record User(int id, String name, String email) {}

class UserNotFoundException extends RuntimeException {
    UserNotFoundException(String message) {
        super(message);
    }
}

class UserLookupService {

    private final Map<Integer, User> users = new HashMap<>();

    UserLookupService() {
        users.put(101, new User(101, "Arun", "arun@gmail.com"));
        users.put(102, new User(102, "Bala", "bala@gmail.com"));
        users.put(103, new User(103, "Charan", null));
    }

    // Return Optional instead of null
    public Optional<User> findUser(int id) {
        return Optional.ofNullable(users.get(id));
    }

    // Optional map()
    public Optional<String> findUserName(int id) {
        return findUser(id).map(User::name);
    }

    // Optional flatMap()
    public Optional<String> findEmail(int id) {
        return findUser(id)
                .flatMap(user -> Optional.ofNullable(user.email()));
    }

    public static void main(String[] args) {

        UserLookupService service = new UserLookupService();

        // of(): Creates Optional with a non-null value
        Optional<String> name = Optional.of("Arun");

        // ofNullable(): Handles nullable values
        String nullableValue = null;
        Optional<String> optionalValue =
                Optional.ofNullable(nullableValue);

        // empty(): Creates an empty Optional
        Optional<String> emptyValue = Optional.empty();

        System.out.println("Optional.of: " + name);
        System.out.println("Optional.ofNullable: " + optionalValue);
        System.out.println("Optional.empty: " + emptyValue);

        // Search existing user
        System.out.println("\nUser Search:");

        service.findUser(101).ifPresentOrElse(
                System.out::println,
                () -> System.out.println("User not found")
        );

        // map()
        System.out.println("\nUsername:");
        System.out.println(service.findUserName(101).orElse("Unknown"));

        // flatMap()
        System.out.println("\nEmail:");
        System.out.println(service.findEmail(101).orElse("Email unavailable"));

        // orElse()
        String result1 = service.findUserName(999)
                .orElse("Default User");

        // orElseGet()
        String result2 = service.findUserName(999)
                .orElseGet(() -> "Generated Default User");

        System.out.println("\norElse: " + result1);
        System.out.println("orElseGet: " + result2);

        // orElseThrow() with custom exception
        try {
            User user = service.findUser(999)
                    .orElseThrow(() ->
                            new UserNotFoundException("User ID 999 not found"));

            System.out.println(user);

        } catch (UserNotFoundException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
