import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class DaySo {
    static long[] prefix;
    static long L, R;
    
    static class Pair {
        int i; int j; long cnt;
        
        public Pair(int i, int j, long cnt) {
            this.i = i;
            this.j = j;
            this.cnt = cnt;
        }
    }
    
    public static Pair calcPairNum(int i, int j) {
        if (i >= j) {
            return new Pair(i, j, 0);
        }
        
        int mid = (i + j) / 2;
        Pair left = calcPairNum(i, mid);
        Pair right = calcPairNum(mid + 1, j);
        
        long currentCount = left.cnt + right.cnt;
        
        int low = i;
        int high = i;
        
        for (int v = mid + 1; v <= j; v++) {
            while (low <= mid && prefix[low] < prefix[v] - R) {
                low++;
            }
            while (high <= mid && prefix[high] <= prefix[v] - L) {
                high++;
            }
            currentCount += (high - low);
        }
        
        merge(i, mid, j);
        
        return new Pair(i, j, currentCount);
    }
    
    private static void merge(int i, int mid, int j) {
        long[] temp = new long[j - i + 1];
        int left = i, right = mid + 1, k = 0;
        
        while (left <= mid && right <= j) {
            if (prefix[left] <= prefix[right]) {
                temp[k++] = prefix[left++];
            } else {
                temp[k++] = prefix[right++];
            }
        }
        
        while (left <= mid) {
            temp[k++] = prefix[left++];
        }
        while (right <= j) {
            temp[k++] = prefix[right++];
        }
        
        System.arraycopy(temp, 0, prefix, i, temp.length);
    }
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        L = Long.parseLong(st.nextToken());
        R = Long.parseLong(st.nextToken());
        
        prefix = new long[n + 1];
        prefix[0] = 0;
        
        st = new StringTokenizer(br.readLine());
        for (int i = 1; i <= n; i++) {
            long val = Long.parseLong(st.nextToken());
            prefix[i] = prefix[i - 1] + val;
        }
        
        System.out.println(calcPairNum(0, n).cnt);
    }
}