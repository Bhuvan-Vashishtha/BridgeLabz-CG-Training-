import java.util.*;

public class Problem8_longestConsecutive {
    public static void main(String[] args) {
        int[] arr = {100, 4, 200, 1, 3, 2};
        Arrays.sort(arr);
        int n = arr.length;
        int maxCount = 0;
        int currCount = 1;
        for(int i=0;i<n-1;i++){
            int nextNum = arr[i]+1;
            
            if(arr[i+1] == nextNum){
                currCount++;
            }
            else{
                currCount = 0;
            }
            maxCount = Math.max(currCount, maxCount);
        }
        System.out.println(maxCount);
    }
}
