package CodeForce_1043;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Homework {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int nTest = Integer.parseInt(br.readLine());
        for (int i = 0; i < nTest; i++) {
            int nA = Integer.parseInt(br.readLine());
            StringBuilder sA = new StringBuilder(br.readLine());
            int nB = Integer.parseInt(br.readLine());
            String sB = br.readLine();
            String type = br.readLine();
            int pos = 0;
            for (int j = 0; j < nB; j++) {
                if (type.charAt(j % type.length()) == 'D'){
                    sA.append(sB.charAt(pos++));
                }else{
                    sA.insert(0, sB.charAt(pos++));
                }
            }
            System.out.println(sA.toString().trim());
        }
    }
}
