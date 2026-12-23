import java.util.*;

public class Problem_2_Grid_90_Degree_Clockwise_Floor {
    public static void main(String[] args) {
        int[][] grid = {{1,2,3},
                        {4,5,6},
                        {7,8,9}};
        int n = grid.length;
        int m = grid[0].length;
        int[][] ans = new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                ans[j][n-i-1] = grid[i][j];
            }
        }
        System.out.println("Rotated 90 Clockwise:");
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(ans[i][j]+ " ");
            }
            System.out.println();
        }
    }
}
