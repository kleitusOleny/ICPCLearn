import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;


public class J_2026_Central_Vietnam {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int iChamp = 0;
        int[]score = new int[20];
        for (int i = 0; i < 20; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int val = Integer.parseInt(st.nextToken());
            score[i] = val;
            if (val > score[i]){
                iChamp = i;
            }
        }
        for (int i = 0; i < 20; i++) {
            if (i != iChamp) {
                score[i] -= (score[iChamp] - 9);
            }
        }
        for (int i = 0; i < 20; i++) {
            if (i == iChamp) continue;
            if (score[i] >= 0){
                System.out.println("NO");
                return;
            }
        }
        System.out.println("YES");
    }
}
