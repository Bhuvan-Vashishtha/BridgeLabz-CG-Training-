import java.util.*;
public class problem_3_Calendar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String date = sc.nextLine();
        int[] months = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        String[] arr = date.split("-");
        int day = Integer.parseInt(arr[0]);
        int month = Integer.parseInt(arr[1]);
        int year = Integer.parseInt(arr[2]);

        if(isLeapYear(year)){
            months[1] = 29;
        }
        StringBuilder newDate = new StringBuilder();
        if(day == 31 && month == 12){
            year++;
            month = 1;
            day = 1;
        }
        else if(day+1 > months[month-1]){
            month++;
            day = 1;
        }
        else{
            day++;
        }
        newDate.append(day >= 10 ? Integer.toString(day)+"-" : 0+Integer.toString(day)+"-");
        newDate.append(month >= 10 ?Integer.toString(month)+"-" : 0+Integer.toString(month)+"-");
        newDate.append(Integer.toString(year));
        System.out.println(newDate.toString());
    }
    static boolean isLeapYear(int year){
    return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
}
}

