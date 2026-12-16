import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class A_Dibrikan {
    static String s;
    record Pair(String x, int pos){}
    
    public static String subString(List<Pair> lst){
        StringBuilder sb = new StringBuilder();
        int start = 0;
        for (int i = 0; i < lst.size() - 1; i++) {
            
            int index = lst.get(i).pos;
            int end;
            try {
                end = lst.get(i+1).pos;
            }catch (IndexOutOfBoundsException e){
                end = lst.getLast().pos();
            }
            
            int minPos = -1;
            char minC = Character.MAX_VALUE;
            String tmp = lst.get(i).x;
            
            for (int j = index + tmp.length(); j < end; j++) {
                char c = s.charAt(j);
                if (minC > c){
                    minC = c;
                    minPos = j;
                }
            }
            sb.append(s,start,minPos+1).append(" ");
            start = minPos;
        }
        sb.append(s,start,s.length());
        return sb.toString();
    }
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n =Integer.parseInt(br.readLine());

        for (int i = 0; i < n; i++) {
            s = br.readLine();
            List<Pair> lst = new ArrayList<Pair>();
            for (int j = 0; j < s.length(); j++) {
                char c = s.charAt(j);
                
                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'){
                    StringBuilder tmp = new StringBuilder("" + c);
                    while (j + 1 < s.length()){
                        c = s.charAt(j+1);
                        if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'){
                            tmp.append(c);
                            j++;
                        }else {
                            break;
                        }
                    }
                    lst.add(new Pair(tmp.toString(),j -tmp.length() + 1));
                }
            }
            System.out.println(subString(lst));
        }
    }
}
/*
10
dibrikan
buktikan
metmetka
basndonsa
ipa
sbk
gemblung
mvavei
keusaian
amman

 */
