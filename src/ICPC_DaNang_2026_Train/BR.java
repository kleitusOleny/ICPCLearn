import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BR {
    
    public static int gcd(int a,int b){
        if (b == 0)return a;
        return gcd(b,a %b);
    }
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int a[] = new int[6];
        int[]b = new int[6];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < 6; i++) {
            a[i] = Integer.parseInt(st.nextToken());
        }
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < 6; i++) {
            b[i] = Integer.parseInt(st.nextToken());
        }
        
        int cnt = 0;
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
                if (a[i] > b[j]){
                    cnt++;
                }
            }
        }
        int div = gcd(cnt,36);
        System.out.println((cnt/div)  +"/" + (36/div));
        
        
        
    }
    
    
}
/*
01111
01120
01201
02011
10111
01210
0
 */
