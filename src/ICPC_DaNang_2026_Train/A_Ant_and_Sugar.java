import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class A_Ant_and_Sugar {
    
    static int n, m;
    static List<Integer>[] a;
    
    static int maxVal = 200000;
    static int maxNode = 20*maxVal;
    static int[] ls, rs, count;
    static long[] sum;
    static int[] tree;
    static int nodeCnt = 0;
    static long[] ans;
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        
        a = new ArrayList[m + 1];
        for (int i = 0; i <= m; i++) {
            a[i] = new ArrayList<>();
        }
        
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            a[u].add(v);
        }
        
        ls = new int[maxNode];
        rs = new int[maxNode];
        count = new int[maxNode];
        sum = new long[maxNode];
        tree = new int[m + 1];
    
        tree[0] = build(1, maxVal);
        
        for (int i = 1; i <= m; i++) {
            tree[i] = tree[i - 1];
            for (int val : a[i]) {
                tree[i] = insert(tree[i], 1, maxVal, val);
            }
        }
        
        ans = new long[m + 1];
        
        solve(0, m, 0, m, maxVal);
//        System.out.println(Arrays.toString(ans));
        
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= m; i++) {
            sb.append(ans[i]).append(" ");
        }
        System.out.println(sb.toString().trim());
    }
    
    static int build(int l, int r) {
        int node = ++nodeCnt;
        if (l == r) {
            return node;
        }
        int mid = l + (r - l) / 2;
        ls[node] = build(l, mid);
        rs[node] = build(mid + 1, r);
        return node;
    }
    
    static int insert(int pre, int l, int r, int val) {
        int node = ++nodeCnt;
        ls[node] = ls[pre];
        rs[node] = rs[pre];
        count[node] = count[pre] + 1;
        sum[node] = sum[pre] + val;
        
        if (l == r) {
            return node;
        }
        
        int mid = l + (r - l) / 2;
        if (val <= mid) {
            ls[node] = insert(ls[pre], l, mid, val);
        } else {
            rs[node] = insert(rs[pre], mid + 1, r, val);
        }
        return node;
    }
    
    static long query(int node, int l, int r, int k) {
        if (count[node] == 0 || k == 0) return 0;
        if (count[node] <= k) return sum[node];
        if (l == r) {
            return (long) k * l;
        }
        
        int mid = l + (r - l) / 2;
        int rightCount = count[rs[node]];

        if (k <= rightCount) {
            return query(rs[node], mid + 1, r, k);
        } else {
            return sum[rs[node]] + query(ls[node], l, mid, k - rightCount);
        }
    }
    
    static void solve(int l, int r, int L, int R, int MAX_VAL) {
        if (l > r) return;
        
        int mid = l + (r - l) / 2;
        long bestVal = -1;
        int bestOpt = -1;
        
        int end = Math.min(mid, R);
        for (int x = L; x <= end; x++) {
            int k = mid - x;
            if (k < 0) continue;
            
            long cur = query(tree[x], 1, MAX_VAL, k);
            if (cur > bestVal) {
                bestVal = cur;
                bestOpt = x;
            }
        }
        
        if (bestOpt == -1) {
            bestOpt = L;
            bestVal = 0;
        }
        
        ans[mid] = bestVal;
        solve(l, mid - 1, L, bestOpt, MAX_VAL);
        solve(mid + 1, r, bestOpt, R, MAX_VAL);
    }
}