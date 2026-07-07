package Loops;
import java.util.Scanner;

public class ArmStrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number which has to be checked :");
        int num = sc.nextInt();
        int temp = num;
        int sum =0;
        while(temp > 0) {
            int digit = temp %10;
            sum = sum + digit * digit * digit;
            temp = temp/ 10;
        }
        if(sum == num ) {
            System.out.println("The given numver is armstrong");
        }
        else 
        System.out.println("The given numver is  not armstrong");

    }
    
}
