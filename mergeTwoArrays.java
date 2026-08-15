package Arrays;
import java.util.Scanner;
public class mergeTwoArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of first array :");
        int n1 = sc.nextInt();
        System.out.println("enter the size of Second array :");
        int n2 = sc.nextInt();
        int[] arr1 = new int[n1];
        int [] arr2 = new int[n2];
        System.out.println("Enter the first array elements:");
        for(int i =0; i<n1;i++)
        {
            arr1[i] = sc.nextInt();
        }
        System.out.println("Enter the second array elements:");
        for(int i =0; i<n2;i++)
        {
            arr2[i] = sc.nextInt();
        }
        int[] merged = new int[n1 + n2];
        for (int i =0 ; i<n1;i++){
            merged[i] = arr1[i];
        }
        for (int i =0 ; i<n2;i++){
            merged[n1 + i] = arr2[i];
        }
        System.out.println("Merged Array:");
        for(int i =0;i<merged.length;i++){
            System.out.print(merged[i] +" ");
        }





        
    }
    
}
