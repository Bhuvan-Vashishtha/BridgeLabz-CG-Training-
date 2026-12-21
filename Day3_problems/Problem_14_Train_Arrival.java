import java.util.*;

public class Problem_14_Train_Arrival {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter departure time: ");
        String departure = sc.nextLine();
        System.out.print("Enter travel duration: ");
        int travel_duration = sc.nextInt(); 
        int hours = Integer.parseInt(departure.split(":")[0]);
        int minutes = Integer.parseInt(departure.split(":")[1]);
    
        int total_minutes = (hours * 60 + minutes) + travel_duration;

        int day = total_minutes/1440;
        if(day != 0){
            total_minutes -= day * 1440;
        }
        int arrival_hour = total_minutes/60;
        int arrival_minutes = total_minutes%60;
        System.out.println("Arrival Time: "+ arrival_hour+":"+arrival_minutes+ (day !=0 ? " (+" + day + "day)" : "") );
    }
}
