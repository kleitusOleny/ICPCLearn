import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Main {
    
    public static List<Integer> mergeSort(int l, int r, List<Integer> a){
        if (l == r){
            List<Integer> lst = new ArrayList<>();
            lst.add(a.get(l));
            System.out.println(a.get(l));
            return lst;
        }
        
        int mid = ( l + r) /2;
        List<Integer>left = mergeSort(l,mid,a);
        List<Integer>right = mergeSort(mid + 1, r, a);
        
        int pt = 0;
        
        List<Integer> lst = new ArrayList<>();
        for (Integer i : left) {
            while (pt < right.size() && i >= right.get(pt)) {
                lst.add(right.get(pt++));
            }
            lst.add(i);
        }
        
        while (pt <= right.size() - 1){
            lst.add(right.get(pt++));
        }
        return lst;
    }
    
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int n = Integer.parseInt(br.readLine());
        List<Integer>a = new ArrayList<>();
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            a.add(Integer.parseInt(st.nextToken()));
        }
        System.out.println(a);
        System.out.println(mergeSort(0,n - 1,a));
        
    }
}