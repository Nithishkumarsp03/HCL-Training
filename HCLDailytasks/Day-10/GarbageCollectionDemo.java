import java.util.*;

public class GarbageCollectionDemo {
    public static void main(String[] args) {
        List<byte[]> list = new ArrayList<>();

        for (int i = 0; i < 20; i++) {
            list.add(new byte[1024 * 1024]);

            if (i % 3 == 0)
                list.clear();
        }

        System.gc();
        System.out.println("GC requested");
    }
}