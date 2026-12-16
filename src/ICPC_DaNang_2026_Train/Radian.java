import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.StringTokenizer;

public class Radian {
    record Pair(int x, double len){}
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int phi = Integer.parseInt(st.nextToken());
        double radian = phi * Math.PI / 180;
        int n = Integer.parseInt(st.nextToken());
        List<Pair> lst = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            int cor = Integer.parseInt(st.nextToken());
            int h = Integer.parseInt(st.nextToken());
            lst.add(new Pair(cor,h / Math.tan(radian)));
        }
      
        
        lst.sort(Comparator.comparingInt(o -> o.x));
        double ans = 0;
        double low = lst.getFirst().x, high = lst.getFirst().x + lst.getFirst().len;
        for (Pair p: lst){
            if (!(p.x + p.len < low || p.x > high)) {
                low = Math.min(low, p.x);
                high = Math.max(high, p.x + p.len);
            }else{
                ans += high - low;
                low = p.x;
                high = p.x + p.len;
            }
        }
        ans += high - low;
        System.out.println(ans);
    }
}
