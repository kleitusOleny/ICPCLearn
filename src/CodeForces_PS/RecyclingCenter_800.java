package CodeForces_PS;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

import static java.util.Collections.*;

public class RecyclingCenter_800 {
    static int pow = 0;
    static int count = 0;
    public static void solve(int[] a, int c){
        Arrays.sort(a);
        for (int i = 0; i < a.length; i++) {
            a[i] *=2;
        }
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int nTest = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < nTest; i++) {
            count = 0;
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int c = Integer.parseInt(st.nextToken());
            
            int[] low = new int[n+1];
            st = new StringTokenizer(br.readLine());
            for (int j = 1; j <= n; j++) {
                int val = Integer.parseInt(st.nextToken());
                if (val > c){
                    count++;
                } else low[i] = Integer.parseInt(st.nextToken());
            }
            System.out.println(low);
            solve(low,c);
            sb.append(count).append("\n");
        }
        System.out.println(sb.toString().trim());
    }
}
