public class ProcessArray {
    public int processArray(int[]arr, int n){
        int i = 0;
        int count = 0;
        int sum = 0;
        while (i < n) {
            if (arr[i] > 0) {
                sum += arr[i];
                count++;
            }
            i++;
        }
        if (count > 0){
            return sum / count;
        }else {
            return 0;
        }
    }
}
