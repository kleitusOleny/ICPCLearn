import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class B_BeybladeAssembly {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int n = Integer.parseInt(br.readLine());
        
        double sumW = 0;
        double maxW = -1;
        
        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            
            int m = Integer.parseInt(st.nextToken());
            int h = Integer.parseInt(st.nextToken());
            
            long[]x = new long[m];
            long[]y = new long[m];
            
            for (int j = 0; j < m; j++) {
                st = new StringTokenizer(br.readLine());
                x[j] = Integer.parseInt(st.nextToken());
                y[j] = Integer.parseInt(st.nextToken());
            }
            
            long sx = 0;
            long sy = 0;
            
            for (int j = 0; j < m; j++) {
                int next = (j + 1) % m;
                
                long crossProduct = x[j] * y[next] + x[next] * y[j];
                sx += (x[j] + x[next]) * crossProduct;
                sy += (y[j] + y[next]) * crossProduct;
            }
            
            double dsx = (double) sx;
            double dsy = (double) sy;
            
            
            double w = h*Math.sqrt(dsx*dsx + dsy*dsy);
            
            sumW+= w;
            if (w > maxW){
                maxW = w;
            }
        }
        
        if (2*maxW <= sumW + 1e-7){
            System.out.println("Balanced");
        }else {
            System.out.println("Imbalanced");
        }
    }
}
