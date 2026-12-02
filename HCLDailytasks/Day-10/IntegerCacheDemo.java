public class IntegerCacheDemo {
    public static void main(String[] args) {
        Integer a = 100, b = 100;
        Integer x = 200, y = 200;

        System.out.println(a == b);       // true
        System.out.println(x == y);       // usually false
        System.out.println(x.equals(y));  // true
    }
}