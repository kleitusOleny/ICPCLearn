import java.util.Arrays;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

class Solution {
    int n, m;
    int[][] a;
    int[] dx = new int[]{1, -1, 0, 0};
    int[] dy = new int[]{0, 0, 1, -1};
    record Pair(int x, int y, int val){}
    
    public int[] bfs(){
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(0, 0, a[0][0]));

        boolean[][] visited = new boolean[n][m];
        visited[0][0] = true;
        
        while (!q.isEmpty()){
            Pair u = q.poll();
            boolean isPeak = true;
            
            for (int i = 0; i < 4; i++) {
                int newX = u.x + dx[i];
                int newY = u.y + dy[i];

                if (newX >= 0 && newX < n && newY >= 0 && newY < m){
                    if (a[newX][newY] > u.val){
                        isPeak = false;
                        
                        if (!visited[newX][newY]) {
                            visited[newX][newY] = true;
                            q.add(new Pair(newX, newY, a[newX][newY]));
                        }
                    }
                }
            }
            if (isPeak) {
                return new int[]{u.x, u.y};
            }
        }
        return new int[]{-1, -1};
    }
    
    public int[] findPeakGrid(int[][] mat) {
        n = mat.length;
        m = mat[0].length;
        a = mat;
        return bfs();
    }
    
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(Arrays.toString(s.findPeakGrid(new int[][]{{10,20,15},{21,30,14},{7,16,32}})));
    }
}