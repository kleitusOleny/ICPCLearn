import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class ImStupid {
    
    static int n;
    static long cnt = 0;
    
    public static List<Integer> mergeSort(int l, int r, List<Integer> a) {
        if (l == r) {
            List<Integer> lst = new ArrayList<>();
            lst.add(a.get(l));
            return lst;
        }
        
        int mid = (l + r) / 2;
        List<Integer> left = mergeSort(l, mid, a);
        List<Integer> right = mergeSort(mid + 1, r, a);
        
        int pt = 0;
        List<Integer> lst = new ArrayList<>();
        
        for (int i = 0; i < left.size(); i++) {
            while (pt < right.size() && left.get(i) > right.get(pt)) {
                lst.add(right.get(pt++));
                cnt += left.size() - i;
            }
            lst.add(left.get(i));
        }
        
        while (pt < right.size()) {
            lst.add(right.get(pt++));
        }
        
        return lst;
    }
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        String firstLine = br.readLine();
        if (firstLine == null) return;
        int ntc = Integer.parseInt(firstLine.trim());
        
        for (int tc = 0; tc < ntc; tc++) {
            cnt = 0;
            n = Integer.parseInt(br.readLine().trim());
            List<Integer> a = new ArrayList<>();
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                a.add(Integer.parseInt(st.nextToken()));
            }
            
            mergeSort(0, n - 1, a);
            System.out.println(cnt);
        }
    }
}