public class StringPerformance {
    public static void main(String[] args) {
        long start = System.nanoTime();

        String s = "";
        for (int i = 0; i < 50000; i++)
            s += "Java";

        long stringTime = System.nanoTime() - start;

        start = System.nanoTime();

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 50000; i++)
            sb.append("Java");

        long builderTime = System.nanoTime() - start;

        System.out.println("String: " + stringTime / 1e6 + " ms");
        System.out.println("StringBuilder: " + builderTime / 1e6 + " ms");
    }
}