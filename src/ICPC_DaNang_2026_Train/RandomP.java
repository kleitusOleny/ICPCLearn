public class RandomP {
    int[] dx = {1, -1, 0, 0};
    int[] dy = {0, 0, 1, -1};
    int n, m;
    char[][] a;
    String target;
    
    public boolean DFS(int x, int y, int pos) {
        if (pos == target.length()) {
            return true;
        }
        if (x < 0 || x >= n || y < 0 || y >= m || a[x][y] != target.charAt(pos)) {
            return false;
        }
        
        char temp = a[x][y];
        a[x][y] = '#';
        
        for (int i = 0; i < 4; i++) {
            int newX = x + dx[i];
            int newY = y + dy[i];
            if (DFS(newX, newY, pos + 1)) {
                return true;
            }
        }
        a[x][y] = temp;
        return false;
    }
    
    public boolean exist(char[][] board, String word) {
        n = board.length;
        m = board[0].length;
        a = board;
        target = word;
        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (board[i][j] == word.charAt(0)) {
                    if (DFS(i, j, 0)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}