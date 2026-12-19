import java.util.*;
public class problem_5_three_factor{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Credit Score: ");
        int score = sc.nextInt();
        System.out.print("Annual Income: ");
        int aI = sc.nextInt();
        System.out.print("Debt Ratio: ");
        int dR = sc.nextInt();

        if(score < 600){
            System.out.println("Rejected");
        }
        else if((score >= 600 && score < 750) && dR <= 35 && aI >= 400000){
            System.out.println("Approved (Standard 11.5%)");
        }
        else if(score >= 750 && dR <= 40){
            System.out.println("Approved (Prime 9.0%))");
        }
        else{
            System.out.println("Manual Review");
        }
    }
}