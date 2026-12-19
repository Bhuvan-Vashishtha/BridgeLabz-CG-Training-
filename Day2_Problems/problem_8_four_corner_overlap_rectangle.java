import java.util.*;
public class problem_8_four_corner_overlap_rectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] zone1 = new int[2][2];
        int[][] zone2 = new int[2][2];
        int c=1;
        for(int i=0;i<2;i++){
            for(int j=0;j<2;j++){
                System.out.printf("Enter %d element of zone1: ", c++);
                zone1[i][j] = sc.nextInt();
            }
        }
        c = 1;
        for(int i=0;i<2;i++){
            for(int j=0;j<2;j++){
                System.out.printf("Enter %d element of zone2: ", c++);
                zone2[i][j] = sc.nextInt();
            }
        }

        
        int x1 = zone1[0][0];
        int x2 = zone1[1][0];
        int x3 = zone2[0][0];
        int x4 = zone2[1][0];

        int y1 = zone1[0][1];
        int y2 = zone1[1][1];
        int y3 = zone2[0][1];
        int y4 = zone2[1][1];
        int width = Math.min(x2, x4) - Math.max(x1, x3);
        int height = Math.min(y2, y4) - Math.max(y1, y3);

        if(width > 0 && height > 0){
            System.out.println("Zones Overlap: Yes");
            System.out.println("Overlap Area: "+ (double) width * height);
        }
        else{
            System.out.println("Zones are not overlaping");
        }
    }
}
