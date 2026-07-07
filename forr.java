package Loops;
import java.util.Scanner;

public class forr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many numbers? ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");

        for (int i = 1; i <= n; i++) {
            int num = sc.nextInt();
            System.out.println("Number " + i + ": " + num);
        }

        sc.close();
    }
}