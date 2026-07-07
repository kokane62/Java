import java.util.Scanner;
public class Day {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number:");
        int n = sc.nextInt();
        switch(n) {
            case 1:
            System.out.println("Its a Monday");
            break;
            case 2:
            System.out.println("Its a Tuesday");
            break;
            case 3:
            System.out.println("Its a Wednesday");
            break;
            case 4:
            System.out.println("Its a Thursday");
            break;
            case 5:
            System.out.println("Its a Friday");
            break;
            case 6 :
            System.out.println("Its a Saturday");
            break;
            case 7:
            System.out.println("Its a Sunday");
            break;
        default:
        System.out.println("Invalid input");
        }
    }
    
}
