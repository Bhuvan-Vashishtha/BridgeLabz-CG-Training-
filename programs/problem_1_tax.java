import java.util.*;

public class problem_1_tax{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double income = sc.nextDouble();
        double tax = 0;

        if (income > 300000 && income <= 700000) {
            tax = (income - 300000) * 0.05;
        }
        else if (income > 700000 && income <= 1200000) {
            tax = 400000 * 0.05 + (income - 700000) * 0.10;
        }
        else if (income > 1200000) {
            tax = 400000 * 0.05 + 500000 * 0.10
                  + (income - 1200000) * 0.15;
        }

        double cess = tax * 0.04;
        double totalTax = tax + cess;
        double takeHome = income - totalTax;

        System.out.println("Base Tax: "+ tax);
        System.out.println("Cess: Rs: " + cess);
        System.out.println("Total Tax: "+  totalTax);
        System.out.println("Net Take-Home: " + takeHome);
    }
}