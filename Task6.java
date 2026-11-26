// Task6.java
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Task6 {

    // --- Bag ---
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

    // --- Pair ---
    static class Pair<T1, T2> {
        public T1 first;
        public T2 second;
        public Pair(T1 first, T2 second) { this.first = first; this.second = second; }
        public static <A, B> Pair<A, B> make_pair(A a, B b) { return new Pair<>(a, b); }
    }

    // --- GenericPairBag ---
    static class GenericPairBag<T1, T2> {
        private final ArrayList<Pair<T1, T2>> list = new ArrayList<>();
        private final Random rnd = new Random();
        public boolean add(Pair<T1, T2> p) { return list.add(p); }
        public Pair<T1, T2> remove() {
            if (list.isEmpty()) return null;
            return list.remove(rnd.nextInt(list.size()));
        }
        public boolean isEmpty() { return list.isEmpty(); }
    }

    public static void main(String[] args) {
        System.out.println("=== ЗАДАНИЕ 6: Турнир ===");
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите N (степень двойки, иначе 8): ");
        int n = 8;
        try { n = sc.nextInt(); } catch (Exception ignored) {}
        if (n < 2 || (n & (n - 1)) != 0) {
            System.out.println("Недопустимое N. Использую 8.");
            n = 8;
        }
        runTournament(n, sc);
    }

    static void runTournament(int n, Scanner sc) {
        Bag teamBag = new Bag(n);
        for (int i = 1; i <= n; i++) teamBag.add("Команда" + i);

        int round = 1;
        while (teamBag.size() > 1) {
            System.out.println("\n=== Раунд " + round + " ===");

            GenericPairBag<String, String> pairBag =
                    new GenericPairBag<>();

            while (teamBag.size() >= 2) {
                String a = (String) teamBag.remove();
                String b = (String) teamBag.remove();
                pairBag.add(Pair.make_pair(a, b));
            }

            while (!pairBag.isEmpty()) {
                Pair<String, String> p = pairBag.remove();
                System.out.println("Играют: " + p.first + " vs " + p.second);
                String winner;
                while (true) {
                    System.out.print("Кто победил (1 — " + p.first +
                            ", 2 — " + p.second + ")? ");
                    String ans = sc.next();
                    if ("1".equals(ans)) { winner = p.first; break; }
                    if ("2".equals(ans)) { winner = p.second; break; }
                    System.out.println("Ответьте 1 или 2.");
                }
                teamBag.add(winner);
            }
            round++;
        }
        System.out.println("\n🏆 Победитель турнира: " + teamBag.get());
    }
}