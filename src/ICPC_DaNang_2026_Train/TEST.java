import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class TEST {
    static int N = 20005;
    static int[]tree = new int[N*4];
    
    public static int get(int i, int l, int r, int L, int R){
        if (l > R || L > r){
            return 0;
        }
        if (L <= l && r <= R){
            return tree[i];
        }
        
        int mid = l + (r - l)/2;
        int left = get(i*2,l,mid,L,R);
        int right = get(i*2 + 1, mid + 1, r,L,R);
        
        return left + right;
    }
    
    public static void update(int i, int l, int r, int pos){
        if (pos < l || pos > r){
            return;
        }
        if (l == r){
            tree[i]++;
            return;
        }
        int mid = l + (r - l)/2;
        update(2*i,l,mid,pos);
        update(2*i+1,mid+1,r,pos);
        
        tree[i] = tree[2*i] + tree[2*i+1];
    }
    
    public List<Integer> countSmaller(int[] nums) {
        List<Integer>ans = new ArrayList<>();
        int offset = 10000;
        for (int i = nums.length - 1; i >= 0 ; i--) {
            int val = nums[i] + offset;
            ans.add(get(1,0,N,0,val - 1));
            update(1,0, N, val);
            
        }
        return ans.reversed();
    }
    
    public static void main(String[] args) {
        TEST t = new TEST();
        System.out.println(t.countSmaller(new int[]{5,2,6,1}));
    }
}
