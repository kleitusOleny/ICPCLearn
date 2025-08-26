import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

public class ICPC_Asia_2024 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        Set<Integer> a= new HashSet<Integer>();
        for (int i = 0; i < 4; i++) {
            a.add(Integer.parseInt(st.nextToken()));
        }
        for (int i = 1; i < 5; i++) {
            if (!a.contains(i)) System.out.println(i);
        }
    }
}
