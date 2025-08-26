package CodeForce_1043;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/*
5
1111
12
55
999999999999999999
1000000000000000000

 */
public class TheSecretNumber {
    public static void main(String[] args) throws IOException {
        StringBuilder sb = new StringBuilder();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int nTest = Integer.parseInt(br.readLine());
        for (int i = 0; i < nTest; i++) {
            StringBuilder num = new StringBuilder("11");
            StringBuilder res = new StringBuilder();
            long n = Long.parseLong(br.readLine());
            int count = 0;
            while (num.length() <= String.valueOf(n).length()){
                if (n % Long.parseLong(num.toString()) == 0){
                    res.insert(0, n / Long.parseLong(num.toString()) + " ");
                    count++;
                }
                num.insert(1,'0');
            }
            sb.append(count).append("\n");
            if (!res.isEmpty()){
                sb.append(res.toString().trim()).append("\n");
            }
        }
        System.out.println(sb.toString().trim());
    }
}
