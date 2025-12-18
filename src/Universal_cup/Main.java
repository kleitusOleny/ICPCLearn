package Universal_cup;

import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        int run = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'O') run += 2;
            else run++;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(".-".repeat(Math.max(0, run)));
        System.out.println(sb.toString().trim());
    }
}