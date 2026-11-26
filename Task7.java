// Task7.java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Task7 {

    static class DList<T1, T2> {
        private final List<T1> values = new ArrayList<>();
        private final List<List<T2>> lists = new ArrayList<>();

        public void add(T1 value, List<T2> list) {
            values.add(value);
            lists.add(new ArrayList<>(list));
        }

        public int size()              { return values.size(); }
        public T1 getValue(int i)      { return values.get(i); }
        public List<T2> getList(int i) { return lists.get(i); }
        public int indexOf(T1 value)   { return values.indexOf(value); }

        public List<List<T2>> getListsByValue(T1 value) {
            List<List<T2>> result = new ArrayList<>();
            for (int i = 0; i < values.size(); i++)
                if (values.get(i).equals(value)) result.add(lists.get(i));
            return result;
        }

        public void removeAt(int i) { values.remove(i); lists.remove(i); }

        public void removeByValue(T1 value) {
            for (int i = values.size() - 1; i >= 0; i--)
                if (values.get(i).equals(value)) removeAt(i);
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < size(); i++)
                sb.append(values.get(i)).append(" -> ").append(lists.get(i)).append('\n');
            return sb.toString();
        }
    }

    public static void main(String[] args) {
        System.out.println("=== ЗАДАНИЕ 7: DList ===");

        DList<Integer, Integer> d = new DList<>();
        d.add(1, Collections.singletonList(1));
        d.add(2, Arrays.asList(1, 1));
        d.add(3, Arrays.asList(1, 2));
        d.add(4, Arrays.asList(1, 3));
        d.add(4, Arrays.asList(2, 2));
        d.add(5, Arrays.asList(2, 3));

        System.out.println("Содержимое DList:");
        System.out.print(d);

        System.out.println("getValue(3) = " + d.getValue(3));
        System.out.println("getList(3)  = " + d.getList(3));
        System.out.println("Списки для значения 4: " + d.getListsByValue(4));

        d.removeByValue(4);
        System.out.println("\nПосле removeByValue(4):");
        System.out.print(d);
    }
}