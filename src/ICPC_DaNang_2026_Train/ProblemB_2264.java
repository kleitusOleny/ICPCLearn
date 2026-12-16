import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class ProblemB_2264 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        outer:
        while (t-- > 0){
            int n = Integer.parseInt(br.readLine());
            List<Integer>reverse = new ArrayList<>();
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int i = 1; i <= n; i++) {
                int val = Integer.parseInt(st.nextToken());
                if (val != i){
                    reverse.add(val);
                }
            }
            
            for (int i = 1; i < reverse.size(); i++) {
                if (reverse.get(i) > reverse.get(i-1)){
                    System.out.println("NO");
                    continue outer;
                }
            }
            
            System.out.println("YES");
        }
    }
}
