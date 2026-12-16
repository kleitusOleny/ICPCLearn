import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class E_MergeNotSort {
    static Map<Integer, List<Integer>> map = new HashMap<>();
    static int n;
    static int[] a, b;
    
    public static void resolve() {
        int ia = 0, ib = 0;
        boolean swap = true;
        for (Map.Entry e : map.entrySet()) {
            int index = 0;
            List<Integer> lst = (List<Integer>) e.getValue();
            if (lst.size() <= n) {
                if (swap) {
                    a[ia++] = lst.get(index++);
                }else {
                    b[ib++] = lst.get(index++);
                }
            }
            swap = !swap;
        }
    }
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        n = Integer.parseInt(br.readLine());
        int[] ar = new int[2 * n];
        
        List<Integer> lst = new ArrayList<Integer>();
        StringTokenizer st = new StringTokenizer(br.readLine());
        ar[0] = Integer.parseInt(st.nextToken());
        int val = ar[0];
        lst.add(val);
        for (int i = 1; i < 2 * n; i++) {
            ar[i] = Integer.parseInt(st.nextToken());
            
            
            if (ar[i] > val) {
                map.put(val, lst);
                System.out.println(lst);
                lst = new ArrayList<Integer>();
                val = ar[i];
            }
            lst.add(ar[i]);
        }
        map.put(val, lst);
        System.out.println(map);
        
        a = new int[n];
        b = new int[n];
        resolve();
    }
}
