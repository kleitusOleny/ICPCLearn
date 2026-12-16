import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

public class ProblemF_ICPC_Southern_2026 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        int[]a = new int[26];
        for (int i = 0; i < s.length(); i++) {
            a[s.charAt(i) - 'A']++;
        }
        int pair = 0;
        for (int i = 0; i < 26; i++) {
            if (a[i] == s.length()){
                System.out.println(-1);
                return;
            }
            pair += a[i]/2;
        }
        
        if (s.length() % 2 == 0){
            System.out.println(pair*2 == s.length() ? pair - 1 : pair + 1);
        }else {
            int maxPair = (s.length()+1)/2 - 1;
            int res = pair + 1;
            System.out.println(Math.min(maxPair,res));
        }
    }
}
