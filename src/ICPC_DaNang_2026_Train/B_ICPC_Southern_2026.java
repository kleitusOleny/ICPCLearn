import java.io.*;
import java.util.StringTokenizer;

public class B_ICPC_Southern_2026 {
    static int N,M,P,Q,L;
    static long[]dK,dA,dB,dC;
    public static int id(int x,int y,int z){
        int strideY = P + 2;
        int strideX = (M + 2) * (P + 2);
        
        return  x*strideX + y*strideY + z;
    }
    
    public static void buildDiffArray(long[]a,int x1,int y1, int z1, int x2, int y2, int z2, long val){
        a[id(x1,y1,z1)] += val;
        
        a[id(x2 + 1,y1,z1)] -= val;
        a[id(x1,y2 + 1,z1)] -= val;
        a[id(x1,y1,z2 + 1)] -= val;
        
        a[id(x2 + 1, y2 + 1, z1)] += val;
        a[id(x2 + 1, y1, z2 +  1)] += val;
        a[id(x1,y2 + 1, z2 + 1)] += val;
        
        a[id(x2 + 1, y2 + 1,z2 + 1)] -= val;
    }
    
    public static void buildPrefix(long[]a,int x1,int y1, int z1, int x2, int y2, int z2){
        for (int x = x1; x <= x2; x++) {
            for (int y = y1; y <= y2; y++) {
                for (int z = z1; z <= z2; z++) {
                    a[id(x,y,z)] += a[id(x-1,y,z)];
                }
            }
        }
        for (int x = x1; x <= x2; x++) {
            for (int y = y1; y <= y2; y++) {
                for (int z = z1; z <= z2; z++) {
                    a[id(x,y,z)] += a[id(x,y-1,z)];
                }
            }
        }
        for (int x = x1; x <= x2; x++) {
            for (int y = y1; y <= y2; y++) {
                for (int z = z1; z <= z2; z++) {
                    a[id(x,y,z)] += a[id(x,y,z-1)];
                }
            }
        }
    }
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st= new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        P = Integer.parseInt(st.nextToken());
        Q = Integer.parseInt(st.nextToken());
        L = Integer.parseInt(st.nextToken());
        
        int len = (N+2) * (M+2) * (P+2);
        
        dK = new long[len];
        dA = new long[len];
        dB = new long[len];
        dC = new long[len];
        for (int i = 0; i < Q; i++) {
            st = new StringTokenizer(br.readLine());
            int x1 = Integer.parseInt(st.nextToken());
            int y1 = Integer.parseInt(st.nextToken());
            int z1 = Integer.parseInt(st.nextToken());
            int x2 = Integer.parseInt(st.nextToken());
            int y2 = Integer.parseInt(st.nextToken());
            int z2 = Integer.parseInt(st.nextToken());
            long S = Integer.parseInt(st.nextToken());
            long A = Integer.parseInt(st.nextToken());
            long B = Integer.parseInt(st.nextToken());
            long C = Integer.parseInt(st.nextToken());
            
            long K  = S - A*x1 - B*y1 - C*z1;
            
            buildDiffArray(dK, x1, y1, z1, x2, y2, z2, K);
            buildDiffArray(dA, x1, y1, z1, x2, y2, z2, A);
            buildDiffArray(dB, x1, y1, z1, x2, y2, z2, B);
            buildDiffArray(dC, x1, y1, z1, x2, y2, z2, C);
        }
        
        buildPrefix(dK,1,1,1,N+1,M+1,P+1);
        buildPrefix(dA,1,1,1,N+1,M+1,P+1);
        buildPrefix(dB,1,1,1,N+1,M+1,P+1);
        buildPrefix(dC,1,1,1,N+1,M+1,P+1);
        
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < L; i++) {
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());
            int z = Integer.parseInt(st.nextToken());
            sb.append(dK[id(x,y,z)] + x*dA[id(x,y,z)] + y*dB[id(x,y,z)] + z*dC[id(x,y,z)]).append("\n");
        }
        PrintWriter pw = new PrintWriter(new BufferedOutputStream(System.out));
        pw.println(sb);
        pw.flush();
    }
}
