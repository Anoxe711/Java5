// Task8.java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Task8 {

    // --- DList ---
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
        @Override public String toString() {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < size(); i++)
                sb.append(values.get(i)).append(" -> ").append(lists.get(i)).append('\n');
            return sb.toString();
        }
    }

    // --- Алгоритм ---
    static DList<Integer, Integer> solve(int[] coins, int sum) {
        int INF = Integer.MAX_VALUE / 2;
        int[] dp = new int[sum + 1];
        List<List<List<Integer>>> combos = new ArrayList<>();

        for (int i = 0; i <= sum; i++) {
            dp[i] = (i == 0) ? 0 : INF;
            combos.add(new ArrayList<>());
        }
        combos.get(0).add(new ArrayList<>());

        for (int s = 1; s <= sum; s++) {
            for (int c : coins) {
                if (c > s || dp[s - c] == INF) continue;
                int cand = dp[s - c] + 1;
                if (cand < dp[s]) {
                    dp[s] = cand;
                    combos.get(s).clear();
                }
                if (cand == dp[s]) {
                    for (List<Integer> prev : combos.get(s - c)) {
                        List<Integer> copy = new ArrayList<>(prev);
                        copy.add(c);
                        if (!combos.get(s).contains(copy)) combos.get(s).add(copy);
                    }
                }
            }
        }

        DList<Integer, Integer> result = new DList<>();
        for (int s = 0; s <= sum; s++) {
            result.add(s, combos.get(s).isEmpty()
                    ? new ArrayList<>()
                    : combos.get(s).get(0));
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println("=== ЗАДАНИЕ 8: Размен монет ===");

        int[][] sets = { {1,2,5,10}, {1,4,7,9}, {1,2,3} };
        int[] sums   = { 11,          12,          5 };

        for (int k = 0; k < sets.length; k++) {
            System.out.println("\nНабор: " + Arrays.toString(sets[k])
                    + ", сумма = " + sums[k]);
            DList<Integer, Integer> d = solve(sets[k], sums[k]);
            System.out.println("Промежуточные результаты (сумма -> список номиналов):");
            System.out.print(d);
            System.out.println("Оптимум для " + sums[k] + ": " + d.getList(sums[k]));
        }
    }
}