import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int l = sc.nextInt();
            int r = sc.nextInt();
            int total = (l + r) * (r - l + 1) / 2;
            int answer = r - l; // Keeping one number is always possible.

            if (total >= l && total <= r) {
                answer = 0;
            } else {
                // Try each possible beautiful number. The erased numbers must
                // have sum = total - beautifulNumber, and cannot include it.
                for (int beautiful = l; beautiful <= r; beautiful++) {
                    int target = total - beautiful;
                    Map<Integer, Integer> dp = new HashMap<>();
                    dp.put(0, 0);

                    for (int value = l; value <= r; value++) {
                        if (value == beautiful) continue;

                        Map<Integer, Integer> next = new HashMap<>(dp);
                        for (Map.Entry<Integer, Integer> entry : dp.entrySet()) {
                            int sum = entry.getKey() + value;
                            int count = entry.getValue() + 1;
                            Integer old = next.get(sum);
                            if (old == null || count < old) {
                                next.put(sum, count);
                            }
                        }
                        dp = next;
                    }

                    Integer erased = dp.get(target);
                    if (erased != null) {
                        answer = Math.min(answer, erased);
                    }
                    if (answer == 0) break;
                }
            }
            out.append(answer).append('\n');
        }

        System.out.print(out);
        sc.close();
    }
}
