import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Map;
import java.util.StringTokenizer;

public class RandomProblem {
    static char[]lake;
    static int []dp;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        
        for (int caseT = 0; caseT < t; caseT++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken());
            
            String s = br.readLine();
            lake = new char[n];
            for (int i = 0; i < n; i++) {
                lake[i] = s.charAt(i);
            }
            
            dp = new int[n+2];
            Arrays.fill(dp,Integer.MAX_VALUE);
            dp[0] = 0;
            for (int i = 0; i <= n; i++) {
                if (dp[i] == Integer.MAX_VALUE) continue;
                
                if (i == 0 || lake[i-1] == 'L'){
                    for (int j = 1; j <= m; j++) {
                        int nextStep = i + j;
                        if (i + j > n + 1) nextStep = n+1;
                        
                        if (nextStep == n + 1 || lake[nextStep - 1] != 'C') {
                            dp[nextStep] = Math.min(dp[nextStep], dp[i]);
                        }
                    }
                }else if (lake[i - 1] == 'W'){
                    int nextStep = i + 1;
                    if (nextStep > n + 1) nextStep = n + 1;
                    
                    if (nextStep == n + 1 || lake[nextStep - 1] != 'C') {
                        dp[nextStep] = Math.min(dp[nextStep], dp[i] + 1);
                    }
                }
            }
            
            System.out.println(dp[n] + " " + k);
            if (dp[n + 1] <= k){
                System.out.println("Yes");
            }else{
                System.out.println("No");
            }
            
            System.out.println(Arrays.toString(dp));
        }
    }
}
