package CodeForce_Global_Round_29;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class B_MultipleConstruction {
    static StringBuilder sb = new StringBuilder();
    static int[]res;
    static void calcArray(int n){
        int[]res = new int[2*n + 1];
        res[1] = 1;
        if (n == 1){
            sb.append(1).append(" ").append("1").append("\n");
        }else {
            int index = 2;
            for (int i = 3; i <= n; i++) {
                if (index == 2*n) break;
                if (res[index] == 0){
                    res[index] = i;
                    res[index + i] = i;
                    index++;
                }else{
                    while (index + i -1<= 2*n){
                        index ++;
                        if (res[index] == 0) {
                            res[index] = i;
                            res[index + i] = i;
                            index++;
                            break;
                        }
                    }
                }
            }
            for (int i = 1; i <= 2*n; i++) {
                if (res[i] == 0 && res[i+2] == 0){ res[i] =2; res[i+2] = 2;}
                else
                    res[i] =1;
            }
        }
        for (int i = 1; i < 2*n+1; i++) {
            sb.append(res[i]).append(" ");
        }
        sb.append("\n");
    }
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int nTest = Integer.parseInt(br.readLine());
        for (int test = 0; test < nTest; test++) {
            int n = Integer.parseInt(br.readLine());
            calcArray(n);
            
        }
        System.out.println(sb.toString().trim());
    }
}
