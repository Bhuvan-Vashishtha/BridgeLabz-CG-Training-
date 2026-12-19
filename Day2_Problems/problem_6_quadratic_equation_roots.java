import java.util.*;
public class problem_6_quadratic_equation_roots{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a: ");
        int a = sc.nextInt();
        System.out.print("Enter b: ");
        int b = sc.nextInt();
        System.out.print("Enter c: ");
        int c = sc.nextInt();

        double D = b*b - 4*a*c;
        if(D>=0){
            roots(a, b, c, D);
        }
        else{
            System.out.println("no real roots exist");
        }
    }
    static void roots(int a, int b, int c, double D){
        System.out.println("Discriminant: "+D);
        double root1 = (-b+Math.sqrt(D))/(2*a);
        if(D == 0){
            System.out.println("Two Real Roots");
            System.out.println("Root1: "+root1);
            System.out.println("Root2: "+root1);
        }
        else{
            double root2 = (-b-Math.sqrt(D))/(2*a);
            System.out.println("Real and distinct roots");
            System.out.println("Root1: "+root1);
            System.out.println("Root2: "+root2);
        }
    }
}