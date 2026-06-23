import java.util.Scanner;
public class Arithmetic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first no:");
        int a = sc.nextInt();
        System.out.println("Enter secomd no:");
        int b = sc.nextInt();
        System.out.println("sum:" +(a+b));
        System.out.println("Differnce:" +(a-b));
        System.out.println("Multiplication:" +(a*b));
        System.out.println("Division:" +(a/b));
        System.out.println("Modulas:" +(a%b));
    }
}
