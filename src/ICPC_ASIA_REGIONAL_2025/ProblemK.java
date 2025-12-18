package ICPC_ASIA_REGIONAL_2025;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class ProblemK {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        
        outer:
        for (int i = 0; i < t; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            String[]line = st.nextToken().split("|");
            int kt = 0;
            int t1 = 0;
            int max = (n + 1) / 2;
            
            for (int k = 0; k < line.length;k++){
                String win = line[k];
                if ("1".equals(win)) t1++;
                if ("K".equals(win)) kt++;
                if (t1 > max || kt > max || ((t1 == max || kt == max) && k < line.length -1)) {
                    System.out.println("CantBe");
                    continue outer;
                }
            }
            
            if (kt == max){
                System.out.println("KayTee");
            }else if (t1 == max){
                System.out.println("TeaOne");
            }else{
                System.out.println("MoveOn");
            }
        }
    }
}
