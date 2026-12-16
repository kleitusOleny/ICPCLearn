import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class stp2 {
    
    public static void main(String[] args) {
        int max = -1;
        for (int k = 1; k < 100000; k++) {
            
            List<Integer>st = new ArrayList<>(), st2 = new ArrayList<>();
            int n = k;
            for (int i = 0; i < 2 * n; i++) {
                st.add(i + 1);
                st2.add(i + 1);
            }
            
            List<Integer> tmp;
            int cnt = 0;
            do {
                tmp = new ArrayList<>();
                for (int i = 0; i < n; i++) {
                    tmp.add(st2.get(i));
                    tmp.add(st2.get(n + i));
                }
                st2.clear();
                st2.addAll(tmp);
                cnt++;
            }
            while (!tmp.equals(st));
            
            max = Math.max(max,cnt);
        }
        System.out.println(max);
    }
}
