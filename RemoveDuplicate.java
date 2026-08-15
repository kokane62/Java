package Arrays;
import java.util.Scanner;
public class RemoveDuplicate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n = sc.nextInt();
        System.out.println("Enter the array elements:");
        int[] arr = new int[n];
        for (int i = 0; i <n ; i++){
            arr[i] = sc.nextInt();
        }
        int j =0;
        for(int i =0; i<n-1;i++){
            if(arr[i] != arr[i+1]){
                arr[j] = arr[i];
                j++;
            }
        }
        arr[j] = arr[n-1];
        System.out.println("Arrays after removing Duplicates: ");
        for(int i =0;i<j; i++) {
            System.out.print(arr[i] + " " );
        }
        }
    }
