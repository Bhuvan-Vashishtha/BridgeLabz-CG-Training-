import java.util.*;
public class problem_11_University_Ending_score_converter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the marks of subject 1: ");
        int sub1 = sc.nextInt();
        System.out.print("Enter the marks of subject 2: ");
        int sub2 = sc.nextInt();
        System.out.print("Enter the marks of subject 3: ");
        int sub3 = sc.nextInt();
        float percentage = (sub1+sub2+sub3)/3;

        float score = percentage/10;
        System.out.println("Percentage: "+ percentage+"%");
        System.out.println("Score: "+score);
        
        if(score >= 8.5 && (sub1 >= 50 && sub2 >= 50 && sub3 >= 50)){
            System.out.println("Standing: First Division with Distinction");
        }
        else if(score >= 6.0f){
            System.out.println("Standing: First Division");
        }
        else if(score >= 4.0f){
            System.out.println("Standing: Pass");
        }
        else{
            System.out.println("Standing: Fail");
        }
        
    }
}
