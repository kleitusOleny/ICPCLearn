import java.io.*;
import java.util.*;

public class mazepath {
    static int n, m, k;
    static boolean[][] blocked;
    static long[][] dp;
    static long[] fact, invFact;
    static final int MOD = 1000000007;
    
    static final int LIMIT = 1000;
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        m = Integer.parseInt(st.nextToken());
        n = Integer.parseInt(st.nextToken());
        k = Integer.parseInt(st.nextToken());

        prepareCombinatorics(m + n);

        int h = Math.min(m, LIMIT);
        int w = Math.min(n, LIMIT);
        
        blocked = new boolean[h + 2][w + 2];
        dp = new long[h + 2][w + 2];

        for (int i = 0; i < k; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            if (u <= h && v <= w) {
                blocked[u][v] = true;
            }
        }

        dp[1][1] = 1;
        for (int i = 1; i <= h; i++) {
            for (int j = 1; j <= w; j++) {
                if (i == 1 && j == 1) continue;
                if (blocked[i][j]) {
                    dp[i][j] = 0;
                    continue;
                }
                long fromTop = (i > 1) ? dp[i - 1][j] : 0;
                long fromLeft = (j > 1) ? dp[i][j - 1] : 0;
                dp[i][j] = (fromTop + fromLeft) % MOD;
            }
        }
        
        if (m <= LIMIT && n <= LIMIT) {
            System.out.println(dp[m][n]);
            return;
        }
        
        long totalWays = 0;
        
        if (m > h) {
            for (int j = 1; j <= w; j++) {
                if (dp[h][j] > 0) {
                    long waysToFinish = nCr((m - (h + 1)) + (n - j), m - (h + 1));
                    long ways = (dp[h][j] * waysToFinish) % MOD;
                    totalWays = (totalWays + ways) % MOD;
                }
            }
        }
        
        if (n > w) {
            for (int i = 1; i <= h; i++) {
                if (dp[i][w] > 0) {
                    long waysToFinish = nCr((m - i) + (n - (w + 1)), m - i);
                    long ways = (dp[i][w] * waysToFinish) % MOD;
                    totalWays = (totalWays + ways) % MOD;
                }
            }
        }
        
        System.out.println(totalWays);
    }

    static long nCr(int n, int r) {
        if (r < 0 || r > n) return 0;
        return fact[n] * invFact[r] % MOD * invFact[n - r] % MOD;
    }

    static void prepareCombinatorics(int max) {
        fact = new long[max + 1];
        invFact = new long[max + 1];
        fact[0] = 1;
        for (int i = 1; i <= max; i++) fact[i] = (fact[i - 1] * i) % MOD;
        invFact[max] = power(fact[max], MOD - 2);
        for (int i = max - 1; i >= 0; i--) invFact[i] = (invFact[i + 1] * (i + 1)) % MOD;
    }

    static long power(long base, long exp) {
        long res = 1;
        base %= MOD;
        while (exp > 0) {
            if (exp % 2 == 1) res = (res * base) % MOD;
            base = (base * base) % MOD;
            exp /= 2;
        }
        return res;
    }
}