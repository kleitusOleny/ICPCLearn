package CodeForce_Global_Round_29;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class A_ShortestIncreasingPath {
    static StringBuilder sb = new StringBuilder();
    static void shortestIncreasingPath(int x, int y){
        
        if (y > x){
            sb.append(2).append("\n");
            return;
        }
        if (x - y <= 1 || y == 1){
            sb.append(-1).append("\n");
            return;
        }
        sb.append(3).append("\n");
    }
    public static void main(String[] args)  throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int nTest = Integer.parseInt(br.readLine());
        for (int test = 0; test < nTest; test++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());
            shortestIncreasingPath(x,y);
        }
        System.out.println(sb.toString().trim());
    }
}
