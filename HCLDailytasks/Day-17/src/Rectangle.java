public record Rectangle(double length, double width)
        implements Shape {

    public Rectangle {
        if (length <= 0 || width <= 0) {
            throw new IllegalArgumentException(
                    "Length and width must be positive"
            );
        }
    }
}