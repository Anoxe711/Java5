// Task3.java
import java.util.Random;

public class Task3 {

    // --- Bag (из Task2) ---
    static class Bag {
        private final Object[] items;
        private int size;
        private final Random rnd = new Random();

        public Bag(int capacity) {
            if (capacity <= 0) throw new IllegalArgumentException("capacity > 0");
            this.items = new Object[capacity];
            this.size = 0;
        }
        public final boolean add(Object item) {
            if (size >= items.length) return false;
            items[size++] = item;
            return true;
        }
        public final Object remove() {
            if (size == 0) return null;
            int idx = rnd.nextInt(size);
            Object removed = items[idx];
            items[idx] = items[size - 1];
            items[size - 1] = null;
            size--;
            return removed;
        }
        public final Object get() {
            if (size == 0) return null;
            return items[rnd.nextInt(size)];
        }
        public final int size()        { return size; }
        public final boolean isEmpty() { return size == 0; }
    }

    // --- Pair (из Task1) ---
    static class Pair<T1, T2> {
        public T1 first;
        public T2 second;
        public Pair(T1 first, T2 second) { this.first = first; this.second = second; }
        public static <A, B> Pair<A, B> make_pair(A a, B b) { return new Pair<>(a, b); }
        @Override public String toString() { return "(" + first + ", " + second + ")"; }
    }

    // --- PairBag ---
    static class PairBag {
        private final Bag bag;
        public PairBag(int capacity) { this.bag = new Bag(capacity); }
        public boolean add(Pair<?, ?> p) { return bag.add(p); }
        public Pair<?, ?> remove() { return (Pair<?, ?>) bag.remove(); }
        public Pair<?, ?> get()    { return (Pair<?, ?>) bag.get(); }
        public int size()          { return bag.size(); }
        public boolean isEmpty()   { return bag.isEmpty(); }
    }

    public static void main(String[] args) {
        System.out.println("=== ЗАДАНИЕ 3: PairBag ===");

        PairBag pb = new PairBag(5);
        pb.add(Pair.make_pair(1, 2));      // Pair<Integer,Integer>
        pb.add(Pair.make_pair("x", 3.5));  // Pair<String,Double>
        pb.add(Pair.make_pair(7, "y"));    // Pair<Integer,String>
        pb.add(Pair.make_pair(true, 'z')); // Pair<Boolean,Character>

        System.out.println("size = " + pb.size());
        System.out.println("Случайная get(): " + pb.get());

        System.out.println("Извлекаем все пары:");
        while (!pb.isEmpty()) System.out.println("  " + pb.remove());

        System.out.println("(в одном PairBag хранились пары разных типов)");
    }
}