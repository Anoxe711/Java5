// Task10.java
import java.util.ArrayList;
import java.util.List;

public class Task10 {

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
    }

    static class Person implements ContainsKey<String> {
        private final String surname;
        private final int age;
        private final String phone;

        public Person(String surname, int age, String phone) {
            this.surname = surname; this.age = age; this.phone = phone;
        }

        public String getSurname() { return surname; }
        public int getAge()        { return age; }
        public String getPhone()   { return phone; }

        @Override
        public boolean contains(String value) { return surname.equals(value); }

        @Override
        public String toString() {
            return surname + " (возраст " + age + ", тел. " + phone + ")";
        }
    }

    static class SurnameHashFunction extends HashFunction<String> {
        public SurnameHashFunction(int tableSize) { super(tableSize); }
        @Override
        public int hash(String s) {
            int sum = 0;
            for (char c : s.toCharArray()) sum += c;
            return Math.floorMod(sum, tableSize);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== ЗАДАНИЕ 10: Person + HashTable ===");

        int size = 11;
        HashTable<Person, String> table =
                new HashTable<>(size, new SurnameHashFunction(size));

        String[] surnames = {
            "ИВАНОВ","ЛОБАНОВ","БАЛОНОВ","ПЕТРОВ","СИДОРОВ",
            "СМИРНОВ","КУЗНЕЦОВ","ПОПОВ","СОКОЛОВ","ЛЕБЕДЕВ"
        };
        for (int i = 0; i < surnames.length; i++)
            table.add(new Person(surnames[i], 20 + i, "+7-900-" + (1000000 + i)),
                      surnames[i]);

        System.out.println("Поиск всех фамилий:");
        for (String s : surnames) {
            Person p = table.find(s);
            System.out.println("  " + s + " -> " + (p == null ? "не найден" : p));
        }

        System.out.println("Поиск несуществующего: " + table.find("НОВИКОВ"));
        System.out.println("Удаление ЛОБАНОВ: " + table.remove("ЛОБАНОВ"));
        System.out.println("Повторный поиск ЛОБАНОВ: " + table.find("ЛОБАНОВ"));
    }
}