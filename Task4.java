// Task4.java
import java.util.Random;

public class Task4 {

    static class Bag {
        private final Object[] items;
        private int size;
        private final Random rnd = new Random();
        public Bag(int capacity) {
            if (capacity <= 0) throw new IllegalArgumentException("capacity > 0");
            this.items = new Object[capacity];
        }
        public final boolean add(Object item) {
            if (size >= items.length) return false;
            items[size++] = item; return true;
        }
        public final Object remove() {
            if (size == 0) return null;
            int idx = rnd.nextInt(size);
            Object removed = items[idx];
            items[idx] = items[size - 1];
            items[size - 1] = null;
            size--; return removed;
        }
        public final Object get() {
            if (size == 0) return null;
            return items[rnd.nextInt(size)];
        }
        public final int size()        { return size; }
        public final boolean isEmpty() { return size == 0; }
    }

    static class Pair<T1, T2> {
        public T1 first;
        public T2 second;
        public Pair(T1 first, T2 second) { this.first = first; this.second = second; }
        public static <A, B> Pair<A, B> make_pair(A a, B b) { return new Pair<>(a, b); }
        @Override public String toString() { return "(" + first + ", " + second + ")"; }
    }

    static class GPairBag<T1, T2> {
        private final Bag bag;
        public GPairBag(int capacity) { this.bag = new Bag(capacity); }
        public boolean add(Pair<T1, T2> p) { return bag.add(p); }
        @SuppressWarnings("unchecked")
        public Pair<T1, T2> remove() { return (Pair<T1, T2>) bag.remove(); }
        @SuppressWarnings("unchecked")
        public Pair<T1, T2> get()    { return (Pair<T1, T2>) bag.get(); }
        public int size()            { return bag.size(); }
        public boolean isEmpty()     { return bag.isEmpty(); }
    }

    public static void main(String[] args) {
        System.out.println("=== ЗАДАНИЕ 4: GPairBag ===");

        GPairBag<Integer, String> gp = new GPairBag<>(4);
        gp.add(Pair.make_pair(1, "one"));
        gp.add(Pair.make_pair(2, "two"));
        gp.add(Pair.make_pair(3, "three"));

        System.out.println("size = " + gp.size());
        System.out.println("Случайная get(): " + gp.get());

        System.out.println("Извлекаем:");
        while (!gp.isEmpty()) System.out.println("  " + gp.remove());

        // gp.add(Pair.make_pair("a", 1.0)); // ошибка компиляции
        System.out.println("(попытка добавить пару другого типа не компилируется)");
    }
}