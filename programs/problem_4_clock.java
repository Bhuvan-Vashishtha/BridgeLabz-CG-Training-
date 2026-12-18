import java.util.*;
public class problem_4_clock {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String time = sc.nextLine();
        String[] arr = time.split(":");

        int hour = Integer.parseInt(arr[0]);
        int min = Integer.parseInt(arr[1]);

        float hour_angle = (hour%12) * 30 + min * 0.5f;
        float min_angle = min *6;

        float result = Math.abs(min_angle - hour_angle);
        if(result > 180){
            System.out.print(360 - result);
        }
        else{
            System.out.println(result);
        }
    }
}
