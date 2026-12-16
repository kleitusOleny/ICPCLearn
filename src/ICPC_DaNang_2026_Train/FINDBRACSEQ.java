import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class FINDBRACSEQ {
    
    static List<Boolean>lst;
    
    public static void calcT(){
        int l = 0,cnt = 0;
        for (boolean val: lst){
            if (val){
                l++;
            }else {
                if (l > 0){
                    l--;
                    cnt++;
                }
            }
        }
        System.out.println(cnt * 2);
    }
    
    
    
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        lst = new ArrayList<>();
        for (int i = 0; i < str.length(); i++) {
            char val = str.charAt(i);
            if (val == '('){
                lst.add(true);
            } else if (val == ')') {
                lst.add(false);
            }
        }
        calcT();
    }
}
