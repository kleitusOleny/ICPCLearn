package camp2025;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class ProblemE {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        double[] a = new double[4];
        for (int i = 0; i < 4; i++) a[i] = Double.parseDouble(st.nextToken());
        double target = Double.parseDouble(br.readLine());
        Arrays.sort(a);
        
        final double EPS = 1e-9;
        double sumMiddle = a[1] + a[2];
        
        if (sumMiddle <= 2 * target - EPS || a[1] + a[2] + a[3] < 3 * target - EPS) {
            System.out.println("infinite");
            return;
        }
        
        if (a[0] + a[1] + a[2] > 3 * target + EPS) {
            System.out.println("impossible");
            return;
        }
        
        double res = 3 * target - (a[1] + a[2]);
        
        if (res < a[0] - EPS || res > a[3] + EPS) {
            System.out.println("impossible");
        } else {
            if (res > a[3] - EPS) res = a[3];
            else if (res < a[0] + EPS) res = a[0];
            System.out.printf("%.2f", res);
        }
    }
}
