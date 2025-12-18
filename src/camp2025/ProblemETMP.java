package camp2025;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class ProblemETMP {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        double[] a = new double[4];
        for (int i = 0; i < 4; i++) a[i] = Double.parseDouble(st.nextToken());
        double target = Double.parseDouble(br.readLine());
        Arrays.sort(a);
        
        double max = -1;
        int cnt = 0;
        for (double i = 100;i <= 2000; i+= 1) {
            double[]arr = Arrays.copyOf(a,5);
            arr[4] = i/100;
            Arrays.sort(arr);
            
            double sum = arr[1] + arr[2] + arr[3];
            
            if (sum <= target *3){
                max = i/100;
                cnt++;
            }
        }
        
        if (cnt == 0) {
            System.out.println("impossible");
        } else if (cnt == 1901) {
            System.out.println("infinite");
        } else {
            System.out.printf("%.2f\n", max);
        }
    }
}
