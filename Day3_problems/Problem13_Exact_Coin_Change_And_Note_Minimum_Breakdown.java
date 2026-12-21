import java.util.*;

public class Problem13_Exact_Coin_Change_And_Note_Minimum_Breakdown {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the amount: ");
        int amount = sc.nextInt();
        int rupees = amount - 637;
        int[] notes = {500, 200, 100, 50, 20, 10, 5, 2, 1};
        int[] freq = new int[9];
        while(rupees>0){
            if(rupees >= 500){
                rupees -= 500;
                freq[0]++;
            }
            else if(rupees >= 200){
                rupees -= 200;
                freq[1]++;
            }
            else if(rupees >= 100){
                rupees -= 100;
                freq[2]++;
            }
            else if(rupees >= 50){
                rupees -= 50;
                freq[3]++;
            }
            else if(rupees >= 20){
                rupees -= 20;
                freq[4]++;
            }
            else if(rupees >= 10){
                rupees -= 10;
                freq[5]++;
            }
            else if(rupees >= 5){
                rupees -= 5;
                freq[6]++;
            }
            else if(rupees >= 2){
                rupees -= 2;
                freq[7]++;
            }
            else if(rupees >= 1){
                rupees -= 1;
                freq[8]++;
            }
            System.out.println("Change Owed: " + (amount - 637));
            for(int i=0;i<9;i++){
                if(freq[i] != 0){
                    System.out.println(notes[i]+"x"+freq[i]);
                }
            }
        }
    }
}
