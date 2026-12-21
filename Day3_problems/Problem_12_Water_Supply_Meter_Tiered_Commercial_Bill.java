import java.util.*;
public class Problem_12_Water_Supply_Meter_Tiered_Commercial_Bill{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Usage quantity: ");
        int usage = sc.nextInt();
        double levy = 0.0; 
        double usage_charge = 0.0;
        if(usage >= 0 && usage <= 20){
            usage_charge = usage * 15;
        }
        else if(usage > 20  && usage <= 50){
            usage_charge = 20 * 15 + (usage - 20) * 28;
        }
        else if(usage > 50){
            usage_charge = 20 * 15 + 30 * 28 + (usage - 50) * 42;
        }

        if(usage > 60){
            levy = usage_charge * 0.12;
        }

        System.out.println("Usage Charge: "+ usage_charge);
        System.out.println("Levy (12%): "+ levy);
        System.out.println("Total: "+ (usage_charge + levy));
    }
}