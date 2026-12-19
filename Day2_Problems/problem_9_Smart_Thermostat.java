import java.util.*;
public class problem_9_Smart_Thermostat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Season: ");
        char season = sc.next().charAt(0);
        System.out.print("Room Temp: ");
        int temp = sc.nextInt();

        if(season == 'S' || season == 's'){
            System.out.println("Season: Summer");
            System.out.println("Temp: "+ temp);
            if(temp > 28){
                System.out.println("Mode: High Cool");
            }
            else if(temp>= 23 && temp <=28){
                System.out.println("Mode: Eco Cool");
            }
            else{
                System.out.println("Mode: Fan Only");
            }
        }
        else if(season == 'W' || season == 'w'){
            System.out.println("Season: Winter");
            System.out.println("Temp: "+ temp);
            if(temp < 16){
                System.out.println("Mode: High Heat");
            }
            else if(temp>= 16 && temp <=22){
                System.out.println("Mode: Eco Heat");
            }
            else{
                System.out.println("Mode: Fan Only");
            }
        }
        
    }
}
