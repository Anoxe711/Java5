// Task1.java
public class Task1 {

    static class Pair<T1, T2> {
        public T1 first;
        public T2 second;

        public Pair(T1 first, T2 second) {
            this.first = first;
            this.second = second;
        }

        public T1 getFirst()  { return first; }
        public T2 getSecond() { return second; }
        public void setFirst(T1 first)   { this.first = first; }
        public void setSecond(T2 second) { this.second = second; }

        public static <A, B> Pair<A, B> make_pair(A a, B b) {
            return new Pair<>(a, b);
        }

        @Override
        public String toString() { return "(" + first + ", " + second + ")"; }
    }

    public static void main(String[] args) {
        System.out.println("=== ЗАДАНИЕ 1: Pair ===");

        Pair<Integer, Integer> p1 = Pair.make_pair(42, 7);
        System.out.println("p1 = " + p1);
        System.out.println("first = " + p1.getFirst() + ", second = " + p1.getSecond());

        Pair<String, Double> p2 = new Pair<>("PI", 3.14159);
        System.out.println("p2 = " + p2);

        p2.setSecond(2.71828);
        System.out.println("p2 после setSecond = " + p2);

        Pair<Integer, String> p3 = Pair.make_pair(1, "one");
        System.out.println("p3 = " + p3);

        // p1 = p2; // ошибка компиляции — разные типы
    }
}