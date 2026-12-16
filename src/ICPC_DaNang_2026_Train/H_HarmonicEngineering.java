import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class H_HarmonicEngineering {
    
    static int[]parents;
    static boolean[]cycle;
    record Edge(int u, int v, int w) implements Comparable<Edge>{
        @Override
        public int compareTo(Edge o) {
            return o.w - w;
        }
    }
    
    public static int find(int i){
        int root = i;
        while (root != parents[root]) {
            root = parents[root];
        }
        int cur = i;
        while (cur != root) {
            int nxt = parents[cur];
            parents[cur] = root;
            cur = nxt;
        }
        return root;
    }
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n =Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        
        Edge[]edges = new Edge[m];
        long totalW = 0;
        
        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());
            
            edges[i] = new Edge(u,v,w);
            totalW += w;
        }
        
        Arrays.sort(edges);
        
        parents = new int[n+1];
        cycle = new boolean[n+1];
        for (int i = 0; i < parents.length; i++) {
            parents[i] = i;
        }
        
        long keptW = 0;
        for (Edge e: edges){
            int u = find(e.u);
            int v = find(e.v);
            
            if (u == v){
                if (!cycle[u]){
                    cycle[u] = true;
                    keptW += e.w;
                }
            }else {
                if (!cycle[u] || !cycle[v]){
                    parents[u] = v;
                    cycle[v] = cycle[u] || cycle[v];
                    keptW += e.w;
                }
            }
        }
        
        System.out.println(totalW - keptW);
    }
}
