import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class ProblemA_1119_div3 {
    static int min = 0;
    static int n,m;
    static boolean[]a;
    public static void solve(int s, int e){
        int count = 0;
        for (int i = s; i < e; i++) {
            if (a[i]) count++;
        }
        if (e - s == count) min++;
    }
    
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int t = Integer.parseInt(br.readLine());
        while (t-- > 0){
            min = 0;
            StringTokenizer st = new StringTokenizer(br.readLine());
            n = Integer.parseInt(st.nextToken());
            m = Integer.parseInt(st.nextToken());
            a = new boolean[n];
            String s = br.readLine();
            for (int i = 0; i < n; i++) {
                a[i] = s.charAt(i) == '1';
            }
            
            for (int i = 0; i < n; i+=m) {
                solve(i,i+m);
            }
            System.out.println(min);
        }
    }
}
