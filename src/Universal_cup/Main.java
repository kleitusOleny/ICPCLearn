import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        
        // For each n and k where 1 <= n <= N and 1 <= k <= K,
        // we need to count valid Legend Tuples
        long result = countLegendTuples(N, K);
        
        // Output using StringBuilder for efficiency
        StringBuilder sb = new StringBuilder();
        sb.append(result % 10000007);
        System.out.print(sb);
    }
    
    private static long countLegendTuples(int N, int K) {
        // For each n, k pair, we need to check if it's a Legend Tuple
        // A number is a Legend Tuple if it can be formed using the given rules
        // This is a dynamic programming approach where dp[n][k] represents
        // whether (n,k) is a Legend Tuple
        
        boolean[][] dp = new boolean[N + 1][K + 1];
        
        // Initialize base cases: (1,k) is always a Legend Tuple
        for (int k = 1; k <= K; k++) {
            dp[1][k] = true;
        }
        
        // Fill the dp table
        for (int n = 1; n <= N; n++) {
            for (int k = 1; k <= K; k++) {
                if (dp[n][k]) {
                    // Rule 2: If (n,k) is Legend, then (n+k,k) is also Legend
                    if (n + k <= N) {
                        dp[n + k][k] = true;
                    }
                    // Rule 3: If (n,k) is Legend, then (n,k) is also Legend
                    // (already handled by dp initialization)
                }
            }
        }
        
        // Count total valid Legend Tuples
        long count = 0;
        for (int n = 1; n <= N; n++) {
            for (int k = 1; k <= K; k++) {
                if (dp[n][k]) {
                    count++;
                }
            }
        }
        
        return count;
    }
}