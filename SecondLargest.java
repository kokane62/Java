package Arrays;
import java.util.Scanner;

public class SecondLargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of array:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter Array elemnts:");
        for (int i =0; i <n; i++){
            arr[i]= sc.nextInt();
        }
        int largest = arr[0];
        int Slargest = arr[0];
        for (int i = 1;i < n ; i++) {
            if (arr[i] > largest){
                Slargest = largest;
                largest = arr[i];
            }
            else if ( arr[i] > Slargest && arr[i] != largest){
                Slargest = arr[i];
            }
        }
        System.out.println("Second largest element is:" + Slargest) ;

    }
    
}
