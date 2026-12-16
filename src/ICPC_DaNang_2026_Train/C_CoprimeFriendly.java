import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class C_CoprimeFriendly {
    int[]prime = new int[1000006];
    
    public static void primeFactor(){
    
    }
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        primeFactor();
        while (t-- > 0){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int l =Integer.parseInt(st.nextToken());
            int r = Integer.parseInt(st.nextToken());
            
        }
        
        
    }
}
/*
3
1 2
1 3
2184 2200

1 2 3 4

1 2 3
2 3
1 2 3 4
2 3 4
3 4
1 2

1 2 3 4 5

4 5
3 4 5
2 3 4 5
1 2 3 4 5
1 2
2 3
3 4
1 2 3
2 3 4
3 4 5
1 2 3 4

5 6 7 8 9 10 11 12

5 6 7 8 9 10 11
6 7 8 9 10 11
7 8 9 10 11
8 9 10 11
9 10 11
10 11
5 6 7 8 9 10 11 12
6 7 8 9 10 11 12
7 8 9 10 11 12
8 9 10 11 12
9 10 11 12
10 11 12
11 12
5 6
7 8
8 9
9 10
5 6 7
6 7 8
7 8 9
8 9 10


5 6 7 8
6 7 8 9
7 8 9 10
5 6 7 8 9
6 7 8 9 10
5 6 7 8 9 10

2184 2^3 × 3 × 7 × 13
2185 5 × 19 × 23
2186 2 × 1093
2187 3^7
2188 2^2 × 547
2189 11 × 199
2190 2 × 3 × 5 × 73
2191 7 × 313
2192 2^4 × 137
2193 3 × 17 × 43
2194 2 × 1097
2195 5 × 439
2196 2^2 × 3^2 × 61
2197 13^3
2198 2 × 7 × 157
2199 3 × 733
2200 2^3 × 5^2 × 11


 */

