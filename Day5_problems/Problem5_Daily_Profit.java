import java.util.*;

public class Problem5_Daily_Profit {
    public static void main(String[] args) {
        int[] arr = {-2, -1, 3, 4, -1, 2, 1, -5};
        int n = arr.length;
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;
        int maxValue = Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            maxValue = Math.max(maxValue, arr[i]);
            currSum += arr[i];
            if(currSum < 0){
                currSum = 0;
            }
            maxSum = Math.max(currSum, maxSum);
        }
        System.out.println(maxSum>0 ? maxSum : maxValue);
    }
}
