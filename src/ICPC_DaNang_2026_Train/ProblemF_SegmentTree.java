import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;

public class ProblemF_SegmentTree {
    
    static int n, m;
    static int N = 500005;
    static long[] treeRow = new long[N * 4];
    static long[] treeCol = new long[N * 4];
    static int[] valRow = new int[N];
    static int[] valCol = new int[N];
    
    public static void buildSegmentTree(int i, int l, int r, long[] tree, int[] val) {
        if (l == r) {
            tree[i] = 1;
            val[l] = l % 2;
            return;
        }
        int mid = (l + r) / 2;
        buildSegmentTree(i * 2, l, mid, tree, val);
        buildSegmentTree(i * 2 + 1, mid + 1, r, tree, val);

        tree[i] = tree[i * 2] + tree[i * 2 + 1];
        
        if (val[mid] == val[mid + 1]) {
            tree[i]--;
        }
    }
    
    static void update(int i, int l, int r, int pos, long[] tree, int[] val) {
        if (l == r) {
            val[l] = (val[l] + 1) % 2;
            return;
        }
        int mid = (l + r) / 2;
        if (pos <= mid) {
            update(i * 2, l, mid, pos, tree, val);
        } else {
            update(i * 2 + 1, mid + 1, r, pos, tree, val);
        }
        tree[i] = tree[i * 2] + tree[i * 2 + 1];
        if (val[mid] == val[mid + 1]) {
            tree[i]--;
        }
    }
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        
        buildSegmentTree(1, 1, n, treeRow, valRow);
        buildSegmentTree(1, 1, n, treeCol, valCol);
        
        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            
            if ("ROW".equalsIgnoreCase(st.nextToken())) {
                int pos = Integer.parseInt(st.nextToken());
                update(1, 1, n, pos, treeRow, valRow);
            } else {
                int pos = Integer.parseInt(st.nextToken());
                update(1, 1, n, pos, treeCol, valCol);
            }
            
            System.out.println(treeRow[1] * treeCol[1]);
        }
    }
}
