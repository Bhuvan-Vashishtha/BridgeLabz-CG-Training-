import java.util.*;
public class Problem_3_Terrain_Map_Saddle_Spotter{
    public static void main(String[] args) {
        int[][] grid = {{3,7,8},
                        {9,11,13},
                        {15,16,17}};
        int n = grid.length;
        int m = grid[0].length;

        for(int i=0;i<n;i++){
            int min = grid[i][0];
            int col = 0;
            for(int j=0;j<m; j++){
                if(grid[i][j] < min){
                    min = grid[i][j];
                    col = j;
                }
            }

            int max = grid[0][col];

            for(int k=0;k<n;k++){
                if(grid[k][col] > max){
                    max = grid[k][col];
                }
            }

            if(min == max){
                System.out.println("Saddle Point: " + min +
                    " at (Row " + (i+1) + ", Col " + (col+1) + ")"
                );
                return;
            }

        }
        System.out.println("No Saddle Point Found");
        
        
    }
}