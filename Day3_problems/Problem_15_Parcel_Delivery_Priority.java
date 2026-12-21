import java.util.*;

public class Problem_15_Parcel_Delivery_Priority {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Fragile: ");
        String fragile = sc.nextLine();
        System.out.print("Perishable: ");
        String perishable = sc.nextLine();
        System.out.print("Express: ");
        String express = sc.nextLine();
        System.out.print("Distance: ");
        int distance = sc.nextInt();

        int priority_score = 0;
        
        if(fragile.equalsIgnoreCase("yes")){
            priority_score += 40;
        }
        if(perishable.equalsIgnoreCase("yes")){
            priority_score += 50;
        }
        if(express.equalsIgnoreCase("yes")){
            priority_score += 30;
        }

        if(distance > 200){
            priority_score += 20;
        }

        System.out.println("Priority Score: "+ priority_score);
        if(priority_score >= 80){
            System.out.println("Tier: Tier-1 Urgent");
        }
        else if(priority_score >= 40 && priority_score < 80){
            System.out.println("Tier: Tier-2 Fast");
        }
        else if(priority_score < 40){
            System.out.println("Tier: Tier-3 Standard");
        }
    }
}
