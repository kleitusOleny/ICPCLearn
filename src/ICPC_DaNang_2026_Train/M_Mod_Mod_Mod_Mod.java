import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class M_Mod_Mod_Mod_Mod {
    static long n;
    
    public static long gcd(long a, long b){
        if (b == 0) return a;
        return gcd(b, b % a);
    }
    
    public static List<Long> fact(long x) {
        List<Long> res = new ArrayList<>();
        for (long i = 2; i * i <= x; i++) {
            while (x % i == 0) {
                if (!res.contains(i)) {
                    res.add(i);
                }
                x /= i;
            }
        }
        if (x > 1) {
            res.add(x);
        }
        return res;
    }
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        long t = Long.parseLong(br.readLine());
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            n = Long.parseLong(br.readLine());
            if (n == 4 || n == 5 || n == 9) {
                System.out.println("-1 -1");
                continue;
            }
            if (n % 2 == 0) {
                System.out.print(2 + " ");
                long y = (n / 2);
                y = (y % 2 == 0 ? y - 1 : y);
                System.out.println(y);
            } else {
                List<Long> lst = fact(n);
                if (lst.size() >= 2) {
                    System.out.println(lst.get(0) + " " + lst.get(1));
                } else {
                    long x = -1,y = -1;
                    for (int i = 0; i < 20; i++) {
                        lst = fact(n-i);
                        if (lst.size() >= 2 && lst.get(0) > i){
                            x = lst.get(0);
                            y = lst.get(1);
                        }
                    }
                    
                    System.out.println(x + " " + y);
                }
            }
        }
        System.out.println(sb);
    }
}