import java.util.*;

public class Problem6_gridRowZeroCleaner {
    public static void main(String[] args) {
        int[][] grid = {{1, 1, 1},
                        {1, 0, 1},
                        {1, 1, 1}};
        int n = grid.length;
        int m = grid[0].length;
        boolean[] row = new boolean[n];
        boolean[] col = new boolean[m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j] == 0){
                    row[i] = true;
                    col[j] = true;
                }
            }
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(row[i] || col[j]){
                    grid[i][j] = 0;
                }
            }
        }

        print(grid);
        
    }
    static void print(int[][] arr){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
