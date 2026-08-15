package Arrays;
import java.util.Scanner;

public class Average {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of array:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        int sum =0;
        double avg = 0;
        System.out.println("Enter the array elements:");
        for (int i = 0 ; i < arr.length ; i++) {
            arr[i] = sc.nextInt();
            sum = sum + arr[i];
        }
        avg = (double) sum / n;
        System.out.println("Sum is : " + sum);
        System.out.println("Average is : " + avg);



        }
    }