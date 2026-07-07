package Loops;
import java.util.Scanner;
public class ReverseNO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to reverse:");
        int n = sc.nextInt();
        while (n > 0) {
            int digit;
            digit = n % 10;
            System.out.print(digit);
            n /= 10;
    
        }

    }
}

