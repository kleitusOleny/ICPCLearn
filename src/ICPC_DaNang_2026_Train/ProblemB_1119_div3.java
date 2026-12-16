import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

public class ProblemB_1119_div3 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        while (t-- > 0){
            int n = Integer.parseInt(br.readLine());
            StringTokenizer st = new StringTokenizer(br.readLine());
            int odd = 0;
            int even0 = 0;
            int even2 = 0;
            for (int i = 0; i < n; i++) {
                int val = Integer.parseInt(st.nextToken());
                if (val % 2 != 0){
                    odd++;
                }else if (val / 2 % 2 == 0){
                    even0++;
                }else {
                    even2++;
                }
            }
            System.out.println(Math.max(odd,Math.max(even0,even2)));
        }
    }
}
