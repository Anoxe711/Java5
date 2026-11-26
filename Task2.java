// Task2.java
import java.util.Random;

public class Task2 {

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
        public final int capacity()    { return items.length; }
    }

    public static void main(String[] args) {
        System.out.println("=== ЗАДАНИЕ 2: Bag ===");

        Bag bag = new Bag(5);
        System.out.println("Добавляем: 10, \"hi\", 3.14, true, 'x'");
        bag.add(10);
        bag.add("hi");
        bag.add(3.14);
        bag.add(true);
        bag.add('x');

        System.out.println("size = " + bag.size() + ", capacity = " + bag.capacity());
        System.out.println("Попытка добавить 6-й элемент: " + bag.add("лишний"));
        System.out.println("Случайный get(): " + bag.get());
        System.out.println("Случайный get(): " + bag.get());

        System.out.println("Удаляем все элементы:");
        while (!bag.isEmpty()) System.out.println("  remove() -> " + bag.remove());

        System.out.println("size = " + bag.size() + ", isEmpty = " + bag.isEmpty());
    }
}