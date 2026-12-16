import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class A_easy_as_ABC {
    static char[][] grid = new char[3][3];
    static String bestWord = "ZZZ";
    static int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
    static int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};
    static boolean[][] visited;
    public static void dfs(int x, int y, String curWord) {
        curWord += grid[x][y];
        
        if (curWord.length() == 3) {
            if (curWord.compareTo(bestWord) < 0) {
                bestWord = curWord;
            }
            return;
        }
        
        visited[x][y] = true;
        
        for (int i = 0; i < 8; i++) {
            int newR = x + dx[i];
            int newC = y + dy[i];
            
            if (newR >= 0 && newR < 3 && newC >= 0 && newC < 3 && !visited[newR][newC]) {
                dfs(newR, newC, curWord);
            }
        }
        
        visited[x][y] = false;
    }
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        for (int i = 0; i < 3; i++) {
            grid[i] = br.readLine().toCharArray();
        }
        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                visited = new boolean[3][3];
                dfs(i, j, "");
            }
        }
        
        System.out.println(bestWord);
    }
}