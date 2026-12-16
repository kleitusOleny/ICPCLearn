import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

public class ProblemF {
    static int n,m;
    static long cnt,sizeRow, sizeCol;
    static int[] row,col;
    public static void solve(){
        for (int i = 1; i < n; i++) {
            if (row[i] != row[i+1]){
                sizeRow++;
            }
            if (col[i] != col[i+1]){
                sizeCol++;
            }
        }
        cnt = sizeCol * sizeRow;
    }
    
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        
        row = new int[n+1];
        col = new int[n+1];
        
        for (int i = 1; i < n+1; i++) {
            row[i] = i %2;
            col[i] = (i+1) % 2;
        }
        
        cnt = n * m;
        for (int i = 0; i < m; i++) {
            sizeCol = 1;
            sizeRow = 1;
            st = new StringTokenizer(br.readLine());
            if ("ROW".equalsIgnoreCase(st.nextToken())){
                int pos = Integer.parseInt(st.nextToken());
                row[pos] = (row[pos]+1) % 2;
            }else {
                int pos = Integer.parseInt(st.nextToken());
                col[pos] = (col[pos]+1) % 2;
            }
            solve();
            System.out.println(cnt);
        }
        
        
    }
}
