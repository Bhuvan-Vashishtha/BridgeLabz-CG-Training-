import java.util.*;
public class problem_2 {
    public static void main(String[] args) {
        
    
    Scanner sc = new Scanner(System.in);
    String zone = sc.nextLine();
    int W = sc.nextInt();
    sc.nextLine();
    String haz = sc.nextLine();
    String priority = sc.nextLine();
    float Base_Charge = 1f;
    if(zone.equalsIgnoreCase("E")){
        Base_Charge = W*18;
    }
    else if(zone.equalsIgnoreCase("N")){
        Base_Charge = W*12;
    }
    else if(zone.equalsIgnoreCase("W")){
        Base_Charge = W*14;
    }
    else if(zone.equalsIgnoreCase("S")){
        Base_Charge = W*15;
    }
    float Heavy_fee = 0f;
    float Hazard_fee = 0f;
    if(W>50){
        Heavy_fee = Base_Charge * 0.1f;
    }
    if(haz.equalsIgnoreCase("yes")){
        Hazard_fee = 500f;
    }
    float priority_total = 1f;
    float total = Base_Charge + Heavy_fee + Hazard_fee ;
    if(priority.equalsIgnoreCase("yes")){
        priority_total = total * 1.25f;
    }
    else{
        priority_total = total;
    }

    System.out.println("Zone Base Charge: " + Base_Charge);
    System.out.println("Heavy Fee: " + Heavy_fee);
    System.out.println("Hazard Escort Fee: " + Hazard_fee);
    System.out.println("Priority Total: " + priority_total);


   }
}
