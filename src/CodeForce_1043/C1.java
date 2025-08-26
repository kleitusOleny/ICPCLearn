package CodeForce_1043;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class C1 {
    static long cost;
    public static long calc(int x){
        return (long)( Math.pow(3,x+1) + (x*Math.pow(3,x-1)));
    }
    
    public static void solve(int n){
        while (n != 0){
            if (n % 3 != 0){
                cost += (n % 3) *3;
                n -= (n % 3);
            }
            int num = 0;
            long costTMP = 0;
            for (int i = 1; Math.pow(3,i) <= n ; i++) {
                num = (int) Math.pow(3,i);
                costTMP = calc(i);
            }
            n -= num;
            cost += costTMP;
        }
    }
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int nTest = Integer.parseInt(br.readLine());
        for (int test = 0; test < nTest; test++) {
            int n = Integer.parseInt(br.readLine());
            cost = 0;
            solve(n);
            System.out.println(cost);
        }
    }
}

