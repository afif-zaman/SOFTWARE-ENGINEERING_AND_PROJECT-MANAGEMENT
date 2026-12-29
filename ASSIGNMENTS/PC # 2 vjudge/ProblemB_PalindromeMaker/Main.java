import java.util.Scanner;

public class Main {
    private static String makePalindrome(String s) {
        int n = s.length();
        int[][] dp = new int[n][n];

        // dp[i][j] = minimum insertions needed to make s[i..j] a palindrome.
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1;
                if (s.charAt(i) == s.charAt(j)) {
                    dp[i][j] = (len == 2) ? 0 : dp[i + 1][j - 1];
                } else {
                    dp[i][j] = 1 + Math.min(dp[i + 1][j], dp[i][j - 1]);
                }
            }
        }

        StringBuilder left = new StringBuilder();
        StringBuilder right = new StringBuilder();
        int i = 0, j = n - 1;

        while (i < j) {
            char first = s.charAt(i);
            char last = s.charAt(j);

            if (first == last) {
                left.append(first);
                right.append(last);
                i++;
                j--;
            } else if (dp[i + 1][j] < dp[i][j - 1]) {
                // Copy the left character to the right side.
                left.append(first);
                right.append(first);
                i++;
            } else if (dp[i + 1][j] > dp[i][j - 1]) {
                // Copy the right character to the left side.
                left.append(last);
                right.append(last);
                j--;
            } else {
                // Equal insertion count: compare the resulting outer character.
                // The smaller endpoint gives the lexicographically smaller palindrome.
                if (first < last) {
                    left.append(first);
                    right.append(first);
                    i++;
                } else {
                    left.append(last);
                    right.append(last);
                    j--;
                }
            }
        }

        String middle = (i == j) ? String.valueOf(s.charAt(i)) : "";
        return left.toString() + middle + right.reverse();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine().trim());
        StringBuilder out = new StringBuilder();

        for (int caseNo = 1; caseNo <= t; caseNo++) {
            String s = sc.nextLine().trim();
            String palindrome = makePalindrome(s);
            int added = palindrome.length() - s.length();
            out.append("Case ").append(caseNo).append(": ")
               .append(added).append(' ').append(palindrome).append('\n');
        }

        System.out.print(out);
        sc.close();
    }
}
