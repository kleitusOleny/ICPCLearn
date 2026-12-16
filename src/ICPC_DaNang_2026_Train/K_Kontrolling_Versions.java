import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class K_Kontrolling_Versions {
    static Set<Integer>[] change;
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int n = Integer.parseInt(br.readLine());
        change = new HashSet[n+1];
        for (int i = 0; i < change.length; i++) {
            change[i] = new HashSet<>();
        }
        ArrayList<Integer>[] adj = new ArrayList[n + 1];
        for (int i = 0; i < adj.length; i++) {
            adj[i] = new ArrayList<>();
        }
        for (int i = 0; i < n - 1; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            adj[u].add(v);
            adj[v].add(u);
        }
        int q = Integer.parseInt(br.readLine());
        int cnt = 1;
        while (q-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            String type = st.nextToken();
            int x = Integer.parseInt(st.nextToken());
            switch (type) {
                case "C": {
                    change[x].add(cnt++);
                    break;
                }
                case "R": {
                    int parent = adj[x].get(0);
                    change[x].addAll(change[parent]);
//                    change[parent].clear();
                    break;
                }
                case "Q": {
                    System.out.println(change[x].size());
                    break;
                }
                case "P": {
                    int parent = adj[x].get(0);
                    change[parent].addAll(change[x]);
                    break;
                }
            }
            System.out.println(Arrays.toString(change));
        }
    }
}
