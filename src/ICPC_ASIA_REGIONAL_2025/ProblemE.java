package ICPC_ASIA_REGIONAL_2025;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class ProblemE {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int t = Integer.parseInt(br.readLine());
        for (int test = 0; test < t; test++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());
            
            st = new StringTokenizer(br.readLine());
            int[] dir = new int[n + 1];
            for (int i = 1; i <= n; i++) {
                dir[i] = Integer.parseInt(st.nextToken());
            }
            
            int cnt = 0;
            for (int i = 0; i < m; i++) {
                st = new StringTokenizer(br.readLine());
                int u = Integer.parseInt(st.nextToken());
                int v = Integer.parseInt(st.nextToken());
                
                if ((dir[u] % 2) != (dir[v] % 2)) {
                    cnt++;
                }
            }
            sb.append(cnt).append('\n');
            
            
        }
        System.out.print(sb);
    }
    
}
