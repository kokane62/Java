package Arrays;

public class Sammlest {
    public static void main(String[] args) {
        int[] arr = { 50, 58, 2,5,96};
        int smallest=arr[0];
        for (int i =0 ; i<arr.length; i++) {
            if (arr[i] < smallest){
                smallest = arr[i];
            }
        }
        System.out.println("Smallest element is:" + smallest);
    }
    
}
