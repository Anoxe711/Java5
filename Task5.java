// Task5.java
import java.util.ArrayList;
import java.util.Random;

public class Task5 {

    static class Pair<T1, T2> {
        public T1 first;
        public T2 second;
        public Pair(T1 first, T2 second) { this.first = first; this.second = second; }
        public static <A, B> Pair<A, B> make_pair(A a, B b) { return new Pair<>(a, b); }
        @Override public String toString() { return "(" + first + ", " + second + ")"; }
    }

    static class GenericPairBag<T1, T2> {
        private final ArrayList<Pair<T1, T2>> list = new ArrayList<>();
        private final Random rnd = new Random();

        public boolean add(Pair<T1, T2> p) { return list.add(p); }
        public Pair<T1, T2> remove() {
            if (list.isEmpty()) return null;
            return list.remove(rnd.nextInt(list.size()));
        }
        public Pair<T1, T2> get() {
            if (list.isEmpty()) return null;
            return list.get(rnd.nextInt(list.size()));
        }
        public int size()        { return list.size(); }
        public boolean isEmpty() { return list.isEmpty(); }
    }

    public static void main(String[] args) {
        System.out.println("=== ЗАДАНИЕ 5: GenericPairBag (ArrayList) ===");

        GenericPairBag<String, Integer> gpb = new GenericPairBag<>();
        gpb.add(Pair.make_pair("a", 1));
        gpb.add(Pair.make_pair("b", 2));
        gpb.add(Pair.make_pair("c", 3));

        System.out.println("size = " + gpb.size());
        System.out.println("get() = " + gpb.get());

        System.out.println("Извлекаем:");
        while (!gpb.isEmpty()) System.out.println("  " + gpb.remove());
    }
}