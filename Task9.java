// Task9.java
import java.util.ArrayList;
import java.util.List;

public class Task9 {

    interface ContainsKey<K> {
        boolean contains(K value);
    }

    static abstract class HashFunction<K> {
        protected final int tableSize;
        public HashFunction(int tableSize) { this.tableSize = tableSize; }
        public abstract int hash(K s);
    }

    static class HashTable<T extends ContainsKey<K>, K> {
        private final List<T>[] table;
        private final HashFunction<K> hashFunction;

        @SuppressWarnings("unchecked")
        public HashTable(int size, HashFunction<K> hashFunction) {
            this.table = new List[size];
            for (int i = 0; i < size; i++) table[i] = new ArrayList<>();
            this.hashFunction = hashFunction;
        }

        public void add(T elem, K key) {
            int h = Math.floorMod(hashFunction.hash(key), table.length);
            table[h].add(elem);
        }

        public T find(K key) {
            int h = Math.floorMod(hashFunction.hash(key), table.length);
            for (T e : table[h]) if (e.contains(key)) return e;
            return null;
        }

        public boolean remove(K key) {
            int h = Math.floorMod(hashFunction.hash(key), table.length);
            return table[h].removeIf(e -> e.contains(key));
        }

        public int tableSize() { return table.length; }
    }

    static class Record implements ContainsKey<String> {
        final String key;
        Record(String key) { this.key = key; }
        public boolean contains(String v) { return key.equals(v); }
        @Override public String toString() { return "Record(" + key + ")"; }
    }

    static class SimpleHash extends HashFunction<String> {
        SimpleHash(int n) { super(n); }
        public int hash(String s) {
            int sum = 0;
            for (char c : s.toCharArray()) sum += c;
            return Math.floorMod(sum, tableSize);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== ЗАДАНИЕ 9: HashTable ===");

        HashTable<Record, String> t = new HashTable<>(11, new SimpleHash(11));
        t.add(new Record("ИВАНОВ"),  "ИВАНОВ");
        t.add(new Record("ЛОБАНОВ"), "ЛОБАНОВ");
        t.add(new Record("БАЛОНОВ"), "БАЛОНОВ"); // коллизия с ЛОБАНОВ
        t.add(new Record("ПЕТРОВ"),  "ПЕТРОВ");

        System.out.println("Размер таблицы: " + t.tableSize());
        System.out.println("find(ИВАНОВ)  = " + t.find("ИВАНОВ"));
        System.out.println("find(ЛОБАНОВ) = " + t.find("ЛОБАНОВ"));
        System.out.println("find(БАЛОНОВ) = " + t.find("БАЛОНОВ"));
        System.out.println("find(СИДОРОВ) = " + t.find("СИДОРОВ"));

        System.out.println("remove(ЛОБАНОВ) = " + t.remove("ЛОБАНОВ"));
        System.out.println("find(ЛОБАНОВ)   = " + t.find("ЛОБАНОВ"));
    }
}