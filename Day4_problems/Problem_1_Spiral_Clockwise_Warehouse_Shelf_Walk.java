import java.util.*;

public class Problem_1_Spiral_Clockwise_Warehouse_Shelf_Walk {
    public static void main(String[] args) {
        int[][] grid = {{1, 2, 3, 4},
                        {5, 6, 7, 8},
                        {9, 10, 11, 12}};
        int top = 0;
        int left = 0;
        int bottom = grid.length-1;
        int right = grid[0].length-1;
        ArrayList<Integer> list = new ArrayList<>();
        

        while(top <= bottom && left <= right){
            //top 
            for(int i=left;i<=right;i++){
                list.add(grid[top][i]);
            }
            top++;
            
            //right
            for(int i=top;i<=bottom;i++){
                list.add(grid[i][right]);
            }
            right--;
            //bottom
            if(top<=bottom){
            for(int i=right;i>=left;i--){
                list.add(grid[bottom][i]);
            }
        
            bottom--;
        }
            //left
            if(left<=right){
            for(int i=bottom;i>=top;i--){
                list.add(grid[i][left]);
            }
            left++;
        }
        }
        System.out.print("Spiral Order: ");
        print(list);
        
    }
    static void print(ArrayList<Integer> ans){
        for(int i=0;i<ans.size();i++){
            System.out.print(ans.get(i)+" ");
        }
    }
}
