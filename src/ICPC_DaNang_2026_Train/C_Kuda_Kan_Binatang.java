import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class C_Kuda_Kan_Binatang {
    
    static Map<Integer, List<Integer>> map;
    
    static public void findMax(int s, int d) {
        List<Integer> max = new ArrayList<>();
        map.forEach((key, lst) -> {
            int len = Math.min(s - 1, lst.size());
            
            int val = 0;
            for (int i = lst.size() - len; i < lst.size(); i++) {
                val += lst.get(i);
            }
            max.add(val);
        });
        
        max.sort((o1, o2) -> o2 - o1);
        int val = 0;
        for (int i = 0; i < Math.min(max.size(), d) - 1; i++) {
            val += max.get(i);
        }
        System.out.println(val);
        
        
    }
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int n = Integer.parseInt(br.readLine());
        map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int c = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());
            
            List<Integer> lst;
            lst = map.getOrDefault(c, new ArrayList<>());
            lst.add(w);
            map.put(c, lst);
        }
        
        map.forEach((key, val) -> {
            val.sort(Comparator.comparingInt(o -> o));
        });
        
        int t = Integer.parseInt(br.readLine());
        for (int i = 0; i < t; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            findMax(Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()));
        }
    }
}
