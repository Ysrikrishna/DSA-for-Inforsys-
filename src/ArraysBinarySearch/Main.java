package ArraysBinarySearch;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int K = sc.nextInt();

        int[] a = new int[N + 1];

        for (int i = 1; i <= N; i++) {
            a[i] = sc.nextInt();
        }

        int[][] dp = new int[K + 1][N + 1];

        // Initialize with very small values
        for (int i = 0; i <= K; i++) {
            Arrays.fill(dp[i], Integer.MIN_VALUE);
        }

        dp[0][0] = 0;

        // DP
        for (int k = 1; k <= K; k++) {

            for (int i = k; i <= N; i++) {

                HashMap<Integer, Integer> freq = new HashMap<>();

                int maxFreq = 0;

                // Build group from j+1 to i
                for (int j = i; j >= k; j--) {

                    freq.put(a[j], freq.getOrDefault(a[j], 0) + 1);

                    maxFreq = Math.max(maxFreq, freq.get(a[j]));

                    if (dp[k - 1][j - 1] != Integer.MIN_VALUE) {

                        dp[k][i] = Math.max(
                                dp[k][i],
                                dp[k - 1][j - 1] + maxFreq
                        );
                    }
                }
            }
        }

        System.out.println(dp[K][N]);

        sc.close();
    }
}