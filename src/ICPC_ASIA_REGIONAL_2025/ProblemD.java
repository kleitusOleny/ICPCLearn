package ICPC_ASIA_REGIONAL_2025;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class ProblemD {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        
        for (int i = 0; i < t; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());
            
            StringBuilder sb = new StringBuilder();
            int cnt = 1;
            for (int j = 0; j < n; j++) {
                for (int k = 0; k < m; k++) {
                    sb.append(cnt++).append(" ");
                }
                sb.append("\n");
            }
            System.out.println(sb.toString().trim());
        }
    }
}
