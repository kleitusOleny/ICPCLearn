import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

public class A_Append_and_Panic {
    record Pair(int val, int len, int pos){}
    static List<Integer> lstChange = new ArrayList<>();
    
    private static void binarySearch(int lo, int hi, int k){
        if (lo > hi) return;
        int mid = lo + (hi - lo) / 2;
        lstChange.add(mid);
        if (mid - lo >= k){
            binarySearch(lo,mid,k);
        }
        if (hi - mid -1 >= k){
            binarySearch(mid+1,hi,k);
        }
    }
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int k  =Integer.parseInt(st.nextToken());
        String s = st.nextToken();
        String[]str = s.split("|");
        List<Pair> lst = new ArrayList<>();
        int n = 1;
        int digit = Integer.parseInt(str[0]);
        int pos = 0;
        boolean isCondition = true;
        for (int i = 1; i < str.length; i++) {
            if (str[i].equals(String.valueOf(digit))){
                n++;
            }else {
                if (n >= k) isCondition = false;
                lst.add(new Pair(digit,n,pos));
                digit = digit == 1 ? 0 : 1;
                n = 1;
                pos = i;
            }
            if (i == str.length - 1) {
                lst.add(new Pair(digit,n,pos));
                if (n >= k) isCondition = false;
            }
        }
        if (isCondition){
            System.out.println(0 + " " + s);
            return;
        }
        
        if (k != 2) {
            for (Pair p : lst) {
                if (p.len >= k) {
                    binarySearch(p.pos, p.pos + p.len, k);
                }
            }
            for (int i: lstChange){
                str[i] = (str[i].equals("1") ? "0" : "1");
            }
        }else {
            for (int i = 1; i < str.length; i++) {
                if (str[i].equals(str[i-1])){
                    lstChange.add(i);
                    str[i] = (str[i].equals("1") ? "0" : "1");
                }
            }
        }
        
//        System.out.println(lstChange);
        System.out.print(lstChange.size() + " ");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length; i++) {
            sb.append(str[i]);
        }
        System.out.println(sb.toString().trim());
    }
}
