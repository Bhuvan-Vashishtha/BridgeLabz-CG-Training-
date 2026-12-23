import java.util.*;

public class Problem4_Pascals_Triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the rows: ");
        int n = sc.nextInt();
        for(int i=0;i<n;i++){
            row(i);
        }
        
    }
    static void row(int n){
        int res = 1;
        System.out.print(res +" ");
        for(int i=1;i<=n;i++){
            res = res * (n-i+1)/i;
            System.out.print(res + " ");
        }
        System.out.println();
    }
}
