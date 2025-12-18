package ICPC_ASIA_REGIONAL_2025;

import khop_va_cau.DFSTree;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

/*
1
16 16
1 1 1 1 2 2 2 2 3 3 3 3 4 4 4 4
1 4
2 4
3 4
4 8
5 8
6 8
7 8
8 12
9 12
10 12
11 12
12 16
13 16
14 16
15 16
16 4
*/

public class ProblemE {
    static int cnt = 0;
    static boolean[]track;
    static List<Pair> set;
    static class Pair{
        public int x,y;
        Pair(int x, int y){
            this.x = x;
            this.y = y;
        }
        
        @Override
        public boolean equals(Object o) {
            if (!(o instanceof Pair pair)) return false;
            return (x == pair.x && y == pair.y) || (x == pair.y && y == pair.x);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(x, y);
        }
        
        @Override
        public String toString() {
            return x + " " + y;
        }
    }
    
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t =  Integer.parseInt(br.readLine());
        for (int test = 0; test < t; test++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());
            
            st = new StringTokenizer(br.readLine());
            int[] dir = new int[n + 1];
            for (int i = 1; i <= n; i++) {
                dir[i] = Integer.parseInt(st.nextToken());
            }
            
            List<Integer>[] adj = new List[n + 1];
            for (int i = 1; i < adj.length; i++) {
                adj[i] = new ArrayList<>();
            }
            
            for (int i = 1; i <= m; i++) {
                st = new StringTokenizer(br.readLine());
                int x = Integer.parseInt(st.nextToken());
                int y = Integer.parseInt(st.nextToken());
                adj[x].add(y);
                adj[y].add(x);
            }
            track = new boolean[n+1];
            cnt = 0;
            set = new ArrayList<>();
//            System.out.println(Arrays.toString(adj));
            DFS(adj,dir);
            System.out.println(cnt);
        }
    }
    
    private static void DFS(List<Integer>[] adj,int[] dir) {
        Queue<Integer>q = new LinkedList<Integer>();
        q.add(1);
        track[1] = true;
        while (!q.isEmpty()){
            int u = q.poll();
            
            for (int v: adj[u]){
                if (!track[v]){
                    track[v] = true;
                    q.add(v);
                    
                }
                if (dir[u] != dir[v] && !set.contains(new Pair(u,v))){
                    set.add(new Pair(u,v));
                    cnt++;
                }
            }
        }
        
    }
}
