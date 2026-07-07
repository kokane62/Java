package Loops;

public class CountDigit {
    public static void main(String[] args) {
        int num = 1235567;
        int count = 0;
        while (num >0) {
            count ++;
            num = num/10;

        }
        System.out.println("The given number is of length:" + count);
    }
    
}
