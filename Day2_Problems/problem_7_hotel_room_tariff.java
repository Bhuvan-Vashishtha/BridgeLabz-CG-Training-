import java.util.*;
public class problem_7_hotel_room_tariff{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Room Type: ");
        char room = sc.next().charAt(0);
        System.out.print("Nights: ");
        int nights = sc.nextInt();
        sc.nextLine();
        System.out.print("Peak Season: ");
        String peak_season = sc.nextLine();
        System.out.print("Weekend: ");
        String weekend = sc.nextLine();
        System.out.println("Breakfast: ");
        String breakfast = sc.nextLine();
        double nightly_rate = 0;
        
        if(room == 'S'){
            nightly_rate = 2500;
            if(isPeakSeason(peak_season)){
                
                nightly_rate += nightly_rate*0.25;
            }
            if(isWeekend(weekend)){
                nightly_rate += 500;
            }
            if(isBreakfast(breakfast)){
                nightly_rate += 350;
            }
        }
        else if(room == 'D'){
            nightly_rate = 4000;
            if(isPeakSeason(peak_season)){
                nightly_rate += nightly_rate*0.25;
            }
            if(isWeekend(weekend)){
                nightly_rate += 500;
            }
            if(isBreakfast(breakfast)){
                nightly_rate += 350;
            }
        }
        else if(room == 'U'){
            nightly_rate = 7000;
            if(isPeakSeason(peak_season)){
                nightly_rate += nightly_rate*0.25;
            }
            if(isWeekend(weekend)){
                nightly_rate += 500;
            }
            if(isBreakfast(breakfast)){
                nightly_rate += 350;
            }
        }

        System.out.println("Nightly Rate: "+ nightly_rate);
        System.out.println("Total: "+ nightly_rate*nights);
        
        
    }
    static boolean isPeakSeason(String pS){
        if(pS.equalsIgnoreCase("yes")) return true;
        else return false;
    }
    static boolean isWeekend(String w){
        if(w.equalsIgnoreCase("yes")) return true;
        else return false;
    }
    static boolean isBreakfast(String b){
        if(b.equalsIgnoreCase("yes")) return true;
        else return false;
    }
}