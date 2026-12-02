public class StackOverflowDemo {
    static int count = 0;

    static void recurse() {
        count++;
        recurse();
    }

    public static void main(String[] args) {
        try {
            recurse();
        } catch (StackOverflowError e) {
            System.out.println("Depth: " + count);
        }
    }
}