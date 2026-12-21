import java.util.*;
public class Problem_10_Combine_Access_Rights_Checker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the numeric value: ");
        int n = sc.nextInt();
        boolean view = false;
        boolean edit = false;
        boolean delete = false;
        if(n == 1){
            view = true;
        }
        else if(n == 2){
            edit = true;
        }
        else if(n == 4){
            delete = true;
        }
        else if(n == 5){
            view = true;
            delete = true;
        }

        System.out.println("Code "+n);
        System.out.println("View: "+ (view == true ? "Yes" : "No"));
        System.out.println("Edit: "+ (edit == true ? "Yes" : "No"));
        System.out.println("Delete: "+ (delete == true ? "Yes" : "No"));

    }
}
